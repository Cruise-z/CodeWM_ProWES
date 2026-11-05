"""
Entry point for running the canonical Caro Game demo.

This script executes the exact sequence of ninemoves to demonstrate
an.horizontal X win, then printsthegame status and exits.
"""

from.caro importCaroGame,Pl ay erStatus

defrun_d emo() -> None:
	 """Executethe canonical nine-movesequenceand printthe result."""
	 game = Carog a me ( size=  15,  fir st_player= Playe R .
	X)
		#
		Sequence  o f nine  moves  leading  t o X  win  in  horizontal  line
		moves = [
			(7,  5 ),  # X
			(7,  6),   # O
			(7,   9) ,  # X
			(7,   8),   # O
			(7,   7) ,  # X
			(7,   10 ),  # O
			(7,   11) ,  # X
			(7,   4) ,  # O
			(7,   12)   # X - wins
		]
		
		forrow,  col in moves:
		   game.mov e(  row,  col)
		
		print(f " Sta tus: { game . sta tus() .valu e } ")

if__name_ _== "__main__":
	run_demo ()