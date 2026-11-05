"""Tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9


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
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to move again - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should remain unchanged
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 16)  # Beyond board size
    
    # Try to play on occupied cell - should raise InvalidMoveError
    game.move(0, 0)  # This should work
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should fail as cell is already occupied
    
    # History should only have one element
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Position: (7, 0) through (7, 8) - horizontal line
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
    
    # Play first eight moves, verify no win
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All but the last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Play 9th move, should result in X win
    game.move(7, 4)
    
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the clean game state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Since X started and moved
    
    # Call reset
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Back to first player
    assert game.board() == [[None] * 15 for _ in range(15)]  # All cells should be None