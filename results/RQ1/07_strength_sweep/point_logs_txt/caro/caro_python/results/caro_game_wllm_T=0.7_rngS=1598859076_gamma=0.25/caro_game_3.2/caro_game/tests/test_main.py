"""
Automated tests for the Caro game runtime and core functionality.

This module verifies:
- Runtime wiring: Main.py can be imported and run_demo executes correctly
- Core rules: Validation precedence, canonical nine-move horizontal win, 
  reset behavior, and error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py can be imported and run_demo executes correctly."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # X just won, so O's turn should be next
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Play until win
    moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - Win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game is now over, any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Test occupied cell
    game.move(0, 0)  # Valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that should result in a win
    game.move(7, 11)  # X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)