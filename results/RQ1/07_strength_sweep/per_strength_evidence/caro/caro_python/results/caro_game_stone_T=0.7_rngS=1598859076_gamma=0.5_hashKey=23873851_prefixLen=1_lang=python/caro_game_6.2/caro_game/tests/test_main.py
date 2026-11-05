"""Automated tests for the Caro game implementation and runtime demo."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that run_demo executes successfully and produces correct final state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should result in X_WON status
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move on occupied cell - should raise InvalidMoveError
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_win() -> None:
    """Test canonical eight moves don't create a win, but the ninth does."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    for i in range(8):
        game.move(7, i)
        
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
        
    # Play 9th move - should result in X win
    game.move(7, 8)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    # Start with a demo
    original_game = run_demo()
    assert original_game.status() == Status.X_WON
    
    # Reset should clear everything
    new_game = CaroGame(first_player=Player.X)
    
    assert new_game.status() == Status.IN_PROGRESS
    assert new_game.winner() is None
    assert len(new_game.history()) == 0
    assert new_game.current_player() == Player.X
    assert new_game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Play some moves on reset game
    new_game.move(0, 0)
    
    assert len(new_game.history()) == 1
    assert new_game.status() == Status.IN_PROGRESS