"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test runtime wiring: import and run demo, verify final state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation."""
    game = run_demo()  # This should result in X_WON
    assert game.status() == Status.X_WON

    # Try to make another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError for out-of-bounds move on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test InvalidMoveError for occupied cell move on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Occupy a cell
    game.move(0, 0)
    assert len(game.history()) == 1

    # Try to move to same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)

    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)

    # Play first 8 moves (no win)
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    for row, col in moves:
        game.move(row, col)
        # After each move, should be in progress
        assert game.status() == Status.IN_PROGRESS

    # Play ninth move that wins
    game.move(7, 4)  # This should make X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = run_demo()  # Start with a completed demo
    assert game.status() == Status.X_WON

    # Perform reset
    game.reset()

    # Check all elements are reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player

    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None

    # Verify we can play again
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS