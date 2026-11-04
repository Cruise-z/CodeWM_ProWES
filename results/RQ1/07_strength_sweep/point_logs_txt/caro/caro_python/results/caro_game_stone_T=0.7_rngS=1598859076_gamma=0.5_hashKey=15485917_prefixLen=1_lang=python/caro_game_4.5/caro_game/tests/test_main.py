"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_run_demo_returns_terminal_game_with_x_win() -> None:
    """Test that the demo run produces a terminal game with X as winner."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedenceGameOverError_raised_first() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    # End the game
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # This move wins for X
    
    # Attempt to make another move after the game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedenceInvalidMoveError_for_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Attempt to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedenceInvalidMoveError_for_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells in IN_PROGRESS game."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the canonical nine-move horizontal X win sequence."""
    game = CaroGame()
    
    # Play first 8 moves (should not result in a win)
    game.move(7, 0)  # Player 0 (X)
    game.move(8, 0)  # Player 1 (O)
    game.move(7, 1)  # Player 0 (X)
    game.move(8, 1)  # Player 1 (O)
    game.move(7, 2)  # Player 0 (X)
    game.move(8, 2)  # Player 1 (O)
    game.move(7, 3)  # Player 0 (X)
    game.move(8, 3)  # Player 1 (O)
    
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Play 9th move which should win for player 0 (X)
    game.move(7, 4)  # Player 0 (X) - Should win!
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior_restores_clean_initial_state() -> None:
    """Test that reset restores a clean initial game state."""
    game = CaroGame()
    
    # Play a few moves to make the game non-trivial
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # This move wins for player 0
    
    # Verify we're in a terminal state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Now reset
    game.reset()
    
    # Check everything is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default starting player
    assert game.board() == [[None] * 15 for _ in range(15)]