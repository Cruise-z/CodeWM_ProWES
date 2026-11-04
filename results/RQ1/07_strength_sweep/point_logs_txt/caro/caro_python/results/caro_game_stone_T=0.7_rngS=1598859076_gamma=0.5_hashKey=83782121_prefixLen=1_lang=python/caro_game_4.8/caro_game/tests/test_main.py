"""
Tests for the Caro game main entry point and core functionality.

This file contains protocol-level tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Canonical nine-move horizontal win behavior
- Validation precedence (GameOverError before other checks)
- Reset behavior restoring clean state
- Error paths (InvalidMoveError for invalid moves)
"""

import pytest
from typing import Any

# Import from the main modules
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.py imports correctly and runs the demo successfully."""
    # Verify we can import and execute the demo
    demo_result = run_demo()
    
    # Verify the result is a CaroGame instance
    assert isinstance(demo_result, CaroGame)
    
    # Verify final status is X_WON
    assert demo_result.status() == Status.X_WON
    
    # Verify we had exactly 9 moves
    assert len(demo_result.history()) == 9
    
    # Verify final player was X (since X went first and made the winning move)
    assert demo_result.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Start a game and play until it ends
    game = CaroGame()
    
    # Play the winning sequence
    winning_moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    for row, col in winning_moves:
        game.move(row, col)
        
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify game state didn't change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.current_player() == Player.X  # Still X's turn since game is over


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move at an out-of-bounds position
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds (valid rows: 0-14)
        
    # Try to make a move at an out-of-bounds position (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move on an already occupied cell
    # First make a move
    game.move(7, 0)
    # Then try to make a move on same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
        
    # Verify game state remained the same
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only the first move
    assert game.current_player() == Player.O  # Player O should now play


def test_canonical_nine_move_win() -> None:
    """Test the exact nine-move sequence for horizontal win scenario."""
    # Start fresh game
    game = CaroGame()
    
    # The sequence from the design
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    # Verify status before moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Apply moves one by one and verify intermediate steps
    for i, (row, col) in enumerate(moves):
        # Verify we're still in progress (no one wins before 9th move)
        if i < 8:  # Not yet the 9th move
            assert game.status() == Status.IN_PROGRESS
            
        # Perform the actual move
        game.move(row, col)
        
        # Verify move was recorded
        assert len(game.history()) == i + 1
        
        # Verify current player toggles correctly
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert game.current_player() == expected_player
    
    # Final verification: game should now be won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify exact moves and history
    expected_moves = [
        Move(7, 0, Player.X),
        Move(7, 1, Player.O),
        Move(7, 2, Player.X),
        Move(7, 3, Player.O),
        Move(7, 4, Player.X),
        Move(7, 5, Player.O),
        Move(7, 6, Player.X),
        Move(7, 7, Player.O),
        Move(7, 8, Player.X)
    ]
    
    assert game.history() == expected_moves
    assert isinstance(game.board(), list)


def test_reset_behavior() -> None:
    """Test that reset() restores the board to initial clean state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Perform the winning moves
    winning_moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    for row, col in winning_moves:
        game.move(row, col)
        
    # Verify game is finished
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Now reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should revert to initial first player
    assert isinstance(game.board(), list)
    assert all(cell is None for row in game.board() for cell in row)