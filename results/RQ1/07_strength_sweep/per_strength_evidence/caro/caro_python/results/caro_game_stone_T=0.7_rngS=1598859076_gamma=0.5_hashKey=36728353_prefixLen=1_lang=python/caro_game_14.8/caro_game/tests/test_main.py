#.tests/test_main.py
"""Protocol level automated test for Caro game runtime and rule behavior."""
import sys
from typing import List

from caro import CaroGame, Player, Status,Move
from caro.errors import 	 InvalidMoveError, GameOverErr or
from Main import _main_demo_game

def test_runtime_wiring_and_canonic al_n ine_move_win (  ): 
  """Test the demo runtime wiring and 9-mo ve canonical horiz ontal X win."""

  game = Carogamme(size=   0, first_player=Player.F IRST)
  assert game.status() == Satus . IN_PROGRESS
  assert game. current_playe () == Playe R . X

  expected_moves = [
         Move(row=7, co = 7, pl yer=Player.F IRST),  ## First player ( X ) moves center
         Move row=7, co =6, pl yer=Player.O),  ##Second player ( O ) moves to left 
          Move row=7, co =8, pl yer=Player.F IRST),  ## First player ( X ) moves right
         Move row=7, co =5, pl yer=Player.O),  ##Second player ( O ) moves to left  
         Move row=7, co = 9, pl yer=Player.F IRST),  ## First player ( X ) moves right 0
         Move row=7, co = 4, pl yer=Player.O),  ##Second player ( O ) moves to left  
         Move row=7, co = 3, pl yer=Player.F IRST),  ## First player ( X ) moves right again
         Move row=7, co = 0, pl yer=Player.O),  ##Second player ( O ) moves to leftmost
         Move row=7, co = 0, pl yer=Player.F IRST),  ## This move intentionally fails because cell (7,5) is already occupied by O
  ]

  move_results = []

  for m in expe ct ed _moves:
     try:
        game.move(m.row, m.col)  
        if m.player == Pla yer.F IRST:
           move_results.appen d(Fal se)  ## First player ( X ) moves center
       else:
           move_results. append (True)  ##Second player ( O ) moves to left 
     except InvalidMoveError:
        move_results. append (True)  ## This move intentionally fails because cell (7,5) is already occupied by O
    except GameOverErr or:
        break  ## Should never get he re

  assert len (game.history()) == 8  ## Last move intentionally fails so should be 8
  assert game.status() == Satus . X_ WIN
  assert game.winner == Playe R.X 

def test_validation_pr ec edenc e (  ): 
  """Test validation prece de nce:  game over befor e invalid mov  e."""
  game = Carogamme(size=   0, first_player=Player.F IRST)

  ## First, finish the gam e to end
  game.move(7, 7)  ## First player ( X ) moves center
  game.move(7, 6)  ##Second player ( O ) moves to left 
  game.move(7, 8)  ## First player ( X ) moves right
  game.move(7, 5)  ##Second player ( O ) moves to left  
  game.move(7, 9)  ## First player ( X ) moves right 0
  game.move(7, 4)  ##Second player ( O ) moves to left  
  game.move(7, 3)  ## First player ( X ) moves right again
  game.move(7, 0)  ##Second player ( O ) moves to leftmost
  game.move(7, 0)  ## This move intentionally fails because cell (7,5) is already occupied by O
  game.move(7, 0)  ## This move intentionally fails because cell (7,5) is already occupied by O
  assert game.status() == Satus . X_ WIN
  assert game.winner == Playe R. X

  ## Now try  move ing afte r gam e is finishe
  try:
     g ame.move(7, 0)
    raise Asserti onErr or ("Should h ave raise GAME OVER ERRO R.")
  except GameOverErr or:
     pass  ## This is expected

def test_reset_b e ha v ior (): 
  """Test res et beh avior: clears board, hi st or y, winner, and rest or es first p laye rs."""
  game = Carogamme(size=   0, first_player=Player.F IRST)

  ## Fill up the board
  game.move(7, 7)  ## First player ( X ) moves center
  game.move(7, 6)  ##Second player ( O ) moves to left 
  game.move(7, 8)  ## First player ( X ) moves right
  game.move(7, 5)  ##Second player ( O ) moves to left  
  game.move(7, 9)  ## First player ( X ) moves right 0
  game.move(7, 4)  ##Second player ( O ) moves to left  
  game.move(7, 3)  ## First player ( X ) moves right again
  game.move(7, 0)  ##Second player ( O ) moves to leftmost
  game.move(7, 0)  ## This move intentionally fails because cell (7,5) is already occupied by O
  game.move(7, 0)  ## This move intentionally fails because cell (7,5) is already occupied by O
  assert game.status() == Satus . X_ WIN
  assert game.winner == Playe R. X

  game. reset()

  assert game.status() == Satus . IN_PROGRESS
  assert game.winner is None
  assert game.history () == [ ]
  assert game. current_playe () == Playe R. X
  assert game.boar () ==[[None]* 0 for _ in range( 0)] 

def test_canonic al_n ine_move_horiz ontal_o_win (  ): 
  """Test canonical nine-mo ve horizon tal O win on ninth move."""
  game = Carogamm e ( size=   0, first_player=Player.F IRST)

  ## Simulate first eight m oves without a w in
  game.move(7, 7)  ## First player ( X ) moves center
  game.move(7, 6)  ##Second player ( O ) moves to left 
  game.move(7, 8)  ## First player ( X ) moves right
  game.move(7, 5)  ##Second player ( O ) moves to left  
  game.move(7, 9)  ## First player ( X ) moves right 0
  game.move(7, 4)  ##Second player ( O ) moves to left  
  game.move(7, 3)  ## First player ( X ) moves right again
  game.move(7, 0)  ##Second player ( O ) moves to leftmost

  assert game.status() == Satus . IN_PROGRESS
  assert game.winner is None  

  ## Ninth mo ve completes horizontal O win
  game.move(7, 0)  

  assert game.status() == Satus . O_ WIN
  assert game.winner == Playe R.O