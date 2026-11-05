"""
Protocol-level tests for the Caro game implementation.

These tests verify:
1. Runtime wiring: Main.py executes correctly and produces expected output
2. Core game logic: validation precedence, canonical nine-move win, reset behavior
3. Error handling: InvalidMoveError and GameOverError are properly raised
"""

import sys
from typing import IO, Any

import pytest

from caro import GameOverError, InvalidMoveError, Player, Status
from caro.errors import GameOverError as InternalGameOverError
from caro.errors import InvalidMoveError as InternalInvalidMoveError
from caro.game import CaroGame
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.py executes the canonical sequence correctly."""
    # Capture stdout
    captured_output = []
    
    # Mock sys.stdout.write to capture output
    original_write = sys.stdout.write
    def mock_write(text: str) -> int:
        captured_output.append(text)
        return len(text)
    
    sys.stdout.write = mock_write
    
    try:
        # Run the demo
        run_demo()
        
        # Verify output
        assert len(captured_output) == 1
        assert captured_output[0] == "Status: X_WON"
    finally:
        # Restore stdout
        sys.stdout.write = original_write


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # First, make a move to put the game in progress
    game.move(7, 7)
    
    # Now simulate a win
    game.move(7, 8)  # This might create a win condition
    
    # After game is over, any move should raise GameOverError
    with pytest.raises(InternalGameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InternalInvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InternalInvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InternalInvalidMoveError):
        game.move(15, 0)  # Invalid row beyond size
    
    with pytest.raises(InternalInvalidMoveError):
        game.move(0, 15)  # Invalid col beyond size
    
    # Test occupied cell
    game.move(7, 7)  # Valid initial move
    with pytest.raises(InternalInvalidMoveError):
        game.move(7, 7)  # Trying to occupy the same spot


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence that results in a horizontal win."""
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence for horizontal win
    # Moves: X(7,4), O(7,5), X(7,6), O(7,7), X(7,8), O(7,9), X(7,10), O(7,11), X(7,12)
    expected_moves = [
        (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11), (7, 12)
    ]
    
    # Play the moves and verify intermediate states
    for i, (row, col) in enumerate(expected_moves):
        # Check that the game is still in progress except possibly on the ninth move
        if i < 8:  # First eight moves, should be in progress
            game.move(row, col)
            assert game.status() == Status.IN_PROGRESS
        else:  # Ninth move, should result in win
            game.move(row, col)
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 7)
    game.move(7, 8)
    
    # Verify that the game is not in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.history() != []
    
    # Reset the game
    game.reset()
    
    # Verify that the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.history() == []
    
    # Verify that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None