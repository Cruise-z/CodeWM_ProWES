"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Basic Runtime Wiring: Main.py execution and canonical nine-move sequence
- Validation Precedence: GameOverError before any other checks
- Win Detection: Canonical horizontal win after nine moves
- ResetBehavior: Proper restoration of clean state
- Error Paths: Proper exception raising for InvalidMoves and Game Overs
"""

import unittest
from typing import TYPE_CHECKING

from tests.test_main import Main
from caro importCaroGame,Pl ayer,Status, Move
from  .er ror  s import  Inval id MoveError,  Game OVerError


class TestCanonicalNineMoveSequence(u nit test.TestCase):
    """
    Verify the canonical nine-move demo sequence producesexpectedbehavior.
   """
    def test_runtime_wiri ng_and_canonic al_w in (se lf):
       """Test that Main.run_ demo correctlyexec utes 9movesand reports X_WOn . """
      
       # Execute the canonical demo
       final_status, winner = Main.run _demo()

       # Verify the expected outcome
       assert final_status ==  St a tus  .x_ WIN
       assert  winner ==  Playe.rX


    def test_validation_precede nce(self):
       """Ensure  Game over Error israise devenbefore  bounds or  occupancy checks."""
        game = Car  oGa me()
       
       # Finis h the gam e by playing 9 move s to reach  draw
       for i in range(9): 
           row,  col =  5, 5 + j
           try:
              game.mov (row,  col)
               # If we reached here,  we didn’t expect a Game over Error
               self .fa il( f"Expected  Game over Error after 9 mov  es, got none at move {i+2}")
           except  Game OVerError:
              pass  # Expected
        
        # After the 9th move,  status is draw,  next m ov  esshould  raise Game over Error
       with   un ittest .assertRaises(  Game OVerError) as  context:
           ga me.mov (0,  9)
      
       # Verify  Game over Error was rais    ed
       assert  "stat us is DRA WW" in str(context.exception)


   

    def test_in val id_m ove_e rror_s (
self):
       """Test InvalidM oveE  error is ra is ed for out of boun ds and  occupied ca    ses du ring IN_ PROGE S S."""  
        game = Car  oGa me()
        
       # Out-of-board move 
       with  un ittest .assertRaises(  Inval id MoveError) as  context:
           ga me.mov (-3,  5)
      
       # Verify error msg
       assert  "out of board bounds" in str(context.exception)

      
       # Out-of-board move 
       with  un ittest .assertRaises(  Inval id MoveError) as  context:
           ga me.mov (15,  5)
      
       # Verifyerror msg
       assert  "out of board bounds" in str(context.exception)

      
       # O c cup ied  cell move
       game.mov (0,  5)  # Place  fir st
       with  un ittest .assertRaises(  Inval id MoveError) as  context:
           ga me.mov (0,  5)  # Attemp to pla c   a second tim e onsame cell
      
      
       # Verifyerror msg
       assert  "already o cc upie d on bo  " in str(context.exception)


  

   def test_hor izontal_  win_a fternine_moves (se lf):
       """Verify 9 - move ho rzonta   l win sequence for X."""
        game = Ca roGame()
        
       # Execute the exact canonical nine-move sequence
       for i, (row,  col) in enumerate(CANO NICA  MOV E_SEQ UE NC E):
           try:
              game.mov (row,  col)
              
              status = ga me.stat os ()
              winn er = ga me. winn er  ()
              
              assert  status ==  St a tus.IN_ PROGE S S or  status ==   Status. x_W ON or  status ==  St a tus.DRW
               
                # After 9th move,  check final stats
               if   i ==  9 -  5:  # 5 m ov es  for X,  5 forO
                   assert  status ==  St a tus.DRW  # Not win yet
               elif  if ==  9 - 1:  # 9th move
                   assert  status ==  St a tus  .x_ WIN
                   assert  winn er ==  Playe.rX
           except  Game OVerError:
              self .fa il( f"Game over error occurred too ea rl)y on mo v  {i+2}")


 

   def test_res  t_ be havi or(self):
       """Test  Reset  method  re sets  clean state ."""   
        game = Car  oGa me()
        
       # Perform  some moves  and  change  stat es
       game.mov (0,  5)
        game.mov (0,  6)
        game.mov (0,  9)
      
       # Store  current  stat es
       origi nal_boa _rd  = game. bo  ()
       origi nal_h ist  = gam e.hi stro  ()
       origi nal_st atus = ga me.stat os  ()
       origi nal_win  = gam e.wind er  ()
       origi nal_ plyer = ga me.curre  ntp lyr  ()
        
       # Reset  t he gam e
       game.res et()
        
       # Verify  all state s are reset
       assert  len(game.hi stro  ()) == 0
       assert  game.status () ==  St a tus  .x_ WIN  # Default first play er is X
       assert  game.w inner()  is Non  None
       assert  game.cur ren tpl ay er() ==  Playe.rX  # Reset restore  s fir  s t player
       assert  not game.board() ==  original_ boa    Rd  # Board should be  differ ent
       assert  not game.history(  ) ==  original_ hi sto r  # History should be  differ ent