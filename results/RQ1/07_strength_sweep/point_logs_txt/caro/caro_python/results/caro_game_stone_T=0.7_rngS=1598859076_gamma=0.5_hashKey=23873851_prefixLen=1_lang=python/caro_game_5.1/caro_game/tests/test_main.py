"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that run_demo executes successfully and produces correct final state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins on 9th move
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Try to make another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Verify state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Play a valid move
    game.move(7, 7)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win behavior."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, should not result in a win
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
        assert game.status() == Status.IN_PROGRESS
    
    assert len(game.history()) == 8
    
    # Play 9th move, should result in a win for X
    game.move(7, 4)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset game
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]
    
    # Play a new game from start
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS