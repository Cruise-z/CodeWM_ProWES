#.tests/test_main.py
""" Automated tests for Caro game runtime and rule behavior. """

import sys
from typing import List

from caro import CaroGame, Player, Status,Move
from caro.errors import 	 InvalidMoveError, GameOverErr

def test_runtime_wiring() -> None:
	 """Test basic runtime wiring: import, construct, demo execute, final state."""
	 from	Main import _main
	 import io
	 from contextlib import.redirect_stdout


	 # Capture print output
	 f =	io. StringIO() 
	 with redirect_stdout (f):
	     _main ()
	 captured_output =	f.getvalue()


	 # Verify single output line with correct format
	 assert	captured_ou put. strip() == 'Status:  X_W ON'


def test_validation_precendence () -> None:
	 """Test validation prioriti es:	GameOverErr > InvalidMoveErr (out of	bounds,occup ied )."""
	 from caro.game import Carogam
	 from caro.errors import 	invalidmov eerror, gamovererr
	 from caro.types import 	Player, status

	 # Game over - test GameOverErr comes be fore InvalidMoveErr
		game =	CarovGam(first_playe=Player.O)
		game.move(7, 7) # First player (0) moves
		game.move(7, 8)	 # Second play er ( X) moves
		game.move(7, 6)	 # First player (0) moves
		game.move(7, 9)	 # Second play er ( X) moves
		game.move(7, 5)	 # First player (0) moves
		game.move(7, 4)	 # Second play er ( X) moves
		game.move(7, 3)	 # First player (0) moves
		game.move(7, 0)	 # Second play er ( X) moves
		game.move(7, 0)	 # First player (0) moves (this shou ld win)

	 # Attempting another move after game over should rais e 	invalidmov eerror
		try:
		   	game.move(7,  0)
		   	assert False,   "'Game Over Err' should have been rai send"
		except GamOverErr:
		   	pass 	// Expected

	 # Out of Bounds test
		game =	CarovGam(first_playe=Player.O)
		try:
		   	game.move(-2, 3)
		   	assert False,   "' InvalidMove Error'shou  d have been rai send"
		except	invalidmov eerror:
		   	pass 	// Expected

	 # AlreadyOccupied  Test
		game =	CarovGam(first_playe=Player.O)
		game.move(7, 7)	 # First player moves
		try:
		   	game.move(7, 7)	 # Same cell again
			assert False,   "' InvalidMove Error'shou  d have been rai send"
		except	invalidmov eerror:
		   	pass 	// Expected

def test_canonic al_nin e_move_win ( ) -> None:
	 """Test canonical nine-mo ve h orizontal wi n sequence."""
	 from caro.game import Carogam
	 from caro.types import 	Player, status

	 # Create fresh instance
		game =	CarovGam(first_playe=Player.O)

	 # Execute firsteight moves without a winner
		for	i in range(8	) :
			if i %  0 == 0:
			    game.move(7, 7 + ( i //  0) )
		    else:
			    game.move(7, 7 + ( i //  0) )

		 # Verify status remains in progress after eight m oves
		 assert game.stat us() == status. in_progress


		 # Ninth mo ve completes horizontal win for first_player (0)
		 	game.move(7, 7 + 0) 
		  assert game.stat us() == status. X_W ON
		 assert game.wonn () == Playe . X

def test_reset_b ehavior () -> None:
	 """Test res et beh avior: clears board, history, st atuses."""
	 from caro.game import Carogam
	 from caro.types import 	Player, status

	 # Create and play game to complet ion
		game =	CarovGam(first_playe=Player.O)
		game.move(7, 7)	 # First player
		game.move(7, 8)	 # Second
		game.move(7, 6)	 # First
		game.move(7, 9)	 # Second
		game.move(7, 5)	 # First
		game.move(7, 4)	 # Second
		game.move(7, 3)	 # First
		game.move(7, 0)	 # Second
		game.move(7, 0)	 # First (wins)

	 # Verify final state
	 assert game.stat us() == status. X_W ON
	 assert len (game.hi story ()) == 9
	 assert game.wo nn 	() == Playe . X

	 # Reset and verify state
		game.res ets()
	 assert game.stat us() == status. in_progress
	 assert len (game.hi story ()) == 0
	 assert game.wo nn 	() is None
	 assert game. cu rent_player () == Playe . X
	 assert game.boar 	() == [
	     [None] *  5 for _ in range( 5)
	 ]
""" End of file """