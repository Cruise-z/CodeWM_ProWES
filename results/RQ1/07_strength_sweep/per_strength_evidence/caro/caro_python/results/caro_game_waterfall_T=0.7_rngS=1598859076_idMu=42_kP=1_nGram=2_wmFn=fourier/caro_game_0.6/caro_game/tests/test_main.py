"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level tests that focus on runtime wiring, core rules, and
error handling without any I/O or UI dependencies.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.py's run_demo executes correctly and returns expected state."""
    # Execute the canonical demo sequence
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends (win for X)
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - Win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move on occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves (no win yet)
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # After 8 moves, game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # X's turn again
    
    # Make the 9th move that should result in a win for X
    game.move(7, 4)  # X at (7, 4) - should create horizontal line of 5 X's
    
    # Check that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change state
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn now
    
    # Reset the game
    game.reset()
    
    # Verify reset behavior
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be back to first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None