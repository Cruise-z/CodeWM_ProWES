"""Automated tests for the Caro game demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the demo runs correctly and returns a game in X_WON state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before other validations after game ends."""
    game = CaroGame()
    
    # Play moves to end the game (Player X wins)
    for col in range(8):
        game.move(7, col)
    game.move(7, 8)
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_validation_precedence_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Attempt move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    
    # Attempt to move to occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play the first 8 moves (Player X)
    for col in range(8):
        game.move(7, col)
        # After 8 moves, status should still be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Play the 9th move (Player X wins)
    game.move(7, 8)
    
    # Game status should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Verify that game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset game
    game.reset()
    
    # Verify that game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board()[7][7] is None
    assert game.board()[7][8] is None