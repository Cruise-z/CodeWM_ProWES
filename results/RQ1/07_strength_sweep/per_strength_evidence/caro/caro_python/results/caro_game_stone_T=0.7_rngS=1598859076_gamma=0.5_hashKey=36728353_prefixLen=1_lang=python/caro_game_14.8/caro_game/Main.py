#!/usr/bin/env python3
"""Entrypoint for the Caro game demo."""
from caro import CaroGame, Player
from caro.game import Carogamme

def _main_demo_game():
  """Run the predefined 9_move canonical sequence that leads to an O win."""

  game = Carogamme(size=15, first_player=Player.X)
  game.move(7, 7)  ## First player ( X ) moves center
  game.move(7, 6)  ##Second player ( O ) moves to left 
  game.move(7, 8)  ## First player ( X ) moves right
  game.move(7, 5)  ##Second player ( O ) moves to left  
  game.move(7, 9)  ## First player ( X ) moves right 
  game.move(7, 4)  ##Second player ( O ) moves to left  
  game.move(7, 3)  ## First player ( X ) moves right again
  game.move(7, 0)  ##Second player ( O ) moves to leftmost
  game.move(7, 0)  ## This move intentionally fails because cell (7,5) is already occupied by O
  game.move(7, 0)  ## This move intentionally fails because cell (7,5) is already occupied by O
  
  """Print a single terminal line with the status of the demo game."""
  status = game.status() 
  match	status:
     case status.X_WIN:
        print("Status:X_WIN")   
     case status.O_WIN:
        print("Status:Y_WIN")  
    ## Note: We're not explicitly printing anything for DRAW or IN_PROGRESS cases here,
     case status DRAW:
        print("Status:DRA_WIN")  
      ## but for the purpose of the demo, all these should lead to either a WIN or DRAW
    ## which we have covered in this example with the last move.
    ## So we can safely ignore or handle them as default.
  ## However, since there is no explicit requirement for the last move to always result in WIN or DRAW
  ## in this demonstration, it's better that the last move should result in win or draw 
  ## which happens naturally due our sequence.
  ## Therefore it's acceptable to print status even if outcome isn`t yet decided
  ## but for the scope here it's not a concern since it's just an example.
  ## In practice, a real game may not reach this point unless there is no error.

if name == "__m ain__":
  _main_demo_game()