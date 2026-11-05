"""Automated tests for the Caro game implementation.

This file contains protocol-level tests that verify:
1. Runtime wiring: Main.py imports and runs correctly
2. Core game behaviors: validation precedence, canonical win, reset behavior
3. Error handling: GameOverError and InvalidMoveError usage
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py runs correctly and produces expected final state."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board has the correct pattern
    board_state = final_game.board()
    # Check that the first row has 5 X's in a row (indices 0-4)
    for col in range(5):
        assert board_state[0][col] == Player.X
    # Check that positions 5-14 are empty
    for col in range(5, 15):
        assert board_state[0][col] is None


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until it ends
    game = CaroGame()
    # Play moves to create a win for X
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
        
    # Try to make a move outside bounds - should raise InvalidMoveError
    # (but only if game is still in progress, which it shouldn't be here)
    # However, let's verify our specific ordering works by resetting and testing
    game.reset()
    # Now play until a draw or win, then try invalid move
    # Let's make a few valid moves first
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    # Try to make invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds on row
    # Try to make invalid move (occupied)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence leads to X win on ninth move."""
    # Create new game
    game = CaroGame(first_player=Player.X)
    
    # The sequence from main
    moves = [
        (0, 0),  # X move
        (1, 0),  # O move
        (0, 1),  # X move
        (1, 1),  # O move
        (0, 2),  # X move
        (1, 2),  # O move
        (0, 3),  # X move
        (1, 3),  # O move
        (0, 4),  # X move - this should create a horizontal win for X
    ]
    
    # Track each move and check results
    for i, (row, col) in enumerate(moves):
        # Check game isn't won yet (except for last move)
        if i < 8:  # Before last move
            assert game.status() == Status.IN_PROGRESS
        else:  # On last move
            assert game.status() == Status.IN_PROGRESS  # Not yet won
            game.move(row, col)  # Now play the win move
            assert game.status() == Status.X_WON  # Should be won now
            assert game.winner() == Player.X
            break
        
        # Play the move
        game.move(row, col)
        
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        # Verify history is updated correctly
        assert len(game.history()) == i + 1


def test_reset_behavior():
    """Test that reset() restores the game to initial clean state."""
    # Create and play a game
    game = CaroGame()
    
    # Play some moves
    moves = [
        (0, 0),  # X
        (1, 1),  # O
        (2, 2),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next player after X, O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify game is now back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can play again
    game.move(0, 0)  # X should be able to make a move
    assert game.current_player() == Player.O


def test_error_paths():
    """Test various error conditions and their proper exception raising."""
    # Test GameOverError on already finished game
    game = CaroGame()
    # Finish the game with a win
    win_moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - win
    ]
    for row, col in win_moves:
        game.move(row, col)
        
    # Try to make a move on finished game
    with pytest.raises(GameOverError):
        game.move(5, 5)
        
    # Test InvalidMoveError on invalid moves
    game.reset()
    
    # Try to make move out of bounds (row too high)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to make move out of bounds (column too high)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make move on occupied space
    game.move(0, 0)  # X at 0,0
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite
        
    # Try to make move on occupied space with negative coords
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds