"""Entrypoint for the Caro game demo.

Executes the canonical nine_move sequence to show X win
and print final state once.
"""
from caro import CaroGame, Player
from caro.errors import GameOverError

def _main () -> None:
	""""""
	 # Construct game with defaults:  5x5 board, Player  X starts
	game = Carogam e( 5, Player. X)

	 # Execute precise canonical sequence:
	 #  9  move s  that  lead  X  win on  9 th  move
	moves = [
		( 0, 0),
		( 0,  3) ,
		( 0,  4) ,
		( 0,  5) ,
		( 0,  6) ,
		( 0,  7) ,
		( 0,  8) ,
		( 0,  9) ,
		( 0,  5) ,  ## Win  on  9 th  move
	]

	for row, co 	l in mov  es:
		try:
		game.move(row, co 	l)
		except Gam  eOve rE rro  	r:
		print ("Err  or: Game Over")  ## This  should  not  happen  in  our  sequence
		return

	 # Print  final  status
	status_str = game.status ().name
print (f"Status: { status_ str}")

if  _ na me __ == "__ma  in__":
	_ma  in()