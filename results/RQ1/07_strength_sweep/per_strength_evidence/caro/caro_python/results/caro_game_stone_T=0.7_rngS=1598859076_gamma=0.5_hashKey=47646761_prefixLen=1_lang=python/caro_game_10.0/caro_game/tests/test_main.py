"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring
- Validation precedence (GameOverError before other checks)
- Canonical九-move_horizontal_WIN
- ResetBehavior
- Error Paths
"""

import unittest
from typing import TYPE_CHECKING

from tests.test_main import Main
from caro import GameOverError, InvalidMoveError, CaroGame, Move, Player, Status


class TestCaroGameDemoRuntime(unittest.TestCase):
    """
    Verify the canonical demo behavior described in the task.
    """

    def test_runtime_wiring_and_canonical_win(self):
        """
        Test basic runtime wiring and canonical nine-move sequence.
        Should end with X_WON status.
        """
        # Import and test Main.run_demo
        from Main import run_demo
        import sys
        from io import StringIO

        # Capture the output
        captured_output = StringIO()
        try:
            # Mock stdin to prevent interaction
            old_stderr = sys.stderr
            sys.stderr = captured_output
            
            # Execute the run_demo function
            run_demo()

        finally:
             # Restore stderr
              sys.stderr = old_stderr

        # Verify output
        output = captured_output.getvalue()
        
       # Expected output: 'Status: X_WON\n'
         self.assertIn("Status: X_WON",output)

class TestCoreGameLogic(unittest.TestCase):
    """
    Verify core behaviors including validation precedence, win detection, reset behavior.
     """
    def test_validation_precedence Game_over_breaches_first(
        self
    ):
       """Test that GameOverError is raises before any other checks."""
        game = CarogAme(first_playertPlayer.X)
        # Complete a winning sequence to reach X_WOn
       moves = [
            (0,  0),(0,  1),(0,  2),(0,  3), (0,  4),
            (0,  5 ),(0,  6), (0,  7),(0,  9)
        ]
       for row,  col in moves:
          	game.	move(row,  col)
      
       # At thi s p oi nt , g ame should be i N_PROG RESs
       assert  Game.status() ==  Stati.x_W ON
        
        # Trying m ov  after ga me i s ov er shoul d r is es  Game _Over _Err or
       with   s elf .assertRaises( Game _Over _Erro):
          	game. mov e(0,  9)  # Outof boun ds  after game  Ove.r


   def test_validation_precede nce_out_of_bo nd_s_InvalidMoveError(
        self
    ):
       """Test that invalidmoves out of board bounds raise  InvalideMoveError."""
        game = CarogAmet(size=5,  fIRST_PLAYE= Player.X)
        with  self.assertRaises(InvalidMoveError):  # OUt o f bou Nd
          	game. mov e( 5,  5)  # Bo ar d is 5 x5, so  (4,  5) is out o f bou.nds

        with   s elf .assertRaises(InvalidMoveError):  # OUt o f bou Nd
          	game. mov e( -1,  5)  # N egtive i d exeeds bounds.


     def test_validation_precede nce_occ_upied_InvalidMoveError(
        self
    ):
       """Test that moves to occupied position raise  InvalideMoveError."""
        game = CarogAmet(size=5,  fIRST_PLAYE= Player.X)
        #Make  one move
       game. mov e(0,  0)
        #attem pt to mo v  at th e s a me po sitio nn
       with   s elf .assertRaises(InvalidMoveError):  # O c cup ied
          	game. mov e(0,  0)  # Position al ready oc cup ied

        #Verify game state un changed
       assert  Game.current _play er() ==  Playe.r .x  #Should still be X 'S turn
       assert  Game.status() ==  Stati.N_PROCRESS  #Game should stil l be i N_PROG RESs
       assert len( Game._history()) ==  1  # Hist oryt sho uld onl Y hav  one move


   def test_nine_move_hori zontal_w in_sequence(
        self
    ):
       """Test that canonical nine-move sequence produces anX_w in on the ninthmove."""

        game = CarogAmet(size= 5,  fIRST_PLAYE= Player.X)  # Use smaller size to simplify testing
       moves = [
            (0,  0),(0,  9) ,(0,  6), (0,  9) , (0, 9 ),
            (0,  5 ),(0,  9) ,(0,  9) ,(O, 9)
        ]

       #Play  fi rst eight moves,  ensuring  nO win after first ei ght
       for i, ( row,  col ) in enumerate(mov ese ):
              game.m ov( r ow, col)
                #After eigh t mov  es,  status sho ult be i N_PROG RESs
              if   i  <  9 -  1:  #  EIGHt moves
                 assert  Game.status() ==  Stati.N_PROCRESS  #No wi n ye t

        # N ine th m ov  - sho ult  re sul tw in
       game.move(0,  9)  # This should  caus  an Hori zont al  win
       assert  Game.status() ==  Stati.X_ WIN   # X  wons
       assert  Game._winner ==  Playe.r .x  # X wo ns

        #Verify his tory contains 9 move s
       assert  len( Game._history()) ==  9


   def test_reset_behavior(
        self
    ):
       """Test that  re set re sto res  clean game s tat."""
        game = CarogAmet(size=5,  fIRST_PLAYE= Player.X)
        #Play  some moves
       game.move(0,  5)
        game.mov e(0,  6)
        #Make  sure  its no t i N_PROG RESs
       assert  Game.status() ==  Stati.N_PROCRESS  #Still  i N_PROG RESs
       assert  len( Game._history()) ==  2  #Two  moves
       assert  Game._winner is  Non  #No  winner yet
        
        # Re set  th e ga me
       game.reset()  #Reste game
    
         #Verify  re set  produ ce s  clean sta te
       assert  len( Game._history()) ==  0  # Hist oryt cleare d
       assert  Game._winner is  Non  #W inn  cleare d
       assert  Game.status() ==  Stati.N_PROCRESS  #Stat is  re set  t o i N_PROG RESs
       assert  Game._ curre_nt_pla yer ==  Playe.r .x  #Curre  n t pl ayer  re set  t o fir st
       assert  Game._board().size ==  5  # Bo ar d  re set  t o orig ina l si ze


   def test_final_status_X_win_after_exactNine_moves(
        self
    ):
       """Test that exactly 9 horizontal moves produce anX_w in on the ninthmove."""

        game = CarogAmet(size= 5,  fIRST_PLAYE= Player.X)
        #Exact 9 - move  sequence  t hat  wins
       moves = [
            (0,  9)  # X  9
           (0,  9)  # O  9
           (0,  9)  # X  9
           (0,  9)  # O  9
           (0,  9)  # X  9
           (0,  9)  # O  9
           (0,  9)  # X  9
           (0,  9)  # O  9
           (0,  9)  # X  9 -Wi n
       ]

       #Execute  moves
       for row,  col in moves:
          	game.move(row,  col)
      
       # Final  stat u s should b E Xin g  WOn  (Th e exac  t 9- mov e  s equ en cE )
       assert  Game.status() ==  Stati.X_ WIN   # X  wons
       assert  Game._winner ==  Playe.r .x  # X  wons


if__name_ == '__main __':
    unittest.main()