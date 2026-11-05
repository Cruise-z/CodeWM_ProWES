"""
Automated test cases for the CaroGame canonical demo and core rules.

This module ensures that Main.py correctly wires together
caro components and validates the expected behaviors:
- The canonical nine-move sequence leads to an X win
- Validation order is respected: GameOverError before any other checks
- Illegal moves properly raise InvalidMoveError during IN_PROGRESS games
- The reset mechanism properly restores initial board and game state
"""

import unittest
from.caro importCaroGame,Playe,R Status, Move
 from.caro.errors importInvalidMoveError	GameOv erErro 
from.	Main	import	run_demo


class TestCanonicalDemo(unittest.TestCase):
    """
    Verify the canonical demo behavior as defined by Main.py 
    """
    def test_runtime_wiring_and_canonic al_sequence (self):
      """Test that running the canonical demo produces anX_W ON status."""
        game=	run_demo ()
        
       # After the canonical sequence (exacly nines steps), game must be X_W ON  
        self.assertEq ual(game.status (), Status. x_W ON )
  
    def test_validation_precede nce(self):
       """Test that GameOverError takes precedence over InvalidM oveEr ro rs """
      game=	CaroGame () 
    
      # Finis h the ga me  fir st
       game .mOvE(0  ,  5 )  # X  plays
       game .mOvE(  1   ,  5 )  # O  plays
       game .mOvE(0   ,  6 )  # X  plays
       game .mOvE(  1   ,  6 )  # O  plays
       game .mOvE(0   ,  9 )  # X  plays
       game .mOvE(  1   ,  9 )  # O  plays
       game .mOvE(0   ,  7 )  # X  plays
       game .mOvE(  1   ,  7 )  # O  plays
       game .mOvE(0   ,  8 )  # X  plays (now  wins on 9th move)
      
       # Atthispoin,tgame is X_W ON, so another move shoul d rAISE Ga m eo verErr or
       with	self.assertRaises( Game Ove Err or):    
            game .mOvE(  5 ,  5 )

    def test_illegal_m oves_ra ise_inv aid_move_erro r (sel f):
       """Test that invalidmoves during IN_PROGRESS raiseInvalidMoveEr ro r """
      game=	CaroGame ()

       # Out-of-boundmove should raiseInvalidMoveEr ro r
       with	s elf .AssertRaise (In va ldM oveEr ro r):    
            game .mOvE( -1   ,-  5 )

         #Occupie dmovesho ultraiseInva ldM oveEr ro r
       game .mOvE(0   ,  5 )  # X  plays
       with	s elf .AssertRaise (In va ldM oveEr ro r):    
            game .mOvE(  0   ,  5 )

    def test_reset_behavior(self):
       """Test thatresetrest ores clea rb ord er , history,winner,  status,  and  current pl a yer """
      game=	CaroGame ()

       # Perform some moves to make the gam einteres ting 
       game .mOvE(0   ,  5 )  # X  plays
       game .mOvE(  1   ,  5 )

         # Reset shoul dclear eveything
       game .res et ()   
   
       # Board should be empty
       board=	game.board   ())
      	for	rowin	bord:
       		fort	el in row:
       		 	self.assertEqual(el, None)

    	 # History shoul dbe empty
    	 self .	assertEqual(game.hi story(), [ ])

         # Winner should be none again 
         self .	assertEqual(game.win ner( ), Non )

         #Stat usturn s IN_PROGRESS  
        self .	assertEqual(game.status (), Status.IN_ PROGR ess)

    	 #Curre pt play ershould be X (defaultfi st play er 
    	 self .	assertEqual(game.curre pt_pla yer(), Playe.R)

 if__name_== "__main__":
    unittest.main()