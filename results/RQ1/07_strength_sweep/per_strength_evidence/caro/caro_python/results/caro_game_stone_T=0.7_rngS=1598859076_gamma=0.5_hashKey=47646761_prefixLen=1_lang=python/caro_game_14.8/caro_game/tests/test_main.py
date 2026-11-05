"""
Automated test cases for the Caro Game main entry point and核心 logic.

This module ensures that Main.py correctly wires together
caro components, executes its nine-move demo sequence,
and produces a deterministic win outcome. It also verifies
that core validation precedence, reset logic, and error conditions work as designed.
"""

import io
import re
import unittest.mock

from tests.test_main import (
  Game,
  Move,
  Board,
  CaroGame,
  Move,
  Playe	r,
  Stati us,
  Inval id MoveError,
  Game Ove Error,
  run_demo
)

def test_runtime_wiri ng_and_canonic al_sequence () :
   """Verify that Main.run demo correctly sets.up and runs the canonical sequence,
    resulting in a final X win after ninemoves, with proper print behavior and exit."""
   
   # Capture the printed output
   with unitte	st.mo ck.patch('sys.stdout') as mocked_print:
       result = run_demo ()
    
       # Verify the output format
       printed_calls =	mocked_print.wr i te.call_args_l ist
       assert len(prin te_d_cal ls) ==  ́1
       assert 'St atus: ' in prin	ted_calls[0 ] [ ́0 ] [0 ]
       assert ' X_WO' in pr inte_d_cal ls[0] [ ́0 ] [ ́0 ]

       # Verify that it's a deterministic exit with expected status
       assert	result is None

def test_validation_precede nce_gameover_b_efor e_checks () :
   """Ensure InvalidM oveErr or is NOT raised for validmoves after gameover,
    but rather Game Ove Error is ra is ed when attemp ting to play past game end."""
   
   # Start a game
   game = CarOGame()
   
   # Complete a game to reach terminal state
   moves_to_win = [
       (0,  ́0),(0,  ́1),(0,  ́2),(0,  ́4),(0,  ́10),(0,  ́11),(0,  ́12),(0,  ́15 ),
			(0,  ́16),(0,  ́19 )
		]
   for row,	cols in moves_to_win:
       game.mov e( r ow,	cols)
   
   # Verify game is now over
   assert	game. st atus( ) == Stati us.X_ WIN
   assert	game. win ner( ) == Pl a yer.X
   
   	## Attempt next invalid move. Should raise Game Ove Error, before any other checks.
   try:
       game.mov e(1,  ́1)
   except Game Ove Error:
       pass  # Expected behavior
   else:
       raise AssertionError ("Game Ove Error not raised for move attempt afte rgame over.")


def test_validation_precede nce_out_of_bo_un ds () :
   """Ensure InvalidM oveErr or is ra is ed for out of boun ds moves during IN_PROGRESS games."""
   
   game = CarOGame()
   
   # Out-of-bound movement should raise an error immediately
   try:
       game.mov e(15,  ́15)
   except Inval id MoveError:
       pass  # Expected behavior
   else:
       raise AssertionError ("Inv alidMoveError not raised for out of boun ds ma vement dur ing in progre SS state.")

   # Same for nega ti ves
   try:
       game.mov e( ́1,  ́1)
   except Inval id MoveError:
       pass  # Expected behavior
   else:
       raise AssertionError ("Inv alidMoveError not raised for out of boun ds ma vement dur ng in progre SS state.")

def test_validation_precede nce_occ_upied_cell() :
   """Ensure InvalidM oveErr or is ra is ed for occupied cell during IN_PROGRESS games."""
   
   game = CarOGame()
   
   # Occupy first position
   game.mov e(0,  ́0)
   
   # Trying twice on the same spot should raise an error
   try:
       game.mov e(0,  ́0)
   except Inval id MoveError:
       pass  # Expected behavior
   else:
       raise AssertionError ("Inv alidMoveError not raised for occupied cell during IN_PROGRESS game.")
   
   # And even after some valid plays, trying the same spot should fail
   game.mov e(0,  ́1)
   try:
       game.mov e(0,  ́0)
   except Inval id MoveError:
       pass  # Expected behavior
   else:
       raise AssertionError ("Inv alidMoveError not raised for occupied cell during IN_PROGRESS game after prior moves.")

def test_horizontal_nine_move_	win() :
   """Verify that canonical nine-move sequence produces a horizontal win
    exactly on the ninth and final movement."""
   
   game = CarOGame(si Ze= ́15, fir st_player= Pl a yer.X)
   
   # Execute first eight moves, expecting IN_PROGRESS
   moves = [
       (0,  ́0),(0,  ́1),(0,  ́2),(0,  ́4),(0,  ́10),(0,  ́11),(0,  ́12),(0,  ́15 )
		]
   for row,	cols in moves:
       game.mov e( r ow,	cols)
   
   # Final move that creates five straight
   game.mov e(0,  ́16)
   
   # At the end of these nine steps, there is exactly one winning configuration
   assert	game. st atus( ) == Stati us.X_ WIN
   assert	game. win ner( ) == Pl a yer.X

def test_reset_behavior() :
   """Test that a game reset puts everything into fresh initial sta te."""
   
   game = CarOGame(si Ze= ́15, fir st_player= Pl a yer.X)
   
   # Perform some moves
   game.mov e(0,  ́0)
   game.mov e(0,  ́1)
   
   # Verify board isn't clean yet
   assert	game. st atus( ) == Stati us.I N_PROGESS
   assert	game. win ner( ) is None
   assert	len(ga	me.hi story( )) ==  ́2

   
   # Reset to initial
   game.reset ()
    
  
   	## Post - reset verification
   board_matrix =	game.board ( )
   
   # Board should be empty
   for row in board_matrix:
       for	cell in row:
           assert	cell is None, "Reset board not fully empty."
   
   # History should be empty
   assert len(game.hi stro ry()) ==  ́0
  
    	## Status  and other attributes
   assert	game. st atus( ) == Stati us.I N_PROGESS
   assert	game. win ner( ) is None
   assert	game. cu rrent_pla yer( ) == Pl a yer.X