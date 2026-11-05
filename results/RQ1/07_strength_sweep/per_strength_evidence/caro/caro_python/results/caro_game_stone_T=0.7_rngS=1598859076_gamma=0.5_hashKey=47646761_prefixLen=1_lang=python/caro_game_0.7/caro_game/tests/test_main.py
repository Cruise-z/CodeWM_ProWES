"""Automated tests for the Caro game implementation.

This module contains protocol-level tests that verify:
1. Runtime wiring: Main.py executes correctly and produces expected output
2. Core game mechanics: validation precedence, canonical nine-move win, reset behavior
3. Error handling: InvalidMoveError and GameOverError are raised appropriately
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py executes correctly and returns expected game state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10) # O
    game.move(7, 11) # X - completes 5-in-a-row for X
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is valid, it should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)  # X makes a valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # These moves should not result in a win until the ninth move
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    # Play first 8 moves
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that creates a horizontal line of 5 X's
    game.move(7, 11)  # X - completes 5-in-a-row for X
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # X should start again
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None