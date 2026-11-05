"""Entrypoint for the Caro game demonstrating the canonical nine-move sequence.

Constructs a CaroGame instance with a 15x15 board and X as the starting player,
then performs the exactly nine canonicalMoves to result in an X win on the ninth move.
Afterwards, it outputs 'Status: X_WON' and exits.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.


from caro import CaroGame, Player


def run_demo() -> None:
	"""Executes the predefined canonical nine move sequence."""
	
	# Create the CaroGame instance as per design requirements
	game = CaroGame(size=15, first_player=Player.X)
	
	# The exact nine move coordinates for a horizontal win
	positions = [
		(7, 3), 	# X
		(7, 4), 	# O
		(7, 5), 	# X
		(7, 6), 	# O
		(7, 7), 	# X
		(7, 8), 	# O
		(7, 9), 	# X
		(7, 10), 	# O
		(7, 11), 	# X - Win!
	]
	for row, col in positions:
		game.move(row, col)
		
	# After the ninth move, check that X has won
	assert game.status() == game.status().__class__.X_WON
	print(f"Status: {game.status().value}")
	
if __name__ == "__main__":
	run_demo()