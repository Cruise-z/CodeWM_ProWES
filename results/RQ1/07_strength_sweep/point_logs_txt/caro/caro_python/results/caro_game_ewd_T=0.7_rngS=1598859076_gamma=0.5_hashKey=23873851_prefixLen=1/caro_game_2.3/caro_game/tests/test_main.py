"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical nine-move horizontal win,
validation precedence, reset behavior, and error paths of the Caro game
implementation through protocol-level pytest tests.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to reach a win state
    game.move(7, 3)
    game.move(7, 2)
    game.move(7, 4)
    game.move(7, 8)
    game.move(7, 5)
    game.move(7, 1)
    game.move(7, 6)
    game.move(7, 0)
    game.move(7, 7)  # This should result in X winning
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a valid move to occupy a cell
    game.move(7, 7)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    game.move(7, 3)  # X
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 2)  # O
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 4)  # X
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 5)  # X
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 1)  # O
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 6)  # X
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 0)  # O
    assert game.status() == Status.IN_PROGRESS
    
    # Play 9th move that results in win
    game.move(7, 7)  # X - should result in X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(7, 3)
    game.move(7, 2)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]