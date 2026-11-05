"""Tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.X
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = run_demo()  # This should result in X_WON status
    assert game.status() == Status.X_WON

    # Try to move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Make a valid move
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1

    # Try to move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)

    # Sequence of moves that leads to a win
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]

    # Play first 8 moves - no win expected
    for i, (row, col) in enumerate(moves[:-1]):  # Exclude the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1

    # Play 9th move - should result in X win
    game.move(*moves[-1])  # Last move (winning)
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Not toggled because game ended


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine condition."""
    # Start with a game and make some moves
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(7, 3)
    game.move(7, 4)
    
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O
    
    # Reset game
    game.reset()

    # Verify state is restored
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Back to first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    

def test_imports_work_correctly() -> None:
    """Ensure main components can be imported from caro and main module."""
    from caro import (
        CaroGame,
        Player,
        Status,
        Move,
        InvalidMoveError,
        GameOverError
    )
    from Main import run_demo

    assert CaroGame is not None
    assert Player is not None
    assert Status is not None
    assert Move is not None
    assert InvalidMoveError is not None
    assert GameOverError is not None
    assert run_demo is not None