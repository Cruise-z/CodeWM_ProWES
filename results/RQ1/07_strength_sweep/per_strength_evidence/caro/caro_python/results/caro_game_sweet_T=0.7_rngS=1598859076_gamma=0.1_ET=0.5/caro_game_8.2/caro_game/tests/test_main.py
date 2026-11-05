"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that runtime wiring works and leads to expected canonical win."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation."""
    game = run_demo()  # This leaves the game in X_WON state
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Move sequence that should win on the 9th move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins
    ]
    
    # Play first 8 moves, expecting no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move, expecting win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]