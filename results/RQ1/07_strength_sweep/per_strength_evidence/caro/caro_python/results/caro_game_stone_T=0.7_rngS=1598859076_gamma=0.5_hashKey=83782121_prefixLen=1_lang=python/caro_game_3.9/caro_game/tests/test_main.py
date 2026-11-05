"""
Unit tests for the Caro game implementation.

This file contains tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Core behaviors: Canonical nine-move sequence, validation precedence,
  reset behavior, and error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py imports correctly and runs the canonical demo."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify final state is as expected
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    # Start a game and finish it
    game = CaroGame()
    # Play until game ends
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6), (7, 2),
        (7, 7), (7, 3), (7, 8), (7, 10)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)
    
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    # (but only if game isn't over)
    # Try to make an illegal move on an empty but out-of-bounds position
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical sequence results in a horizontal win on ninth move."""
    # Start fresh game
    game = CaroGame()
    
    # Pre-play the first 8 moves
    moves = [
        (7, 0), (7, 5), (7, 1), (7, 6), (7, 2),
        (7, 7), (7, 3), (7, 8)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Verify X is the current player
    assert game.current_player() == Player.X
    
    # Now play the 9th move (7, 10) which should create a win
    game.move(7, 10)
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify history contains correct moves
    hist = game.history()
    assert hist[0].row == 7 and hist[0].col == 0 and hist[0].player == Player.X
    assert hist[1].row == 7 and hist[1].col == 5 and hist[1].player == Player.O
    assert hist[8].row == 7 and hist[8].col == 10 and hist[8].player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start a game and play some moves
    game = CaroGame()
    moves = [
        (7, 0), (7, 5), (7, 1)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X played first, so O is now
    
    # Now reset the game
    game.reset()
    
    # Verify game is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Back to first player
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board


def test_invalid_moves_during_progress():
    """Test that InvalidMoveError is properly raised for various invalid moves during progress."""
    # Start a game
    game = CaroGame()
    
    # Try to make a move on an already occupied cell
    game.move(7, 0)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Occupied
    
    # Try to make a move with out-of-bounds coordinates
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds