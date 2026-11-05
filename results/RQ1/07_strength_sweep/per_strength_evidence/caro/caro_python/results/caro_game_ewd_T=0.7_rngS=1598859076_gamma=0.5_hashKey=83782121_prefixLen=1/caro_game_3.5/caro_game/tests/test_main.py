"""
Automated tests for the Caro game implementation.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Core behaviors: validation precedence, canonical nine-move horizontal win,
  reset behavior, and error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py executes correctly and produces expected final state."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify board has correct pattern
    board = final_game.board()
    # Check that X has five in a row horizontally at row 7
    for col in range(5):
        assert board[7][col] == Player.X
    # Check that O has moved at positions 5 and 6
    assert board[7][5] == Player.O
    assert board[7][6] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Start a game and play until it ends
    game = CaroGame(first_player=Player.X)
    # Play moves to get to a win state
    game.move(7, 0)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    game.move(7, 6)  # O
    game.move(7, 2)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X - this should cause a win for X
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    # (but only if game isn't over yet, so we test with a fresh game)
    fresh_game = CaroGame()
    # Take a move
    fresh_game.move(0, 0)
    # Try to take the same cell again
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 0)
        
    # Try to make a move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        fresh_game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        fresh_game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 15)
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, -1)


def test_canonical_nine_move_horizontal_win():
    """Test the specific nine-move sequence results in a horizontal win for X."""
    # Start with a fresh game state
    game = CaroGame(first_player=Player.X)
    
    # Apply moves one by one
    # X at (7, 0)
    game.move(7, 0)
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current player is O
    assert game.current_player() == Player.O
    
    # O at (7, 5)
    game.move(7, 5)
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current player is X
    assert game.current_player() == Player.X
    
    # X at (7, 1)
    game.move(7, 1)
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current player is O
    assert game.current_player() == Player.O
    
    # O at (7, 6)
    game.move(7, 6)
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current player is X
    assert game.current_player() == Player.X
    
    # X at (7, 2)
    game.move(7, 2)
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current player is O
    assert game.current_player() == Player.O
    
    # O at (7, 7)
    game.move(7, 7)
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current player is X
    assert game.current_player() == Player.X
    
    # X at (7, 3)
    game.move(7, 3)
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current player is O
    assert game.current_player() == Player.O
    
    # O at (7, 8)
    game.move(7, 8)
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current player is X
    assert game.current_player() == Player.X
    
    # X at (7, 4) - this should complete the win for X
    game.move(7, 4)
    # Verify game is now won
    assert game.status() == Status.X_WON
    # Verify winner is X
    assert game.winner() == Player.X
    # Verify current player didn't change after win
    assert game.current_player() == Player.X
    # Verify history shows exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board has X in the right positions for the win
    board = game.board()
    # Check horizontal line at row 7
    for col in range(5):
        assert board[7][col] == Player.X
    # Check that O was placed elsewhere 
    assert board[7][5] == Player.O
    assert board[7][6] == Player.O
    assert board[7][7] == Player.O
    assert board[7][8] == Player.O


def test_reset_behavior():
    """Test that reset restores the board to initial clean state."""
    # Start a game and play several moves to make it non-trivial
    game = CaroGame()
    # Play some moves to establish a game state
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    game.move(2, 2)  # X
    
    # Verify game has non-default state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    # Check that some positions are occupied
    # Note: The actual positions depend on how we play the sequence, so just verify the structure.
    
    # Now call reset
    game.reset()
    
    # Verify game is now back to initial state
    # Board should be empty (default 15x15)
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should revert to first player (Player.X)
    assert game.current_player() == Player.X
    # And first_player should remain X (default)
    assert game._first_player == Player.X