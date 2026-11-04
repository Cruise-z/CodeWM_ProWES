"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine,
including runtime wiring, validation precedence, canonical win conditions,
and reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify the game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the expected configuration
    board_state = final_game.board()
    
    # Check that the winning line is present
    # The last move should be at (7, 4) which completes the horizontal line
    assert board_state[7][4] == Player.X
    
    # Check that the board is not full (since we didn't fill it completely)
    # but we know it has a winner, so the board should have some content
    # and the game is over


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play it to completion
    game = CaroGame()
    
    # Play moves to win as X
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - this should cause a win
    ]
    
    # Execute moves until win
    for row, col in moves[:-1]:  # Don't execute last move yet
        game.move(row, col)
    
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now execute the winning move
    game.move(7, 4)  # This should result in X_WIN
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for invalid moves."""
    game = CaroGame()
    
    # Test moving outside bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds for 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds for 15x15 board
    
    # Test moving to occupied cell
    game.move(0, 0)  # Valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell again


def test_canonical_nine_move_win() -> None:
    """Test that the canonical nine-move sequence creates a horizontal win on move 9."""
    # Start fresh game
    game = CaroGame()
    
    # These are the exact moves from the canonical sequence
    # The sequence creates a horizontal line of 5 X's on row 7, then blocks with O's
    # before completing the win on the ninth move
    moves = [
        (7, 0),  # X places at (7, 0)
        (6, 0),  # O places at (6, 0)
        (7, 1),  # X places at (7, 1)
        (6, 1),  # O places at (6, 1)
        (7, 2),  # X places at (7, 2)
        (6, 2),  # O places at (6, 2)
        (7, 3),  # X places at (7, 3)
        (6, 3),  # O places at (6, 3)
        (7, 4),  # X places at (7, 4) - creates horizontal win for X
    ]
    
    # Process moves one by one
    for i, (row, col) in enumerate(moves):
        # Check that prior to each move, the game is still in progress
        if i < len(moves) - 1:  # Not the last move
            assert game.status() == Status.IN_PROGRESS
            
        # Make the move
        game.move(row, col)
        
        # Check if this is the winning move (the 9th move)
        if i == len(moves) - 1:  # Last move
            # Game should now be won
            assert game.status() == Status.X_WON
        else:
            # Games should still be in progress
            assert game.status() == Status.IN_PROGRESS
    
    # Final verification: check history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Final verification: check final board has X in position (7, 4)
    board = game.board()
    assert board[7][4] == Player.X
    assert board[7][3] == Player.X
    assert board[7][2] == Player.X
    assert board[7][1] == Player.X
    assert board[7][0] == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    # Start a game and play it to completion
    game = CaroGame()
    
    # Play canonical sequence to win
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - win
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board = game.board()
    for i in range(len(board)):
        for j in range(len(board[i])):
            assert board[i][j] is None
    
    # Try to make a move after reset - should work normally
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn now
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 0
    assert game.history()[0].col == 0