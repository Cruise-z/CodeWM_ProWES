"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that run_demo executes successfully and returns a game in X_WON state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # This should result in X_WON
    assert game.status() == Status.X_WON

    # Try to make another move after game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to occupy already filled cell
    game.move(7, 7)  # This should succeed
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # This should fail


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal X win pattern leads to correct outcome."""
    # Initialize fresh game
    game = CaroGame(first_player=Player.X)

    # Canonical nine-move horizontal X win pattern:
    # Position: (7, 0) to (7, 8) - horizontal line
    moves = [(7, 0), (7, 2), (7, 1), (7, 3), (7, 4), (7, 6), (7, 5), (7, 7), (7, 8)]

    # Execute each move individually to inspect intermediate state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win before the last move
        if i < 8:  # Not yet the 9th move
            assert game.status() == Status.IN_PROGRESS

    # After the 9th move, X should win
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game state to pristine condition."""
    # Start by running the demo
    final_game = run_demo()
    assert final_game.status() == Status.X_WON

    # Reset the game
    final_game.reset()

    # Check reset state
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert len(final_game.history()) == 0

    # Board state after reset should be all None
    board_state = final_game.board()
    assert board_state[0][0] is None
    assert board_state[7][7] is None
    assert board_state[14][14] is None

    # Check current player reset to first player (X)
    assert final_game.current_player() == Player.X

    # Try to play again
    final_game.move(7, 7)  # This should work
    assert final_game.status() == Status.IN_PROGRESS