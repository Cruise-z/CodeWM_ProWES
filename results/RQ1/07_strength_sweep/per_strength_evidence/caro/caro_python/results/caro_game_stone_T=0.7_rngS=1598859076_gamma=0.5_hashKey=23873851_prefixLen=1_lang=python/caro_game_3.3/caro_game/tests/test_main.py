"""Test suite for the Caro game main entrypoint and core functionality.

This module verifies the behavior of the canonical demo sequence,
validation precedence, win conditions, reset behavior, and error handling
through protocol-level tests.
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.X  # Winner keeps playing in this rule set


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 2),  # X
        (7, 3),  # O
        (7, 1),  # X
        (7, 4),  # O
        (7, 0),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - Win!
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over now
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Should fail before any other validation

    # Test that InvalidMoveError is raised for out-of-bounds moves
    game = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Test that InvalidMoveError is raised for occupied cell
    game = CaroGame(first_player=Player.X)
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win
    moves = [
        (7, 2),  # X
        (7, 3),  # O
        (7, 1),  # X
        (7, 4),  # O
        (7, 0),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
    ]
    for row, col in moves:
        game.move(row, col)
        # Verify no win before 9th move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None

    # Make 9th move - should result in X win
    game.move(7, 8)  # X
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset method properly restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 2),  # X
        (7, 3),  # O
        (7, 1),  # X
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # After X, O plays
    
    # Perform reset
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Reset restores first player
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board