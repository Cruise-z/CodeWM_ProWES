"""Automated tests for the Caro game demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs and produces expected outcome."""
    # Import and run the demo
    result = run_demo()
    
    # Verify the function completes without raising exceptions
    assert result is None


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move sequence
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - should win
    ]
    
    # Play all moves except last
    for row, col in moves[:-1]:
        game.move(row, col)
        # Verify we're still in progress
        assert game.status() == Status.IN_PROGRESS
        
    # Play the winning move
    game.move(*moves[-1])
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks."""
    # Create and play game to completion
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - should win
    ]
    
    # Play all moves to end game
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is complete
    assert game.status() != Status.IN_PROGRESS
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions on IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test Out of Bounds - Negative indices
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test Out of Bounds - Beyond board limits
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test Out of Bounds - Negative column
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Test Out of Bounds - Beyond column limits
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied position
    game.move(7, 7)  # First legal move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same occupied position
    
    # Verify game remains in progress and state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Create and play game to completion
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify partial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset game
    game.reset()
    
    # Verify full reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is cleared
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None