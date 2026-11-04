"""
Protocol-level tests for the Caro game implementation.

These tests verify:
1. Runtime wiring: Main.py can be imported and run_demo executes correctly
2. Core behaviors: validation precedence, canonical nine-move horizontal win,
   reset behavior, and error handling
"""

import sys
from typing import cast

# Import test targets
import Main
import caro
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime entrypoint works correctly."""
    # Import and run the demo
    game = Main.run_demo()
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # Make moves until win
    game.move(7, 4)  # X
    game.move(6, 4)  # O
    game.move(7, 5)  # X
    game.move(6, 5)  # O
    game.move(7, 6)  # X
    game.move(6, 6)  # O
    game.move(7, 7)  # X
    game.move(6, 7)  # O
    game.move(7, 8)  # X - Win for X
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Any further attempt to move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
    
    # Make sure state unchanged after error
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Test invalid move outside bounds
    try:
        game.move(-1, 0) 
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
    
    try:
        game.move(0, 15)
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
    
    # Test invalid move on occupied cell
    game.move(0, 0)  # Valid move
    
    try:
        game.move(0, 0)  # Invalid: occupied cell
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected
    
    # Make sure state unchanged after error  
    assert game.board()[0][0] == Player.X
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play through sequence step by step
    moves = [
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X
    ]
    
    # Check that no win until last move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Unexpected win at step {i}"
    
    # Last move - X should win horizontally
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean state.""" 
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    game.move(0, 2)  # X
    
    # Check we're in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Check that board is clean
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)
    
    # Check that history is cleared  
    assert game.history() == []
    
    # Check that status and winner are reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Check that first player restored
    assert game.current_player() == Player.X


def test_module_exports():
    """Test that the public API is correctly exported."""
    # Check that expected symbols are available
    assert hasattr(caro, 'CaroGame')
    assert hasattr(caro, 'Player')
    assert hasattr(caro, 'Status') 
    assert hasattr(caro, 'Move')
    assert hasattr(caro, 'InvalidMoveError')
    assert hasattr(caro, 'GameOverError')

    # Check that they are the correct types
    assert isinstance(caro.Player.X, caro.Player)
    assert isinstance(caro.Status.IN_PROGRESS, caro.Status)
    assert isinstance(caro.Move(0, 0, Player.X), caro.Move)
    
    # Check that the game class works correctly
    game = caro.CaroGame()
    assert game.status() == caro.Status.IN_PROGRESS
    
    # Check errors are importable
    try:
        raise caro.InvalidMoveError
    except caro.InvalidMoveError:
        pass
    
    try:
        raise caro.GameOverError
    except caro.GameOverError:
        pass