"""
Protocol-level pytest tests for the Caro game implementation.

These tests verify:
1. Runtime wiring: Main.py entrypoint executes correctly
2. Core behaviors: validation precedence, canonical nine-move win, reset behavior
3. Error paths: GameOverError and InvalidMoveError handling
"""

import sys
from typing import List

# Import test targets
from Main import run_demo
import caro
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime entrypoint works correctly and returns expected final state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play till end
    game = CaroGame()
    
    # Play moves until win
    moves = [
        (7, 5), (8, 5),   # X, O
        (7, 6), (8, 6),   # X, O
        (7, 7), (8, 7),   # X, O
        (7, 8), (8, 8),   # X, O
        (7, 9),           # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Now game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Expected GameOverError to be raised"
    except GameOverError:
        pass  # Expected
    
    # Game state unchanged after error
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors():
    """Test InvalidMoveError is raised appropriately for various invalid scenarios."""
    
    # Game not in progress - will be tested in validation precedence case above
    game = CaroGame()
    
    # Test 1: Out of bounds move
    try:
        game.move(-1, 0) 
        assert False, "Expected InvalidMoveError for negative row"
    except InvalidMoveError:
        pass  # Expected
    
    try:
        game.move(0, 15) 
        assert False, "Expected InvalidMoveError for column out of bounds"
    except InvalidMoveError:
        pass  # Expected
    
    # Test 2: Occupied cell move - play a move then try to occupy same spot
    game.move(0, 0)  # Valid move
    
    try:
        game.move(0, 0) 
        assert False, "Expected InvalidMoveError for occupied cell"
    except InvalidMoveError:
        pass  # Expected
    
    # Game state unchanged after error  
    assert game.board()[0][0] == Player.X  # Cell remains occupied
    assert game.current_player() == Player.O  # Next player hasn't changed
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that creates a horizontal win for X on ninth move."""
    
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 5), (8, 5),   # X, O
        (7, 6), (8, 6),   # X, O
        (7, 7), (8, 7),   # X, O
        (7, 8), (8, 8),   # X, O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Check that no win occurs after moves 1-8
        assert game.status() == Status.IN_PROGRESS
    
    # Now play 9th move to create a line of 5
    game.move(7, 9)  # X on row 7, column 9
    
    # Check that X now wins 
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the game's reset method properly resets to initial clean state."""
    
    # Play some moves to make state non-trivial  
    game = CaroGame()
    moves = [
        (0, 0), (1, 1),   # X, O
        (2, 2), (3, 3),   # X, O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Check pre-reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # X goes second in this scenario
    assert len(game.history()) == 4
    
    # Reset the game 
    game.reset()
    
    # Check that reset restored clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored 
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check that board is completely empty  
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None