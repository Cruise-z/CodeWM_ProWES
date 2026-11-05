"""
Test suite for the Caro game implementation.
This module verifies the correctness of the game mechanics through
automated, deterministic tests without any I/O or environmental dependencies.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the demo runs correctly and ends with X_WON status."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Setup: Create a game that is already finished
    game = CaroGame()
    
    # Make moves until win condition is met
    game.move(7, 3)   # X
    game.move(7, 5)   # O
    game.move(7, 4)   # X
    game.move(7, 6)   # O
    game.move(7, 2)   # X
    game.move(7, 7)   # O
    game.move(7, 1)   # X
    game.move(7, 8)   # O
    game.move(7, 0)   # X - wins
    
    # Now test: Attempting any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0) 
    
    # Game state unchanged after error
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for various invalid conditions."""
    
    # Setup
    game = CaroGame()
    
    # Make one valid move to transition game into IN_PROGRESS state
    game.move(0, 0)  
    
    # Test 1: out of bound move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0) 
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  
    
    # Test 2: move to occupied cell raises InvalidMoveError  
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  
    
    # Game remains in IN_PROGRESS state
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical sequence results in a win only on the ninth move."""
    
    # Setup
    game = CaroGame()
    
    # Make first 8 moves without winning
    positions = [(7, 3), (7, 5), (7, 4), (7, 6), (7, 2), (7, 7), (7, 1), (7, 8)]
    for row, col in positions:
        game.move(row, col)
        # Check that no win has occurred yet
        assert game.status() == Status.IN_PROGRESS
    
    # Make winning move - ninth move completes horizontal sequence (7,0) 
    game.move(7, 0) 
    
    # Check that the game correctly detects X as winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly reinitializes game state."""  
    
    # Setup
    game = CaroGame()
    
    # Make several moves
    game.move(0, 0)   # X
    game.move(0, 1)   # O
    game.move(0, 2)   # X
    game.move(0, 3)   # O
    game.move(0, 4)   # X
    game.move(0, 5)   # O
    game.move(0, 6)   # X
    game.move(0, 7)   # O
    game.move(0, 8)   # X
    
    # Store initial conditions
    initial_board = game.board()
    initial_current_player = game.current_player()
    initial_status = game.status()
    initial_winner = game.winner() 
    
    # Reset the game 
    game.reset()
    
    # Check that board is reset to empty state
    expected_empty = [[None] * 15 for _ in range(15)]
    assert game.board() == expected_empty
    
    # Check that history is cleared  
    assert game.history() == []
    
    # Check that game state returns to initial conditions
    assert game.current_player() == Player.X  # First player restored 
    assert game.status() == Status.IN_PROGRESS 
    assert game.winner() is None