"""Automated tests for the Caro game implementation.

This module contains protocol-level tests that verify:
1. Runtime wiring: Main.py imports and executes correctly
2. Core game mechanics: validation precedence, canonical win, reset behavior
3. Error handling: GameOverError and InvalidMoveError in appropriate contexts
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py constructs and runs the canonical demo correctly."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 7)
    game.move(7, 4)
    game.move(7, 8)
    game.move(7, 3)
    game.move(7, 9)
    game.move(7, 2)
    game.move(7, 10)  # This should cause X to win
    
    # At this point, game should be over with X_WON
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Sequence of moves that results in a horizontal win for X on the 9th move
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10)  # X - wins
    ]
    
    # Make first 8 moves, checking status remains IN_PROGRESS
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make final move that causes a win
    game.move(*moves[-1])
    
    # Final check
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves to change state
    game.move(7, 6)
    game.move(7, 5)
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]