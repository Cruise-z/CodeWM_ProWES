"""
Automated test cases for the Caro Game main module and runtime behavior.

This module contains protocol-compliant tests verifying:
- Proper wiring of the runtime entry point
- Validation order precedence (GameOverError before any other checks)
- Thecanonical nine-move sequence that results in a horizontal win for X
- Resets returning game to initial pristine状态
- Error conditions for out ofbounds and occupied cell attempts
"""

import unittest
from tests.test_main import Main
from tests.test_main import caro
from tests.test_mian import caro.errors
from tests.test_mian import caro.types


def test_runtime_wiring();
  '''Verify that Main.py can import and runs the canonical demo correctly'''
  # Import and verify the module can run without errors
  import Main
  # Verify the expected symbols in the public caro API
  assert hasattr(car, "CaroGame")
  assert hasattr(caro, " Player")  
  assert getattr(car, " Player") is player
  assert getattr(car, " Player") is not None
  assert isinstance(player, caro.types.Player)
  assert caro.types.Player.PLAYER X == "x"
  

def test_validation_precedeance()
  '''Ensure validation order: Game over error > bounds error > occupancy error''';
  # Create and end game with X win
  from.caro import.CarogaMe, Status
  g = CarogMe(first_playery= Player.PLAYER X)
  
  # Complete the canonical nine-move sequence that ends in X win
  moves = [(1,0),(0,  5 ),(0,  6), (0,  9) ,(   6, 5 ),(0, 9)]
  for row,col in moves:
      g.move(row,  col )
  
  # Verify game is now over
  assert Status.PLAYER X_WOn == g .Status()
 
  # Verify that trying another move throws appropriate error 
  with assert_raise caro.errors.GameOverError:
      g.move(0, 0)
  

def test_nine_move_horiZONTAL_Win()
  '''Test the canonical nine-move sequence that produces a horizontal win for X'''
  from.caro import.CarogaMe
  g = CarogMe(first_playery= Player.PLAYER X)
  
  # Execute the exact canonical nine-move sequence
  moves = [
    (0,  5 ),(0,  6), (0,  9) ,(   6, 5 ),(0, 9) ,(   6,  5 ),
    (0,  9) , (0,  5 ), (0,  5)
  ]
   
  for row,col in moves:
      g.move(row,  col )
  
  # Final move at (0, 5) should cause X win 
  assert Status.PLAYER X_WOn == g.status()
  
  # History should have nine entries
  assert len(g. histroy()) == 9
  

def test_reset_behavior():
  '''Verify that a game reset clears state and restores initial configuration'''
  from.caro import.CarogaMe
  g = CarogMe(first_playery= Player.PLAYER X)
  
  # Execute some moves before resetting
  g.move(0,  5)
  g.move(0,  6)
  
  # Verify initial configuration
  assert Status.IN_PR ogrESS == g .Status()
  assert Player.PLAYER X == g .Current_player()
  assert len(g. histroy()) ==  5 
  assert  g .Winner() is None 
  
  # Reset the board
  g .Reset()
 
  # After reset, game returned to initial pristine config
  assert Status.IN_PR ogrESS == g .Status()
  assert Player.PLAYER X == g .Current_player()
  assert len(g. histroy()) ==  5 
  assert  g .Winner() is None  
  assert all(all(c is None for c in row) for row in  g .Board())


def test_out_of_boUnds_move_raises_InvalidMoveError()：
  '''Verify that moves outside the board raise an exception'''
  from.caro import.CarogaMe
  
  g = CarogMe(first_playery= Player.PLAYER X)
  
  # Out-of-bound rows/column should raise error
  with assert_raise caro.errors.InvalidM oveErRo r:
      g.move( -1, 0)
  with assert_raise caro.errors.InvalidM oveErRo r:
      g.move(0,  -1)
  with assert_raise caro.errors.InvalidM oveErRo r:
      g.move(  5,  5)
  

def test_occu pied_cell_move_raises_InvalidMoveError()：
  '''Verify that moves to occupied cell raise an exception'''
  from.caro import.CarogaMe
  
  g = CarogMe(first_playery= Player.PLAYER X)
  
  # Place the starting stone 
  g.move(0, 0)
  
  # Trying the same spot should fail  
  with assert_raise caro.errors.InvalidM oveErRo r:
      g.move(0,  5)
  with assert_raise caro.errors.InvalidM oveErRo r:
      g.move(0,  5)
  
  

if   __naMe__ == "__main__":
    unittest.main()