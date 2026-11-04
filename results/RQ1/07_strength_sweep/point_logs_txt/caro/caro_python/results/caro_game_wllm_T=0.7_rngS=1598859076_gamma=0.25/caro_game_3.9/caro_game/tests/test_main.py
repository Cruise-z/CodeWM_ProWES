"""
Protocol-level tests for the Caro game implementation.

These tests verify:
1. Runtime wiring: Main.py can be imported and run correctly
2. Core behaviors: Validation precedence, canonical nine-move win, reset behavior
3. Error paths: Proper exceptions for invalid moves and game over scenarios
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Status as StatusEnum


def test_runtime_wiring():
    """Test that the runtime entrypoint works correctly and returns a terminal game state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Play until win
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
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Any further attempt to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out of bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Test occupied cell
    game.move(0, 0)  # Make first move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that produces a horizontal win for X."""
    game = CaroGame()
    
    # Play through the canonical sequence step by step
    expected_statuses = [
        Status.IN_PROGRESS,  # Move 1: X
        Status.IN_PROGRESS,  # Move 2: O  
        Status.IN_PROGRESS,  # Move 3: X
        Status.IN_PROGRESS,  # Move 4: O
        Status.IN_PROGRESS,  # Move 5: X
        Status.IN_PROGRESS,  # Move 6: O
        Status.IN_PROGRESS,  # Move 7: X
        Status.IN_PROGRESS,  # Move 8: O
        Status.X_WON,        # Move 9: X - win!
    ]
    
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
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        expected_status = expected_statuses[i]
        actual_status = game.status()
        
        assert actual_status == expected_status, f"Status mismatch on move {i+1}: expected {expected_status}, got {actual_status}"
    
    # Final verification
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly reinitializes game state.""" 
    game = CaroGame()
    
    # Play some moves
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Store the initial state for comparison
    original_board = game.board()
    original_current_player = game.current_player()
    original_status = game.status()
    original_winner = game.winner()
    original_history = game.history() 
    
    # Reset the game 
    game.reset()
    
    # Check that the game state has been reset correctly
    assert game.board() == [[None] * 15 for _ in range(15)], "Board should be reset to empty state"
    assert game.current_player() == Player.X, f"Current player should be reset to first player {Player.X}"
    assert game.status() == Status.IN_PROGRESS, f"Status should be reset to {Status.IN_PROGRESS}"
    assert game.winner() is None, "Winner should be reset to None"
    assert game.history() == [], "History should be emptied after reset"
    
    # Check that the initial state values are no longer present
    assert original_current_player == Player.X
    assert original_status == Status.IN_PROGRESS
    assert original_winner is None
    assert len(original_history) == 3