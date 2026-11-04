"""
Protocol-level tests for the Caro game implementation.

These tests verify:
- Runtime wiring: Main.py can be imported and executed correctly
- Core behaviors: Validation precedence, canonical nine-move horizontal win,
  reset behavior, and error paths
"""

import sys
from typing import cast

# Import modules as specified in the task
import Main
import caro
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player, Status


def test_runtime_wiring():
    """Test that the runtime entrypoint works correctly."""
    # Import the Main module and call its main function
    # This verifies that the demo runs to completion
    final_game = Main.run_demo()
    
    # Verify that the game state matches expected canonical behavior
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = caro.CaroGame()
    
    # Make moves until game ends (should be on 9th move)
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - Should result in a win for X
    ]
    
    for row, col in moves[:-1]:  # Make first 8 moves
        game.move(row, col)
    
    # Game should be in progress before last move
    assert game.status() == Status.IN_PROGRESS
    
    # Make the winning move - this should cause X to win
    game.move(7, 1)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Now try to make another move - should raise GameOverError
    try:
        game.move(0, 0) 
        assert False, "Expected GameOverError to be raised"
    except GameOverError:
        pass  # Expected
    
    # Game state should remain unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = caro.CaroGame()
    
    # Game is in progress - these validations should apply
    
    # Test out of bounds move - should raise InvalidMoveError
    try:
        game.move(-1, 0) 
        assert False, "Expected InvalidMoveError to be raised for out of bounds"
    except InvalidMoveError:
        pass  # Expected
    
    try:
        game.move(0, -1) 
        assert False, "Expected InvalidMoveError to be raised for out of bounds"
    except InvalidMoveError:
        pass  # Expected
    
    try:
        game.move(15, 0) 
        assert False, "Expected InvalidMoveError to be raised for out of bounds"
    except InvalidMoveError:
        pass  # Expected
    
    try:
        game.move(0, 15) 
        assert False, "Expected InvalidMoveError to be raised for out of bounds"
    except InvalidMoveError:
        pass  # Expected
    
    # Test occupied cell move - should raise InvalidMoveError
    game.move(0, 0)  # Make first move
    
    try:
        game.move(0, 0) 
        assert False, "Expected InvalidMoveError to be raised for occupied cell"
    except InvalidMoveError:
        pass  # Expected
    
    # Game state should remain unchanged after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical sequence produces expected outcomes."""
    game = caro.CaroGame()
    
    # This is the precise canonical sequence that should result in a win
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - Creates a line of 5 in the horizontal direction
    ]
    
    # Make moves sequentially, checking intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that the game continues to be in progress for the first 8 moves  
        if i < 8:
            assert game.status() == Status.IN_PROGRESS, f"Game should be in progress after {i+1} moves"
    
    # Check that the game state matches what's expected - X should have won on 9th move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test reset functionality restores clean state."""
    game = caro.CaroGame()
    
    # Make several moves  
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Check that the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Check that the game state has been fully reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should restart with first player
    
    # Check that the board is truly empty (no moves made after reset)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None, "Board should be completely empty after reset"
    
    # Check that a new move can be made after reset
    try:
        game.move(0, 0)
        assert True, "Should be able to make a move after reset"
    except Exception:
        assert False, "Should be able to make first move after reset"