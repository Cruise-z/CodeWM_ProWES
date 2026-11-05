"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that runtime wiring works and canonical nine-move sequence results in X win."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board state has X winning horizontally in first row
    board_state = final_game.board()
    # First row should have 5 X's in a row: indices 0-4
    for i in range(5):
        assert board_state[0][i] == Player.X
    
    # Verify no wins before ninth move
    # Recreate game state after 8 moves, which should not have a winner
    game_before_ninth = CaroGame()
    moves_before_ninth = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
    ]
    for row, col in moves_before_ninth:
        game_before_ninth.move(row, col)
    
    assert game_before_ninth.status() == Status.IN_PROGRESS
    

def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
        
    # Verify game state unchanged
    assert game.status() == Status.X_WON
    
    # Reset the game for next part of test
    game.reset()
    
    # Make a valid move to put us in play
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    
    # Move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Already occupied
    
    # Verify game state unchanged  
    assert game.current_player() == Player.O  # Should not have changed
    assert game.status() == Status.IN_PROGRESS
    

def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
            
    # Verify history is cleared
    assert game.history() == []
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is reset to first player (X)
    assert game.current_player() == Player.X
    
    # Verify starting player restored 
    assert game._first_player == Player.X  # Accessing private attribute just for the test verification