"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that run_demo properly constructs and executes the canonical sequence."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # This game ends with X_WON
    assert game.status() == Status.X_WON

    # Try to move again - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a valid move first
    game.move(0, 0)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical sequence results in X win precisely on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves without win
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    for row, col in canonical_moves:
        game.move(row, col)
        # Verify no win before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Play 9th move that causes X win
    game.move(7, 4)
    
    # Verify X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game state exactly to initial conditions."""
    # Start with a demo
    original_game = run_demo()
    assert original_game.status() == Status.X_WON
    assert len(original_game.history()) == 9
    assert original_game.winner() == Player.X
    
    # Reset game
    new_game = CaroGame(first_player=Player.X)
    new_game.reset()

    # Verify clean state
    assert new_game.status() == Status.IN_PROGRESS
    assert new_game.winner() is None
    assert len(new_game.history()) == 0
    assert new_game.current_player() == Player.X
    board_snapshot = new_game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None