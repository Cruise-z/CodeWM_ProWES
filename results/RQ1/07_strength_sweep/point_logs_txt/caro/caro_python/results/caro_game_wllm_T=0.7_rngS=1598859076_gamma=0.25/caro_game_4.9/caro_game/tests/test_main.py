"""
Test suite for the Caro (Five-in-a-row) game implementation.

This module verifies the correctness of:
- Runtime wiring of the canonical demo
- Core game mechanics including validation precedence
- Canonical nine-move horizontal win sequence
- Reset behavior of the game state
- Proper error handling for invalid and game over scenarios
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the demo runs correctly and ends with X_WON status."""
    final_game = run_demo()
    
    # Verify final state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()
    
    # Game is now over with X_WON
    with pytest.raises(GameOverError):
        game.move(0, 0)  # This should raise GameOverError, not InvalidMoveError


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for out-of-bounds or occupied cells."""
    game = CaroGame()
    
    # Test invalid move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Make a legal move to start
    game.move(0, 0) 
    
    # Now test occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical sequence that leads to horizontal win on the ninth move."""
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    # Make first 8 moves, should be in progress
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move - X wins horizontally
    game.move(7, 11)  # X wins by completing horizontal line
    
    # Game should be in X_WON state
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = run_demo()
    
    # Reset the game 
    game.reset()
    
    # Check that board is initialized properly
    board_state = game.board()
    expected_size = 15
    assert len(board_state) == expected_size
    assert len(board_state[0]) == expected_size
    
    # Check that board is completely empty (no players)
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that the game state matches initial conditions
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0