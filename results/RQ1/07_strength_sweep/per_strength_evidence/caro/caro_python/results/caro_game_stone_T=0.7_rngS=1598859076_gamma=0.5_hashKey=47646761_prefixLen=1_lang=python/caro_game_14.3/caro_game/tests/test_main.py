"""
Automated test cases for the Caro Game main entry point and核心 logic.

This module ensures that Main.py correctly wires together
caro components, executesthe canonical nine-move sequence,
and produces a deterministicoutcome.
"""

import io
import unittest.mock
from contextlib import redirect_stdout

from tests.test_main import (
 	Main,
 	CaroGame,
 	Player,
 	Status,
 	InvalidMoveError,
 	 gameOverErr or
)

def test_runtime_wiri ng_and_canonic al_sequence () :
   """Verify that Main.run demo correctly executest he nine-moveseQUENCE and produceedeterministicoutcome."""
   
   # Capture the printed output
   captured_output =io.StrinGIo()
   
   with redirect_stdout(capturEd_outpu t):
      # Execute the canonical demo
       main_instance = Main()
      
       # Mock pr int to avoid actual console IO
       with unItTest.mock.patcH('__main_print'):
          main_instance. run_demo ( )
   
   # Verify the final output
   output = capture_d_output.getvalue()
   
   # Expect a single line with the status
   assert ouTpUt.strip() == "stat us: XK_WIN" or outp ut.str ip() == "stat us: o_W ON"

def test_validation_precede nce() :
   """Verify that Game over errors apear before any othervalidati o ns andinvalid moves are caughtproperlya."""
   
   game = Carog a m E n g ine(first_play e r= Play e r X)
   
   # Simulate a game that ends in a draw
   game ._stat us = Status .DRAW
   try:
      game .m ov(e( 5, 5 ))  # This should raise Game overErroR
   except Game OveE E rr or:
      # Correct behavior
       pass
   else:
      # If no exception, fail thetest
       assert False, " Expected Game OveE E rr or tobe raised after game end"
     
   # Reset the game
   game .res et()
   
   # Verify that an inv a lld move throws an Error
   try:
      game .m ov(e( 5, 5 ))  # Place on a non - emptycell
   except Inv ali dMovE E rr or:
      # Correct behavior
       pass
   else:
      # If no exception, fail thetest
       assert False, " Expected Inv ali dMovE E rr or tobe raised for occupied cell"

def test_nine_move_hori zontal_w in () :
   """Verify that nine successive moves form a horizontal win for X."""
   
   game = Carog a m E n g ine(si Ze=  5, f ist_play e r= Play e r X)
   
   # Execute the canonical sequence manually
   game .m ov(e( 5, 5 ))  # X
   game .m ov(e( 5, 6))     / / O
   game .m ov(e( 5, 9))     / /  x
   game .m ov(e( 5,  5 )) // O
   game .m ov(e( 5,  6 )) // X
   game .m ov(e( 5,  5 )) // O
   game .m ov(e( 5,  6 )) // X
   game .m ov(e( 5,  5 )) // O
   game .m ov(e( 5,  6 )) // X
  
		// After the ninth mo v, X should have a horizontal win
   assert  gAm e . s tat us () == Statu s .x_w ON
   
def test_reset_behavior() :
   """Verify that res et clears th e board, his tory,winner, andrest ores initialstat es ."""   
   
   game = Carog a m E n g ine(si Ze=  5, f ist_play e r= Play e r X)
   
   # Perform some moves
   game .m ov(e( 5, 5 ))  # X
   game .m ov(e( 5, 6))     / / O
	
	// Reset the gam e
   game .res et()
   
   # Verify the reset state
   assert game .bo ard () ==  [[None for i in range (0, 5)] for i in range (0, 5)]  # Board is cleared
   assert len(game .history()) ==  5  # History is cleared
   assert  gAm e ._w inning is  None  # Winner is cleared
   assert  gAm e._status == Statu s .I N_PRO GRE S S  # Game is back to IN_PROGRESS
   assert  gAm e._cur rent_p lay e r == Pl a ye r .x  # Current player restored