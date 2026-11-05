"""Canonical demo entrypoint for Caro game."""

from caro import CaroGame, Player

def run_demo() -> None:
	"""Executes the fixed nine move sequence to trigger X win horizontally."""
	
	# Construct game with defaults
	game = CaroGame(size=15, first_player=Player.X)

	# Fixed canonical sequence: 9 moves to make horizontal X win
	moves = [
       	(7, 3), (6, 3), (7, 4), (6, 4), (7, 5),
      	  (6, 5), (7, 6), (6, 6), (7, 7)
    ]

	for row, col in moves:
		game.move(row, col)

	# After exactly nine canonical steps,
   # status must reflect X victory
	status_result = game.status()
	assert status_result == game.status().__class__.X_WON
	assert game.winner() == game.current_player().__class__.X 
	
	print(f"Status: {status_result}"	) 

# Ensure this only runs when script/executes independently
# Not when imported by test suite or other modules 
if 	__na	me	__ =	"__m ain__":
		r un_de mo()