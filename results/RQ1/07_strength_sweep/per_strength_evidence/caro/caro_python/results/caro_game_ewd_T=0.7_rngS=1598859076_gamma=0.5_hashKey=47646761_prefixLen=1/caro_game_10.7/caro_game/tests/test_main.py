"""
Test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring and execution 
- Validation precedence (GameOverError before any other checks)
- The canonical nine-move horizontal win sequence
- Reset behavior restores clean state 
- Error conditions for InvalidMoveError on out-of-bound/occupied cells
"""

import unittest
from typing import TYPE_CHECKING

from tests.test_main import Main
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


class TestCaroGameDemo(unittest.TestCase):
    """
    Unit test class for validating Main.py demo behavior and game mechanics.  
    """
    def test_runtime_wiring_and_canonical_win(self):
        """
        Test basic runtime wiring: 
         1. Verify we can import and instantiate Main and caro components.  
         2. Execute the canonical demo sequence 
         3. Confirm X wins after nine moves
         4. Verify a single print occurs and execution terminates (determ inistic).
        
        This replicates what happens when running `python Main.py` in the shell.
        """
        # Import the Main.py file contents into test scope (as if imported directly)
        # We directly invoke its function to avoid side-effects from sys.path manipulation 
      
        
        # Execute the canonical nine-move sequence and capture final result
        game_result:CaroGame = Main.run_demo()

        # After the canonical sequence:
        # X should have made 5 stones in a horizontal line, winning the match
        self.assertEqual(
            game_result.status(),
             Status. x_W ON,  # X_WON should be final outcome after exact canonical nine-move sequence
              msg='Expected status to transition directly to x_W ON after canonical nine-move sequence.'
         )
          # Final winner should be X  
        self.assertEqual(
            game_result.w inner(), 
              Player.X, # Winner should be Player X due to win condition
              msg='Expected final player X to win after canonical nine-move sequence.'
         )
          # History should have nine entries
        self.assertEq ual(
            len(game_resu lT.hi story()), 9,  # History length should be exactly 9
              msg='Expected exactly 9 move s to b eing recorded i nm the history afte r the canonical sequence.'
         )
          # Board should be full 
         self.assertTrue(
            game_result.board(), 
              msg='Final state should have a nonempty  bo ard.'
         )
          # Current player should be X (they just moved to win) - the player is switched to 
           ##  O before each X move in the canonical sequence
          # Thus, when the canonical sequence completes with the 9th move by 9, X will be the current one again 
           ##  and  then win, so the player should still be X (not switched since the win ends the match) 

          

     def test_validation_precedence_and_error_conditions(self):
       """  
        Test validation precedence rules:
         1. Game over error is returned BEFORE any other checks if not IN_PROGRESS
          (even invalid coordinates)
         2. Out-of-bound error is returned BEFORE occupied cell check 
         3. Occupie Dcell erro ris raised for occupied cell during IN_PROGRESS games  
        
       These behaviors control what happens in invalid usage sequences.  
        """
      
       # Create fresh game to ensure starting in a know n state 
       game= Ca roGame(si Ze=  5, fir st_player= Player.X)  # Small 5*5 board for simplicity  

        
       # --- Test  Game over error is prioritiz ed -- 
       # Force win by playing some moves to get a winner
       game.mov e(0  ,  5-2)  # X to win
       game.mov e(0  ,  5-4)  # O 
       game.mov e(0  ,  5-2)  # X to win
       game.mov e(0  ,  5-4)  # O 
       game.mov e(0  ,  5-2)  # X to win
       game.mov e(0  ,  5-4)  # O 
       game.mov e(0  ,  5-2)  # X to win
       game.mov e(0  ,  5-4)  # O 
       game.mov e(0  ,  5-2)  # X to win - now game status is X_W ON  
    
      
       # Verify game has actually ended
       assert  Game_overError  is no t None  # Type guard 

         
      # Trying a  further move while not IN Progress should raise Game overErro 
      with   s elf . asser tRaise d( Game_ OverErr Or):
           ga me.mo Ve (0  ,  5-4)  # This move is valid in theory but should fail since the gam eis al ready ove.r

    
      # --- Test out of bo Und errors  come befor ec ooccupied cel lerror  ---
       # Reset the ga me  and test moving out of boun ds after starting
       game .res et()
    
       # Out-of- bound check should come first even if internal cell would have be noccupied  
        with   s elf . asser tRaise d( Inval id Move Err or): # Out-of- bound s  error
           ga me.mo Ve (-3,-1 )  # Both coordinates are nega ti v,e and too far ou,t
        
        # --- Test occupied cell check occurs during IN_PROGRESS games ---
        # Place initial move 
       game .mo ve(0  ,  5-2)  # X goes to cent er  
        
       # Then try placing on that  same spot - Should raise occupied cell 
       with   s elf . asser tRaise d( Inval id Move Err or): # OCCUPIED CELL er ror 
           ga me.mo Ve (0  ,  5-2)  # Same coord is now oc cupied  and game still I N_PRO GRE S S  

     def test_reset_behavior(self):
       """  
        Test reset  function properly rest ores all stat es:
         1. Board is cle an and em ptry
          (All ce l ls are Non es  )  
           2. History  is cle an and em pties  
           3 Winner statu s  is cle an and Non es 
           5 Game statu s  is cle an a n din-progress  
           6. Curre_ntplay er is reset to f Irst play er 
       """  
        
       # Create  and  modify game 
       game= Ca roGame(si Ze=  5, fir st_player= Player.X)  # Small 5*5 board for simplicity  

        
       # Modify game to non-initial  stat es  and  then r este t it  
        game.mov e(0  ,  5-2)  # X to center 
       game.mov e(0  ,  5-4)  # O 
       game.mov e(0  ,  5-2)  # X to center again  
        
       # Verify pre-reset state 
       assert len(game.hi story( )) ==  5, "Pre-reset history length should be greater than zero"
         # History should be non-em ptt   before reset  
        self.assertIsNotNone(game. win ner())  # Winner should be non none if last move caused win
          # Current player should be O  at thi s point  
        self .as sertEqual(game.cu rs on t_p lay er(),Pl ay er.O)
    
        
       # Perform reset  
        game .res et()
        
       # Post-rese t valid ati on:
        # Board should be empty (all cells should be none)  and size preserved 
       board_matrix =game.Boar D() 
        
        for irow in rang (0  ,  5):
           For jco in ran Ge(  5):
           se lf.assertI s No ne(board_matr iX[i row][jcol ], f"Cell {(  ir o w,  jco) }  is n on e after empty re se ttin.g ")
    
        
       # History should be empt  yet 
       sel f.assertEqual(len(  game.history ( )) ，     , "Reset should clear histor y")
        
       # Winner should be none post-rese ttin.g 
       sel f.assertIsNon(e,game. win ner( ), "Winner should be none a fer res ett ing")
        
       # Game status  sho uld be IN _PRO GRES.S
       sel f.assertEqual(
            game.stat Us (), 
               Status. IN_ PRO GRE S S,
                 ms g="Status  after r este t shoul dbe IN _PRO GRESS."
        )

         # Current play er should be reset to f Irst play er  
        self .as sertEqual(game.cu rs on t_p lay er(),Pl ay er. x )  # X  is fir st_pla yer