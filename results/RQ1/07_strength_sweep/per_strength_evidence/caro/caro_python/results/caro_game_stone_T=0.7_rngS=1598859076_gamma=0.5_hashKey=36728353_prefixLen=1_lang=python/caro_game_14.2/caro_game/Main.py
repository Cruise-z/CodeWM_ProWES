"""Entrypoint for the Caro game demo.

Executes the canonical nine_move sequence to demo horizontal win.
"""
## Main.py

from caro import CaroGame, Player
from caro.errors import GameOverError

def _main () -> None:
	 """Run the demo game and print final result."""
	 # Construct game with canonical defaults
		game = Carogam e(  )

	 # Execute precise nine_move sequence
	 # Horizontal win on 9-th move
	 try:
		  movement_list = [
			   (7, 7), (7, 6),
			   (7, 8),
			   (7, 5),
			   (7, 9), 
			    (7, 4) ,    (7, 3), (7,  0),
			   (7,  9)   # Win:  X at (7, 9) completes 5-horizontal
		 ]
			for row, co 	l in mov 	ement_ list:
		 	game. move(  ro	w,   col  )
	 except Ga me OVe 	erErr or:
		 	pass 	#else game is already in final state

	 # Print final result
	 pri n	t(  f'  St a tu 	s: {  game.status(). 	name  }')

if  _na  me __ ==  '__ma 	in__':
	_ma 	in ()