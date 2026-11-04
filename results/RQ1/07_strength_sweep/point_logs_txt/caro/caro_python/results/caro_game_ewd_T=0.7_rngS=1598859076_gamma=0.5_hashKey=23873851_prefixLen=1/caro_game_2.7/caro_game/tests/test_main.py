"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical win behavior,
validation precedence, reset functionality, and error handling
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Complete a win scenario to end the game
    game.move(7, 0)
    game.move(7, 5)
    game.move(7, 1)
    game.move(7, 6)
    game.move(7, 2)
    game.move(7, 7)
    game.move(7, 3)
    game.move(7, 8)
    game.move(7, 4)  # This move should result in X winning
    
    # Verify the game is now over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make a valid move to put a stone on the board
    game.move(7, 7)
    
    # Try to make a move on an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal X win sequence."""
    # Start a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute moves 1-8: no win expected
    game.move(7, 0)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    game.move(7, 5)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    game.move(7, 1)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    game.move(7, 6)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    game.move(7, 2)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    game.move(7, 7)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    game.move(7, 3)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Move 9: X at (7, 4) - should result in a win
    game.move(7, 4)  # X
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start a game and make some moves
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 0)
    game.move(7, 5)
    game.move(7, 1)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]