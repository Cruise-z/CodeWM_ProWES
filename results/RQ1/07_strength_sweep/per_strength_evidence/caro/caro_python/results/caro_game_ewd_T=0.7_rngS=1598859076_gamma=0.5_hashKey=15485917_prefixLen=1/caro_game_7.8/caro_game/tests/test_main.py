""" Automated tests for the Caro game runtime and core behavior.

These tests validate the protocol-compliant implementation by
checking:
1. Runtime wiring: Main.py can run the demo and produce the expected final game
2. Core rules: Validation precedence, horizontal nine-move win, reset functionality, and error conditions

Tests are deterministic and headless, depending only on caro modules and Main.py
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_demo_wiring_and_final_state():
    """Test that the demo runs correctly and produces expected final game state."""
    final_game = run_demo()
    
    # Check final status
    assert final_game.status() == Status.X_WON
    
    # Check final board shows the winning move
    board = final_game.board()
    assert board[0][0] == Player.X
    assert board[0][1] == Player.X  
    assert board[0][2] == Player.X
    assert board[0][3] == Player.X
    assert board[0][4] == Player.X
    
    # Check final history length is 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError takes precedence over all other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # First make some valid moves until we're in progress
    game.move(0, 0)  # Player X
    game.move(1, 0)  # Player O
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
        
    # Now win the game
    game.move(0, 1)  # Player X
    game.move(0, 2)  # Player O  
    game.move(0, 3)  # Player X
    game.move(0, 4)  # Player O
    
    assert game.status() == Status.X_WON
    
    # Try to make another move - this SHOULD fail immediately 
    with pytest.raises(GameOverError): 
        game.move(0, 5)

    # History should still be 5 moves, state unchanged
    assert len(game.history()) == 5
    assert game.status() == Status.X_WON
    
    # Try to make a valid-looking move (within bound and not empty), but game 
    # already over -> Should fail
    with pytest.raises(GameOverError): 
        game.move(1, 4)


def test_invalid_bounds_move():
    """Test Game raises InvalidMoveError on out-of-bound moves."""
    game = CaroGame(size=5, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
          
    with pytest.raises(InvalidMoveError): 
        game.move(-1, 0)  # Out-of-bound row below

    with pytest.raises(InvalidMoveError): 
        game.move(1, 6)  # Out-of-bound col right

    with pytest.raises(InvalidMoveError): 
        game.move(1, -1)  # Out-of-bound col below

            
def test_invalid_occupied_cell_moves():
    """Test Game raises InvalidMoveError on occupied cell attempts."""     
    game = CaroGame(size=5, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
      
    game.move(1, 0)  # Player  X
                  
    with pytest.raises(InvalidMoveError): 
       # Try to overwrite an empty cell with occupied cell
        game.move(1, 0)  # Already taken  

    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_win_sequence():
    """Test the exact canonical moves result in a win at step nine."""
    game = CaroGame(size=15, first_player=Player.X)
    assert len(game.history()) == 0
          
    move_sequence = [
       (0, 0),  # Move 1 - player X
        (1, 0),  # Move 2 - player O  
        (0, 1),  # Move 3 - player X
        (1, 1),  # Move 4 - player O 
        (0, 2),  # Move 5 - player X
        (1, 2),  # Move 6 - player O 
        (0, 3),  # Move 7 - player X
        (1, 3),  # Move 8 - player O 
    ]
   
     # Play through 8 steps
    for idx, move_pair in enumerate(move_sequence): 
       row, col = move_pair
        old_status = game.status()  
       
       # Validate no win in middle
        old_hist_len = len(game.history())
        
        game.move(row, col)
        
        hist_after =  len(game.history())
        
        # History should increase consistently  
        assert hist_after == old_hist_len+1
        
      # Validate no win during middle  
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
   
    game.move(0, 4)  # Ninth and winning move for player X
    
    assert len(game.history()) == 9    
    assert game.status() == Status.X_WON

    
def test_reset_behavior():
    """Test the behavior of Game.reset() method."""
    game = CaroGame(size=5, first_player=Player.X)
       
     # Play a couple steps
    game.move(1, 0)  # Player  X
    game.move(1, 3)  # Player O
       
     # Check initial prestate 
    assert len(game.history()) == 2
    assert game.status() != Status.IN_PROGRESS
    assert game.current_player() != game._first_player
    assert len(game.history()) == 2
       
     # Perform reset
    game.reset()    
    
     # Post reset assertions - clean state restoration
    assert len(game.history()) == 0 
    assert game.status() is Status.IN_PROGRESS
    assert game.current_player() is Player.X
    assert game._winner is None
    
    assert all(all(c is None for c in row) for row in game.board())

    assert all(all(c is None for c in row) for row in game._board._grid)
    assert len(game.history()) == 0
    
    assert len(game._board._grid) >=1
    assert len(game._board._grid) >=1