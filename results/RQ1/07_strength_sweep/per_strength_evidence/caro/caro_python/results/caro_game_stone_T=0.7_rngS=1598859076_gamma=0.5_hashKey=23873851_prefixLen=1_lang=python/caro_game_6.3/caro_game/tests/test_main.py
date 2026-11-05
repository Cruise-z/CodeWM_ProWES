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
    assert final_game.current_player() == Player.O  # O's turn would be next if game were not over


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should result in X_WON
    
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
        game.move(0, 15)
    
    # Play a valid move
    game.move(7, 7)
    
    # Try to play on occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win behavior."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves (no winner before ninth)
    moves = [
        (7, 3),  # X
        (8, 3),  # O
        (7, 4),  # X
        (8, 4),  # O
        (7, 5),  # X
        (8, 5),  # O
        (7, 6),  # X
        (8, 6),  # O
    ]
    for r, c in moves:
        game.move(r, c)
        assert game.status() == Status.IN_PROGRESS

    # Play 9th move that wins for X
    game.move(7, 7)  # This should result in X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the last few moves in history
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 7
    assert history[-1].player == Player.X
    

def test_reset_behavior() -> None:
    """Test reset restores the clean initial state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    
    # Reset should clear everything
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Verify we're allowed to play again
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS