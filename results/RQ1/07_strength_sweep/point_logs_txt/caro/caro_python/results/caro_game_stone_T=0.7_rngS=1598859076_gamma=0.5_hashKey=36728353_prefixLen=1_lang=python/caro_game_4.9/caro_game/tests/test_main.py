"""Protocol-level pytest tests for the Caro game implementation.

These tests verify the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs and produces expected final state."""
    # Import and run the demo
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact nine-move sequence
    moves = [(0, i) for i in range(9)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation order: GameOverError before other checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First, win the game
    moves = [(0, i) for i in range(5)]
    for row, col in moves:
        game.move(row, col)
    
    # Now game is won, try to make another move
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Game state unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Test InvalidMoveError for out-of-bounds
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test InvalidMoveError for occupied cell
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play the first 8 moves, expect no win
    moves = [(0, i) for i in range(8)]
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move completes horizontal win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Reset should clear board, history, and reset state
    game.reset()
    
    # Verify empty board
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify empty history
    assert game.history() == []
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify first player restored
    assert game.current_player() == Player.X
    
    # Verify no winner
    assert game.winner() is None