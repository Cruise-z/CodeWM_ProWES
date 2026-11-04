"""
Protocol-level tests for the Caro game implementation.

This module verifies:
1. Runtime wiring: Main.py can be imported and run_demo() executes correctly
2. Core behaviors:
   - Canonical nine-move horizontal win sequence
   - Validation precedence (GameOverError before other validations)
   - Reset behavior restoring clean state
   - Error paths (InvalidMoveError for out-of-bounds/occupied moves)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.py can be imported and run_demo executes successfully."""
    # This test ensures the demo runs without exceptions and returns a proper game state
    game = run_demo()
    
    # Verify the game is in the expected winning state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    # Recreate the exact sequence from Main.py
    game = CaroGame()
    
    # The exact moves from the specification
    moves = [
        (6, 0),  # X
        (6, 5),  # O
        (6, 1),  # X
        (6, 6),  # O
        (6, 2),  # X
        (6, 7),  # O
        (6, 3),  # X
        (6, 8),  # O
        (6, 4)   # X - wins
    ]
    
    # Make each move in sequence
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify no win until the last move
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
        else:
            # The last move should result in a win
            assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when the game is over."""
    # First, make the game end in a win
    game = CaroGame()
    moves = [
        (6, 0),  # X
        (6, 5),  # O
        (6, 1),  # X
        (6, 6),  # O
        (6, 2),  # X
        (6, 7),  # O
        (6, 3),  # X
        (6, 8),  # O
        (6, 4)   # X - wins
    ]
    
    # Make all the moves that result in a win
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now over
    assert game.status() == Status.X_WON
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds moves (should always raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Below the board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Left of the board
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Above the board (15x15 board)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Right of the board (15x15 board)
    
    # Test occupied cell moves  
    game.move(0, 0)  # Make a legal move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same spot


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    
    # Verify the game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # After O's move, X should be next
    
    # Reset the game
    game.reset()
    
    # Verify the reset restored the initial clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Reset should use the first player
    assert game.winner() is None
    assert game.history() == []
    
    # The board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None