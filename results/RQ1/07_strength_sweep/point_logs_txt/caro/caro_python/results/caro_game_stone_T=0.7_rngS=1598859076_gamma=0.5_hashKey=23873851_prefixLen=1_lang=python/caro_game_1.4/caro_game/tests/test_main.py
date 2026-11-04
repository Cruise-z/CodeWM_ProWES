"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    # Play until game ends
    moves = [
        (7, 2),  # X
        (7, 0),  # O
        (7, 3),  # X
        (7, 1),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (6, 0),  # O
        (7, 7),  # X - completes 5 in a row horizontally
    ]
    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.X_WON

    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Verify game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    # Occupy a cell
    game.move(7, 7)
    assert game.current_player() == Player.O

    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)

    # Verify game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)

    # Play first 8 moves - no win
    moves = [
        (7, 2),  # X
        (7, 0),  # O
        (7, 3),  # X
        (7, 1),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (6, 0),  # O
    ]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS

    # Ninth move should result in a win
    game.move(7, 7)  # X - completes 5 in a row horizontally
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that the reset method restores the game to its initial state."""
    # Start a game and make some moves
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 2),  # X
        (7, 0),  # O
        (7, 3),  # X
    ]
    for row, col in moves:
        game.move(row, col)

    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3

    # Reset the game
    game.reset()

    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]