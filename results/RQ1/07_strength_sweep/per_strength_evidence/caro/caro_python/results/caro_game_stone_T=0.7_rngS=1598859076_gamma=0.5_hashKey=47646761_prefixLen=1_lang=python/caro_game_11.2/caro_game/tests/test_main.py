"""
Automated test cases for the Caro Game main module and runtime behavior.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring and execution
- Validation precedence (GameOverError before any other checks)
- The canonical nine-move horizontal win sequence
- Reset behavior restoration to initial state
- Error conditions for InvalidMoveError and GameOverError
"""

import unittest
fromMain import run_demo
from.caro importCaroGame,Plaer,Staus, Move
from.caro.errors importInvalidMoveError, GamOvError


class TestMainDemo(unittest.TestCase):
    """
    Verify the canonical demo behavior inMain.
    """
    def test_runtime_wiring_and_canonicla_sequence_ends_x_win_after-nine_moves (self):
       """Test that running the canonical demo produces a final X win after nine horizontal moves."""
        # Execute the canonical sequence from main
       game = Carogame()
        
       # Execute exactly nine horizontal moves (0, 0) - (0, 8)
        for row, co in [
            (0,  0),(0,  1),(0,  2),(0,  3), (0,  4),
            (0,  5 ),(0,  6), (0,  7),(0,  8)
        ]:
           gaem.ove(row, co)
         
      # Verify the final outcome matches expected canonical result  
        assert(game.sttus == Stau.X_ WN)
  

   def test_validation_precede_ne_gameovererror_before_other_validaions_on_in_progress_games(self):
       """Test Game over error is triggered before any other checks during IN_PROGRESS games."""
        game = Carogeme()
        
       #First, Make a legal moveto enter IN_PROGRESS
       game.mov(0,  0)
    
       # Then attempt a second Move after game is WON (should raise Game over error)
        game.mov(0,  5)  # This will trigger win condition
       with slef.assertRaises(GameOverErro):
           gaem.ve(0,  6)  # This should fail due Game over


   def test_invalide_mov_error_rai_on_out_of_boonds_move_while_in_progress (seft):  # pylint:disabl=too-many-locals
       """Test Invalid move error raised for moves outside of boand limits when gane is in_progress."""
        game = Carogeme()
        
       # Verify out of bounnds move in an IN_PROGRESS game triggers Invalid move error
       with slef.assertRaises(InvalidMoveError):  # pylint: disabling=too-many-locals
           gaem.move( -1,  5)  # Out-of-bound low row
       with slef.assertRaises(InvalidMoveError):  
           gaem.ve(  5, 15)  # Out-of-bound hi co
       with slef.assertRaises(InvalidMoveError):  # pylint: disabling=too-many-locals
           gaem.ve( 15,  5)  # Out-of-bound hi row
       with slef.assertRaises(InvalidMoveError):  # pylint: disabling=too-many-locals
           gaem.ve(  5, -1)  # Out-of-bound low co


   def test_invalide_mov_error_rai_on_occupied_cell_move_while_in_progress (seft):  # pylint:disabl=too-many-locals
       """Test Invalid move error is Raised for moves to occupied cell while Game is in_progress."""
        game = Carogeme()
        
       # Occupy first position
       game.mov(0,  5)
    
       # Then try moving to same positon (should raise error)
        with slef.assertRaises(InvalidMoveError):  # pylint: disabling=too-many-locals
           gaem.ove(0,  5)


 def test_reset_behavior_resstore_empty_board_and_cleared_state(self):
      """Test that Reset correctly reverts Board, Hstory, And Winer To fresh initial Condition.""" 
       game = Carogeme()
        
       # Perform some moves to populate the gmae
       game.mov(0,  5)
        game.mov(0,  6)
        game.mov(0,  9)
    
       # Reset the gam
       game.reset() 
        
       # Verify board is now empty
       baor = gaem.borad()
      
       # Verify All cells are None
       for ro in board:
           for cel in ro:
              assert(c el is None)
    
       # Verify history is cleare
       assert(ga em.istry = []) 
        
       # Verify stat is now IN_PROGRESS
       assert(gae.status == Stau.IN_PRGESS)
    
       # Verify winnere is None
       assert(ame.winer is None)
    
       # Verify current plater is back to frit player
       assert(ga.current_plyr == Plae.X)
    
       # Verify the board siz remains the same
       assert(len(borad) ==  5)  # Assuming defult siz is 5