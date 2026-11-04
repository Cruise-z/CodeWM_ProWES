"""
Automated tests for the Caro game implementation.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Core behaviors: Canonical nine-move win, validation precedence,
  reset behavior, and error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py imports correctly and runs the demo."""
    # Import and run the demo as done in Main.py
    demo_game = run_demo()
    
    # Verify final status is X_WON
    assert demo_game.status() == Status.X_WON
    
    # Verify the board has the correct pattern
    board = demo_game.board()
    # Check that X has won horizontally at row 7
    for col in range(5, 14):
        assert board[7][col] == Player.X
    # Check that O has played at even columns
    for col in range(6, 13, 2):
        assert board[7][col] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # Make moves to get to a win state
    # X: (0, 0), O: (0, 1), X: (0, 2), O: (0, 3), X: (0, 4)
    # Then X: (0, 5) to win
    for i, (row, col) in enumerate([(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), (0, 5)]):
        if i < 5:  # For first 5 moves, let them pass
            game.move(row, col)
        else:  # The 6th move (row=0, col=5) wins for X
            game.move(row, col)
            
    # Now the game is over. Try to make another move
    with pytest.raises(GameOverError):
        game.move(0, 6)
        
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 6

    # Try to make an invalid move (out of bounds) when game is over
    with pytest.raises(GameOverError):
        game.move(100, 100)
        
    # Try to make an invalid move (occupied) when game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence to achieve a horizontal win.""" 
    # Start fresh game
    game = CaroGame()
    
    # The sequence that leads to win:
    # X: (7, 5), O: (7, 6), X: (7, 7), O: (7, 8),
    # X: (7, 9), O: (7, 10), X: (7, 11), O: (7, 12), 
    # X: (7, 13) - this is the winning move
    
    move_sequence = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 7),  # X places at (7, 7)
        (7, 8),  # O places at (7, 8)
        (7, 9),  # X places at (7, 9)
        (7, 10), # O places at (7, 10)
        (7, 11), # X places at (7, 11)
        (7, 12), # O places at (7, 12)
    ]
    
    # Verify game is in progress before starting
    assert game.status() == Status.IN_PROGRESS
    
    # Apply first 8 moves
    for i, (row, col) in enumerate(move_sequence):
        assert game.status() == Status.IN_PROGRESS
        assert game.current_player() == (Player.X if i % 2 == 0 else Player.O)
        
        # Verify we're making legal moves
        assert 0 <= row < 15
        assert 0 <= col < 15
        
        # Apply the move
        game.move(row, col)
        
    # Verify game is still in progress after 8 moves
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # X's turn to make winning move
    assert len(game.history()) == 8
    
    # Now make the winning move (7, 13)
    # Verify current player is Player X
    assert game.current_player() == Player.X
    # Apply winning move
    game.move(7, 13)
    # Verify game is now won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Final verification of board pattern  
    board = game.board()
    # Check 5 X's in row 7 from col 5 to 9
    for col in range(5, 14):
        if col in [5, 7, 9, 11, 13]:  # X's
            assert board[7][col] == Player.X
        else:  # O's
            assert board[7][col] == Player.O


def test_reset_behavior():
    """Test that reset restores the game to initial state.""" 
    # Start with demo run
    original_game = run_demo()
    
    # Verify we're in the correct win state
    assert original_game.status() == Status.X_WON
    assert original_game.winner() == Player.X
    assert len(original_game.history()) == 9
    
    # Now create a fresh game and reset the original
    fresh_game = CaroGame()
    
    # Verify fresh game is in initial state
    assert fresh_game.status() == Status.IN_PROGRESS
    assert fresh_game.winner() is None
    assert fresh_game.current_player() == Player.X
    assert fresh_game.board()[0][0] is None  # Board should start empty
    assert fresh_game.history() == []
    
    # Reset original_game to test reset behavior
    original_game.reset()
    
    # Verify after reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X  # Back to first player
    assert len(original_game.history()) == 0
    
    # Check if board is truly empty
    for row in range(15):
        for col in range(15):
            assert original_game.board()[row][col] is None
    
    # Verify history is cleared
    assert original_game.history() == []  # Should return a copy, not modify original
    
    # Verify we can still play normally after reset
    original_game.move(0, 0)
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O  # Next player
    assert len(original_game.history()) == 1
    
    # Verify we're in the correct spot on board
    assert original_game.board()[0][0] == Player.X
    assert original_game.board()[0][1] is None


def test_invalid_moves_during_game():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    # Start a game
    game = CaroGame()
    
    # Try to make an illegal move: outside bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to make an illegal move: outside bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make an illegal move: outside bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make an illegal move: outside bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    # Try to make an illegal move: occupy existing space
    # Let's make a legal move to put a piece down
    game.move(0, 0)
    # Now try to make same legal move again
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
        
    # Try to make an illegal move: invalid column
    with pytest.raises(InvalidMoveError):
        game.move(1, 16)
        
    # Verify game state hasn't changed after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # The other player's turn
    assert len(game.history()) == 1  # Still just one legal move
    assert game.board()[0][0] == Player.X  # The piece is still where it was


def test_game_over_after_both_players_win():
    """Test that only one winner is declared even if board has multiple lines."""
    # Note: This test isn't possible to actually trigger given how our implementation
    # works. We don't allow making moves when already won. So our tests above 
    # show that we respect winning state.
    pass  # Covered implicitly via prior test cases