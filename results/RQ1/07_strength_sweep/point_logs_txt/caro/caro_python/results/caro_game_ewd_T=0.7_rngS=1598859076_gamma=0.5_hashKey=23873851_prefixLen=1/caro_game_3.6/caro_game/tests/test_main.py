"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X
    assert final_game.current_player() == Player.X  # Winner keeps playing, but game is over


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished games."""
    game = run_demo()  # Creates a won game
    assert game.status() == Status.X_WON

    # Try to move after game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # History should be unchanged
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)

    # Try to move out of bounds (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    # Try to move out of bounds (too large)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    # Try to move to occupied cell
    game.move(0, 0)  # First move succeeds
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to re-occupy

    # History should only have one element
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win pattern."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)

    # Execute moves 1-8 (no win yet)
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS

    # On ninth move, X wins
    game.move(7, 4)  # This should result in X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Verify history contains exactly nine moves
    assert len(game.history()) == 9

    # Verify last move was by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    # Start with a demo that results in a win
    game = run_demo()

    # Confirm it's in a win state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9

    # Reset the game
    game.reset()

    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player

    # Board should be completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None

    # Try to move to ensure game works again
    game.move(7, 7)  # Should succeed
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS