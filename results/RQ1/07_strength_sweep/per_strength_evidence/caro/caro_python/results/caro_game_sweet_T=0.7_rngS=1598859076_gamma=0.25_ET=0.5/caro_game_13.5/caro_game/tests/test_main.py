"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected结果."""
   .game = run_demo()
    
    # Verify final state is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify final player to move was X (since X won)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """Test that validation rules are applied in the correct order."""
    game = CaroGame()
    
    # First, make valid moves to populate the board
    game.move(0, 0)  # X
    game.move(1, 1)  # O
	
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # GameOverError should be raised before any other validations if game is over
    # This test doesn't apply yet, but demonstrates future intent
  
    # InvalidMoveError on out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row index
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column index
        
    # InvalidMoveError on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied
        
    # Game still in progress - no changes after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
  

def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make seven moves, ending without a win
    moves = []
    for i in range(7):
        move_r, move_c = 3, i
        moves.append((move_r, move_c))
        game.move(move_r, move_c)
        
    # Check that no wins happened before ninth move
    assert game.status() == Status.IN_PROGRESS
    
    # Make move 8: O tries to counter on right
    game.move(3, 7)
	
    # Still no win 
    assert game.status() == Status.IN_PROGRESS
    
    # Make move 9: X forms the required Win
    game.move(3, 8)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
	
    # Check history is complete (9 moves)
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the game correctly resets to initial state."""
    game = CaroGame()
    
    # Make two moves  
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None 
            
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that the game state is reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Reset to first player

    
def test_game_over_error_raised_after_win():
    """Test that GameOverError is raised after game completion."""
    game = CaroGame()
    
    # Make winning nine moves  
    demo_moves = [
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4,),   # X forms initial 5-in-a-row  
        (3, 5), (3, 6),   # X extends  a line of 7 
        (3, 7), (3, 8)    # O tries to counter on right
    ]
    
    for row, col in demo_moves:
        game.move(row, col)
	
    # Game should now be in X_WON状态
    assert game.status() == Status.X_WON
	
    # Any further attempt to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)