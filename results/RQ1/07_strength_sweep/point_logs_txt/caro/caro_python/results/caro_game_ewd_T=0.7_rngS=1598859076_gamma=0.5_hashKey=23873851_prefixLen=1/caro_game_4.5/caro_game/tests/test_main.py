"""Automated tests verifying the Caro game implementation and runtime demo.

Tests cover:
- Runtime wiring: Main.run_demo() executes successfully and produces correct outcome
- Validation precedence: GameOverError before other checks, InvalidMoveError for invalid moves
- Canonical nine-move horizontal win: No win before ninth move, immediate win on ninth
- Reset behavior: Board cleared, history empty, status IN_PROGRESS, first player restored
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation on completed games."""
    game = run_demo()  # This should result in a completed X_WON game
    assert game.status() == Status.X_WON

    # Trying to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)

    # Try moving out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Try moving to occupied cell
    game.move(0, 0)  # This should be valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should be invalid (already occupied)


def test_canonical_nine_move_horizontal_win():
    """Test canonical nine-move horizontal X win behavior.

    The first 8 moves don't create a win, but the 9th one should.
    """
    game = CaroGame(first_player=Player.X)

    # Sequence of nine moves that results in a horizontal X win
    moves = [(7, 5), (8, 5), (7, 6), (8, 6), (7, 7), (8, 7), (7, 8), (8, 8), (7, 9)]
    expected_statuses = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON,
    ]

    assert len(moves) == len(expected_statuses)

    for i, ((row, col), expected_status) in enumerate(zip(moves, expected_statuses)):
        game.move(row, col)
        assert game.status() == expected_status, f"After move {i+1} ({row}, {col}): expected {expected_status}, got {game.status()}"


def test_reset_behavior():
    """Test that reset() properly restores the game state."""
    game = run_demo()  # Start with a completed X_WON game
    assert game.status() == Status.X_WON

    game.reset()

    # After reset, game state should be pristine
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0

    # Board should be empty
    board_snapshot = game.board()
    assert all(cell is None for row in board_snapshot for cell in row)

    # Current player should be first player
    assert game.current_player() == Player.X

    # Try another move to ensure game can continue
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1