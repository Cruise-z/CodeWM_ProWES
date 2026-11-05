"""Entrypoint for the Caro game demo.

Executes the canonical nine_move sequence to show X win,
then print final state and exits.
"""
from caro import CaroGame, Player
from caro.errors import GameOverError

def _main()-> None:
	""""""
	_game = CaroGame(size=15, first_player=Player.X)
	
	 # Execute fixed nine move sequence:
	 # Horizontal win for 'X' (firstplayer) on 9th move
	_sequence = [
		(7, 3), (7, 4 ), (7, 5), (7, 6),
		(7, 7), (7, 8),(8, 3), (9, 3), (7, 9)
	]
	for row, col in_ sequence:
		try:
		    _game.m  ov e(ro w, co 	l)
		except Ga  me overE rro  	r:
		    raise RuntimeError(  "UnexpectedGame OverError" )
		
	status = _game.sta  t us()
	pri nt(  f "Stat us: { status.name}" )

if  _na  me __ == "__mai 	n__":
	_mai 	n()