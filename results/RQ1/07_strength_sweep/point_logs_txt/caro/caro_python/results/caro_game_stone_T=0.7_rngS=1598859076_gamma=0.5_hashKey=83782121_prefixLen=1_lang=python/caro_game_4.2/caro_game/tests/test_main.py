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
    
    # Verify the board has the correct configuration (9 moves played)
    board = final_game.board()
    assert board[7][7] == Player.X  # First move
    assert board[7][6] == Player.O  # Second move
    assert board[7][11] == Player.X  # Ninth move (winning move)
    
    # Verify history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X

    # Verify winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 7)  # X
    game.move(6, 7)  # O
    game.move(7, 8)  # X
    game.move(6, 8)  # O
    game.move(7, 9)  # X
    game.move(6, 9)  # O
    game.move(7, 10)  # X
    game.move(6, 10)  # O
    game.move(7, 11)  # X - should result in win for X
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)
        
    # Also check that we haven't changed state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

    # Try to make an illegal move while game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_moves_during_progress():
    """Test that InvalidMoveError is properly raised for invalid moves during progress."""
    game = CaroGame()
    
    # Try to make a move outside the board - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move on an already occupied cell - should raise InvalidMoveError
    game.move(7, 7)  # X places first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place O on same cell
    
    # Try to make a move with negative column - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)
        
    # Try to make a move beyond the board boundary - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Out of bounds row
        
    # Try to make a move beyond the board boundary - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Out of bounds column
        
    # Verify game state hasn't changed due to failed moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only one valid move
    assert game.current_player() == Player.O  # Player O should have next turn


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence for horizontal win behavior."""
    # Initialize fresh game
    game = CaroGame()
    
    # The sequence from Main.py
    moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - should create a horizontal win for X
    ]
    
    # Track game states throughout moves
    for i, (row, col) in enumerate(moves):
        # Check game state before each move except first
        if i > 0:
            if i < 8:  # Not yet on the last move, so game should be in progress
                assert game.status() == Status.IN_PROGRESS
            else:  # On the last move, should have won
                assert game.status() == Status.X_WON
                
        # Perform the move
        game.move(row, col)
        
    # Final verification
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.X  # Current player doesn't change after win


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start with demo to get into a game state
    original_game = run_demo()
    
    # Now reset the game
    original_game.reset()
    
    # Check all aspects of reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # Default first player
    assert original_game.board() == [
        [None] * 15 for _ in range(15)
    ]  # Board should be all None
    
    # Try making a move again - should succeed
    original_game.move(7, 7)
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 1
    assert original_game.current_player() == Player.O


def test_game_over_error_after_win():
    """Test that GameOverError is properly raised after wins are detected."""
    # Start a game
    game = CaroGame()
    
    # Perform moves to create a win for X
    # Horizontal win pattern starting at (7, 7) to (7, 11)
    game.move(7, 7)  # X
    game.move(6, 7)  # O
    game.move(7, 8)  # X
    game.move(6, 8)  # O
    game.move(7, 9)  # X
    game.move(6, 9)  # O
    game.move(7, 10)  # X
    game.move(6, 10)  # O
    game.move(7, 11)  # X - win
    
    # Verify game has ended
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Try to make a move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(6, 11)
        
    # Try to make a move to an already occupied spot - should raise GameOverError 
    # (this is an extra verification that we're checking game state properly)
    with pytest.raises(GameOverError):
        # Already occupied space
        game.move(7, 7)
        
    # Verify we didn't change anything
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.X  # Player X's turn in the original position was already done