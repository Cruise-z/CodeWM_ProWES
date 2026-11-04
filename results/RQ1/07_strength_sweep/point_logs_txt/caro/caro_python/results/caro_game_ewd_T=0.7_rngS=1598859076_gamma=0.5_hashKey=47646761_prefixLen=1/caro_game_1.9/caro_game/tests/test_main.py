"""Automated tests for the Caro game implementation.

This module verifies the runtime wiring, core rules, validation precedence,
canonical nine-move sequence, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py can be imported and run_demo executes correctly."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play moves to end the game
    moves = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should be unchanged
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Track game state after each move
    moves = [
        (7, 5),  # X - move 1
        (7, 6),  # O - move 2  
        (7, 4),  # X - move 3
        (7, 7),  # O - move 4
        (7, 3),  # X - move 5
        (7, 8),  # O - move 6
        (7, 2),  # X - move 7
        (7, 9),  # O - move 8
        (7, 1),  # X - move 9 - should win
    ]
    
    # Verify no win before ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All but last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should result in win
    game.move(7, 1)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length
    assert len(game.history()) == 9
    
    # Verify the final move in history is correct
    final_move = game.history()[-1]
    assert final_move.row == 7
    assert final_move.col == 1
    assert final_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play some moves to change state
    moves = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 4),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should start with X again
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None