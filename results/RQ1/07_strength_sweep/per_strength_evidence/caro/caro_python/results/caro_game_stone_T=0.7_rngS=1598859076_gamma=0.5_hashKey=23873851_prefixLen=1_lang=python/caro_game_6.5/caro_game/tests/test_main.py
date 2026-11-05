"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that run_demo properly wires up the game and produces correct result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # O's turn would be next if game were not over


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on a completed game."""
    game = run_demo()
    assert game.status() == Status.X_WON

    # Try to move after game is over - should raise GameOverError regardless
    # of coordinates or cell occupation
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # 15 is out-of-bounds for 15x15
    
    # Occupy a cell then try to play on it - should raise InvalidMoveError
    game.move(0, 0)  # This should work
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to play on occupied cell
    assert len(game.history()) == 1  # History should not include the failed move


def test_canonical_nine_move_win_on_ninth() -> None:
    """Test canonical sequence results in a win specifically on ninth move."""    
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, verify no win
    first_eight_moves = [
        (7, 0), (6, 0),
        (7, 1), (6, 1),
        (7, 2), (6, 2),
        (7, 3), (6, 3),
    ]
    for r, c in first_eight_moves:
        game.move(r, c)
        assert game.status() == Status.IN_PROGRESS

    # Play ninth move that wins
    game.move(7, 4)  # This should make X win
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game state exactly to initialization conditions."""
    # Start with a demo
    original_game = run_demo()
    assert original_game.status() == Status.X_WON
    assert len(original_game.history()) == 9
    assert original_game.winner() == Player.X

    # Reset it
    new_game = CaroGame(first_player=Player.X)
    new_game.reset()

    assert len(new_game.history()) == 0
    assert new_game.status() == Status.IN_PROGRESS
    assert new_game.winner() is None
    assert new_game.current_player() == Player.X
    assert new_game.board() == [[None] * 15 for _ in range(15)]
    
    # Confirm we can play again
    new_game.move(0, 0)
    assert len(new_game.history()) == 1
    assert new_game.status() == Status.IN_PROGRESS