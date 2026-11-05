"""
Automated tests for the Caro game implementation.

This file contains pytest tests that verify:
- Runtime wiring: Main.py executes correctly and produces expected output
- Core game mechanics: validation precedence, canonical nine-move horizontal win,
  reset behavior, and error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py executes correctly and produces expected output."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # First, win the game
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 4)
    game.move(7, 7)
    game.move(7, 3)
    game.move(7, 8)
    game.move(7, 2)
    game.move(7, 9)
    game.move(7, 1)  # X wins
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for invalid moves."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move on an occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence for horizontal win."""
    # Start fresh game
    game = CaroGame()
    
    # Perform the exact moves from the canonical sequence
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - win
    ]
    
    # Check each move doesn't cause an error before last move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Verify game continues in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Now make final move to win
    game.move(7, 1)
    # Verify game ends in win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start with default settings
    original_game = CaroGame()
    
    # Modify the game state
    original_game.move(7, 7)
    original_game.move(8, 8)
    
    # Verify modification
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O
    assert len(original_game.history()) == 2
    assert original_game.winner() is None
    
    # Reset the game
    original_game.reset()
    
    # Verify clean state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.X
    assert len(original_game.history()) == 0
    assert original_game.winner() is None
    
    # Verify board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None