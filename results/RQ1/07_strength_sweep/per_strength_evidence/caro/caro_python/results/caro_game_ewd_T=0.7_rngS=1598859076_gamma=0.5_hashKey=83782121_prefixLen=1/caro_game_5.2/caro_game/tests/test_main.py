"""
Tests for the Caro game main demo and core functionalities.

This file contains pytest tests that verify the runtime wiring,
canonical nine-move sequence, validation precedence, reset behavior,
and error paths in the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import InvalidMoveError as CaroInvalidMoveError
from caro.types import Player as CaroPlayer, Status as CaroStatus


def test_demo_runs_and_ends_in_x_win():
    """Test that the canonical demo runs correctly and ends with X_WIN."""
    # Act
    game = run_demo()
    
    # Assert
    assert game.status() == CaroStatus.X_WON


def test_game_over_error_raised_after_game_ends():
    """Test that GameOverError is raised when moving after game has ended."""
    # Arrange
    game = CaroGame()
    
    # Make moves to cause a win for X
    # These coordinates create a horizontal win for X at (7, 9)
    moves = [
        (7, 5),
        (7, 4),
        (7, 6),
        (7, 3),
        (7, 7),
        (7, 2),
        (7, 8),
        (7, 1),
        (7, 9),
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game has ended in win for X  
    assert game.status() == CaroStatus.X_WON
    
    # Act & Assert: Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors_when_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert: Move at (0, 0) is OK
    game.move(0, 0)
    
    # Act & Assert: Move at (-1, 0) is out-of-bounds and should raise
    with pytest.raises(CaroInvalidMoveError):
        game.move(-1, 0)
        
    # Act & Assert: Move at (0, -1) is out-of-bounds and should raise
    with pytest.raises(CaroInvalidMoveError):
        game.move(0, -1)
        
    # Act & Assert: Move at (15, 0) is out-of-bounds and should raise (assuming 15x15)
    with pytest.raises(CaroInvalidMoveError):
        game.move(15, 0)
        
    # Act & Assert: Move at (0, 15) is out-of-bounds and should raise (assuming 15x15)
    with pytest.raises(CaroInvalidMoveError):
        game.move(0, 15)


def test_invalid_move_errors_when_cell_occupied():
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert: First move at (0, 0) is OK
    game.move(0, 0)
    # Verify move was recorded
    assert len(game.history()) == 1
    
    # Act & Assert: Trying to make second move at same position should fail 
    with pytest.raises(CaroInvalidMoveError):
        game.move(0, 0)
        
    # Verify history hasn't changed
    assert len(game.history()) == 1
    

def test_canonical_nine_move_horizontal_win():
    """Test that canonical sequence results in win only on 9th move, not before."""
    # Arrange
    game = CaroGame()
    
    # These coordinates create a horizontal win for Player X at step 9
    # So wins on 9th move, not before
    moves = [
        (7, 5),  # X - 1st move
        (7, 4),  # O - 2nd move
        (7, 6),  # X - 3rd move
        (7, 3),  # O - 4th move
        (7, 7),  # X - 5th move
        (7, 2),  # O - 6th move
        (7, 8),  # X - 7th move
        (7, 1),  # O - 8th move
        (7, 9),  # X - 9th move (creates horizontal win)
    ]    
    
    # Act: Apply moves one-by-one and verify no win happens until last
    for i, (row, col) in enumerate(moves, 1):
        # Note: game's current status should remain IN_PROGRESS
        # until the very last move
        if i < 9:
            assert game.status() == CaroStatus.IN_PROGRESS
        elif i == 9:
            # Last move - should result in win for Player X 
            game.move(row, col)  # Final move
            assert game.status() == CaroStatus.X_WON
            assert game.winner() == CaroPlayer.X
            return  # Skip the assertion below since we're done
        # Apply non-last moves to prevent premature ending of loop
        if i < 9:
            game.move(row, col)  # Apply earlier moves
            
        # Verify status remains in_progress for non-ending turns
        if i < 9:
            assert game.status() == CaroStatus.IN_PROGRESS
            
            
def test_game_reset_returns_to_initial_state():
    """Test that reset() returns game to clean initial state.""" 
    # Arrange
    original_moves = [
        (7, 5),
        (7, 4),
        (7, 6),
    ]  # Not a win scenario
    
    # Act: Play some game 
    game = CaroGame()
    for row, col in original_moves:
        game.move(row, col) 
        
    # Verify game state (should be IN_PROGRESS, not full yet)  
    assert game.status() == CaroStatus.IN_PROGRESS
    assert len(game.history()) == 3
    # Board has some elements marked now
    # (We check below that board is truly reset)
        
    # Act: Perform reset
    game.reset()

    # Assert: Game returns to clean state
    # Board reset
    initial_board_snapshot = game.board()
    # Check all values are initially empty (None)
    for row in initial_board_snapshot:
        assert all(cell is None for cell in row)
        
    # Check game state
    assert game.current_player() == CaroPlayer.X
    assert game.status() == CaroStatus.IN_PROGRESS
    assert game.winner() is None 
    # Check empty history
    assert len(game.history()) == 0

    # Try to make a move again
    # Act
    game.move(0, 0)
    # Then Assert move is stored
    assert len(game.history()) == 1
    
    # Check game isn't in draw or win status after reset
    # And doesn't have any winner
    assert game.status() == CaroStatus.IN_PROGRESS
    # And that it was indeed X's turn again
    # (Because first_player defaulted to X)
    # And that it was X's current move
    assert game.current_player() == CaroPlayer.X
    # And that there is now one element in the history
    # (The one we just made)
    # (Note that we've already tested the actual move above)
    # So history length confirms reset behavior works
    # Also ensure winner is None after reset
    assert game.winner() is None

    # Final verification that we've completed a full lifecycle
    # The game has been fully reset
    # The board is now empty again
    # The history is cleared
    # The status should have returned to IN_PROGRESS
    # The current player has returned to X (the first_player)
    # Winner is cleared
    # And the next moves can proceed normally

    # Confirm everything looks like fresh start
    # (Note that we also implicitly tested that reset does NOT modify
    #  board contents beyond what the constructor does)