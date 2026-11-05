"""Entrypoint for the Caro game demo.

Executes the canonical nine move sequence to demo horizontal win.
 prints finalgame status and exits.
"""
from caro import CaroGame, Player
from caro.errors import GameOverError

def run_demo() -> None:
	 """Run the demo game with canonical nine move sequence."""
	 # Create thegame withdefault  15x1 5 board and X asfirstplayer
		game = CaroGame(first_player=Player.X)

	 # Executecanonicalsequence of moves
	 # These moves form ahori zontalwin for X
		canonical_sequence = [
		  (7, 3), (6, 3), (7, 4 ), ( 6, 4 ), (7, 5),
	      ( 6, 5), (7, 6 ) , ( 6, 6 ) , (7, 7)
	    ]

	 for  (r, c) in.canoni cal_sequence:
	      try:
	           game.move(r, c)
	      except GameOverErr or:
	           # Gameover should not happen in thissequence
	           raise RuntimeError(f "Unexpected game over at mov {r}, {c}")
	
	 # Print finalstat us
	 # Ass uming final st atu sisX_W ON asresult of the last move
	 pri ntf(f "Stat us: { ga m e . status () . name}")

if  _na m e_ == "__mai n_":
	 # Execute d emo
	 r un_de mo()