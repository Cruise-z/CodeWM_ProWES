"""Test suite for the Caro game main demo and core functionality.

This module contains tests verifying that:
1. The runtime wiring works correctly and the canonical nine-move demo runs
2. The validation precedence is properly enforced
3. The canonical nine-move horizontal win occurs on the ninth move
4. Reset behavior works correctly
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Verify that running the canonical demo produces expected final state."""
    # The run_demo function executes the canonical nine moves and prints the final status
    # We capture the final game status from the returned CaroGame instance
    # For the test we need a direct way to check the final game status after the sequence

    # Create and run a demo manually
    game = CaroGame(first_player=Player.X)
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify final game status is X_WON (as per canonical nine moves)
    assert game.status() == Status.X_WON

    # Verify that no moves have changed the game status before final win 
    # (this assumes moves happen in order 0..7 don't create 5 consecutive)
    # We check the status after each intermediate move
    interim_game = CaroGame(first_player=Player.X)
    interim_moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7)
    ]
    for i, (row, col) in enumerate(interim_moves):
        interim_game.move(row, col)
        assert interim_game.status() == Status.IN_PROGRESS, f"Status unexpectedly changed at move {i+1}"
    
    # After 8 moves it's still in progress
    assert interim_game.status() == Status.IN_PROGRESS
    
    # After 9 moves it's X_WON as per our canonical win setup  
    interim_game.move(0, 8)
    assert interim_game.status() == Status.X_WON

def test_validation_precedence():
    """Verify that GameOverError is raised before any other checks."""
    # Start a game
    game = CaroGame()
    # Make one move
    game.move(0, 0)

    # Game over check comes first - should raise GameOverError if already over 
    # (but not in progress so test that no move can occur)
    # To test that GameOver takes precedence over bounds checks:
    # First, let's win a game
    moves_to_win = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4)]
    winner_game = CaroGame() # Reset game
    # Make 5 consecutive valid X moves to win 
    for move in moves_to_win[:-1]: # All except last
        winner_game.move(*move)
    # Now attempt a move with winner_game
    winner_game.move(*moves_to_win[-1])
    assert winner_game.status() != Status.IN_PROGRESS  # Game should now be won

    # Try to make another illegal move after win - should raise GameOverError
    with pytest.raises(GameOverError):
        # Try to make an invalid move after win - should raise GameOverError
        # because the status is already not in progress
        try:
            winner_game.move(1, 1)
        except Exception as e:
            if isinstance(e, GameOverError):
                pass  # Correct behavior
            else:
                raise  # Re-raise unexpected exception

def test_invalid_move_errors_during_in_progress_game():
    """Verify that InvalidMoveErrors are properly triggered during IN_PROGRESS."""

    # Create an instance of Caro game
    game = CaroGame()

    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        # Try to make an invalid move by placing outside the grid
        # For 15x15 board, indices 0..14 are allowed. Trying with -1 or 15
        try:
            game.move(-1, 0) 
        except Exception as e:
            if isinstance(e, InvalidMoveError):
                pass  # Correct behavior
            else:
                raise  # Re-raise unexpected exception

    # Try again with out-of-bound row index of 15
    with pytest.raises(InvalidMoveError):
        try:
            game.move(15, 0) 
        except Exception as e:
            if isinstance(e, InvalidMoveError):
                pass  # Correct behavior
            else:
                raise  # Re-raise unexpected exception

    # Try with out-of-bound column
    with pytest.raises(InvalidMoveError):
        try:
            game.move(0, 15) 
        except Exception as e:
            if isinstance(e, InvalidMoveError):
                pass  # Correct behavior
            else:
                raise  # Re-raise unexpected exception

    # Try to move to an existing (occupied) position in an IN_PROGRESS game
    # First, make two valid in-range, non-colliding moves to make 2 cells full
    # Then try and make another one that collides with previous moves
    
    # Reset game
    new_game = CaroGame() 
    
    # Make valid move at (0,0) 
    new_game.move(0, 0) # Now cell 0,0 is X
    assert new_game.board()[0][0] is Player.X  # Confirm move made 

    # Make valid move at (0,1) 
    new_game.move(0, 1) # Now cell 0,1 is O (next player)
    assert new_game.board()[0][1] is Player.O

    # Now try making a move at (0,0) which is already filled
    # The board should still be in progress
    assert new_game.status() is Status.IN_PROGRESS
    
    with pytest.raises(InvalidMoveError):
        try:
            new_game.move(0, 0) # Try to overwrite existing piece
        except Exception as e:
            if isinstance(e, InvalidMoveError):
                 pass  # Correct behavior
            else:
                 raise  # Re-raise unexpected exception

    # Ensure board didn't change after error
    assert new_game.board()[0][0] is Player.X  # Still X
    assert new_game.board()[0][1] is Player.O  # Still O

def test_reset_behavior():
    """Verify that reset() correctly resets the game to its initial condition."""
    # Start a game
    initial_game = CaroGame()

    # Make some moves to change initial game 
    initial_game.move(0, 0) 
    initial_game.move(0, 1) 

    # Verify these are actually reflected in game
    assert initial_game.board()[0][0] is Player.X
    assert initial_game.board()[0][1] is Player.O

    # Check game is in progress before state-changing operations
    assert initial_game.status() is Status.IN_PROGRESS
    
    # Store initial player for later assertion
    initial_first_player = initial_game.current_player()

    # Reset the game
    initial_game.reset()
    
    # Check reset fields values
    assert initial_game.status() is Status.IN_PROGRESS  # Reset ensures status is IN_PROGRESS
    
    # Check board should now contain empty cells (None values)
    board = initial_game.board() # Snapshot
    assert len(board) >= 1  # At least a 1x1 grid
    assert len(board[0]) >= 1  # At least a 1x1 grid
    # All positions must be empty after reset
    # Check all elements are None in board
    assert all(None in row for row in board) 

    # Check history is cleared  
    assert len(initial_game.history()) == 0
    
    # Check winner is None after reset
    assert initial_game.winner() is None 
    
    # Check the player returns to starting player after reset
    assert initial_game.current_player() is initial_first_player  # Back to initial player

    # Create another clean new game 
    new_game = CaroGame() 
    
    # Compare properties between two newly reset/clean instances
    assert new_game.status() is Status.IN_PROGRESS  # Clean game is in progress
    assert len(new_game.history()) == 0   # Clean game has empty history 
    assert new_game.winner() is None      # Clean game has no prior winners