"""Test suite for the Caro game main demonstration and core functionality.

This module contains tests for:
- Runtime wiring and the canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and reaches X_WON status."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the demo
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    # Create a game and let it end in a win
    game = CaroGame(first_player=Player.X)
    
    # Make moves to get to a win state (horizontal line of 5 for X)
    moves = [
        (7, 7),  # X move 1
        (7, 8),  # O move 1
        (7, 6),  # X move 2
        (7, 9),  # O move 2
        (7, 5),  # X move 3
        (7, 10), # O move 3
        (7, 4),  # X move 4
        (7, 11), # O move 4
        (7, 3),  # X move 5 - this completes the line of 5
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Now the game should be in X_WON status, meaning it's over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    # Not testing the actual coordinates since they don't matter for GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # State should remain unchanged after the GameOverError
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    

def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells in IN_PROGRESS games."""
    # Create an IN_PROGRESS game
    game = CaroGame(first_player=Player.X)
    
    # Try to make an invalid move out-of-bounds (negative coordinates)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make an invalid move out-of-bounds (beyond board limits)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Board size is 15, so valid row indices are 0-14
        
    # Try to make an invalid move on an occupied cell
    # First, make a valid move
    game.move(0, 0)  # Valid move
    assert game.current_player() == Player.O  # Current player should now be O
    
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Should fail since it's occupied
        
    # Ensure that the game state remains unchanged
    assert game.board()[0][0] == Player.X  # Cell still has X
    assert game.current_player() == Player.O  # Still O's turn
    assert game.status() == Status.IN_PROGRESS  # Game still in progress
    assert len(game.history()) == 1  # History only has one move


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in an X win on the 9th move."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # The moves that will lead to X winning horizontally (top row)
    moves = [
        (7, 7),  # X move 1
        (7, 8),  # O move 1
        (7, 6),  # X move 2
        (7, 9),  # O move 2
        (7, 5),  # X move 3
        (7, 10), # O move 3
        (7, 4),  # X move 4
        (7, 11), # O move 4
        (7, 3),  # X move 5 - this completes the line of 5
    ]
    
    # Make each move and verify game state after each one
    for i, (row, col) in enumerate(moves):
        # Before the last move, game should still be in progress
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
            
        # Make the move
        game.move(row, col)
        
        # After making a move, verify current player changed appropriately
        # Odd-numbered moves (after X plays, O plays next)
        # We want to check that after each X move, O plays next
        # After 8 moves total (0-based), X just played, O should play next
        # 8 moves total means X played on move 0, 2, 4, 6, 8
        # So after the 8th move (0-based index 7), O just played, X should play next
        # That corresponds to move 8, which is the 9th move in human counting
        
        # Even number moves correspond to X playing, odd numbers to O playing
        # 0 based indexing: moves[0], moves[1], ..., moves[7]
        # So:
        # Moves 0, 2, 4, 6, 8 -> X (even indices) 
        # Moves 1, 3, 5, 7 -> O (odd indices)
        # After 8 moves we've had 4 X moves and 4 O moves
        # The 9th move is a move by X (even index 8)
        # Check status after the 8th move - should still be in progress
        # Check status after the 9th move - should have won for X
        # If we're at the 8th move in human counting, we finished the 9th move in code (index 8)
        # Index 8 corresponds to X move 5
        # That corresponds to the 9th move
        # After 8 moves it's still in progress
        # After 9 moves it's X_WON (9th move completed 5-in-a-row)
        
        # Check state after each individual move
        # After 8 moves (0 through 7): should still be IN_PROGRESS
        # After 9 moves (0 through 8): should have X_WON (9th move caused win)
        expected_status_after_moves = [
            Status.IN_PROGRESS,  # After 1st move
            Status.IN_PROGRESS,  # After 2nd move
            Status.IN_PROGRESS,  # After 3rd move
            Status.IN_PROGRESS,  # After 4th move
            Status.IN_PROGRESS,  # After 5th move
            Status.IN_PROGRESS,  # After 6th move
            Status.IN_PROGRESS,  # After 7th move
            Status.IN_PROGRESS,  # After 8th move
            Status.X_WON,        # After 9th move
        ]
        
        expected_status_index = min(i, len(expected_status_after_moves) - 1)
        assert game.status() == expected_status_after_moves[expected_status_index]
    
    # Final check: verify game actually finished with X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset properly clears the game state."""
    # Create and perform some moves to change the game state
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to get to an interesting state
    moves = [
        (0, 0),
        (0, 1),
        (0, 2),
        (0, 3),
        (0, 4),
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify that game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.current_player() == Player.O  # O's turn after X made 5 moves
    assert game.board()[0][0] == Player.X  # First move filled by X
    assert game.board()[0][1] == Player.O  # Second move filled by O
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS  # Game resets to progress
    assert game.winner() is None  # No winner anymore
    assert len(game.history()) == 0  # History cleared
    
    # Check board is empty
    board = game.board()
    for i in range(len(board)):
        for j in range(len(board[i])):
            assert board[i][j] is None  # All cells should be None
            
    # Current player should be first player again
    assert game.current_player() == Player.X  # First player restored
    
    # Check that resetting preserves board dimensions
    assert len(board) == 15
    assert len(board[0]) == 15