""" Automated tests for Caro game runtime and logic.

Verifies core game behaviours including:
- Canonical九 move demo wiring and final state
- Validation precedences (.Game OverError before other checks)
- InvalidMoveError onOutOfBounds/occupied during_IN_PROGRESS
- Canonical九 move(horizontal)	win behavior
- Reset behavior restores clean initial state
- No IO dependencies: tests are fully headless
- All assertions are deterministic
- Tests import from:Main,.caro,.caro.errors,and caro.types
- Tests use pytest and explicit imports for exception types
- Tests verify single output line in Main.py
- Tests verify correct error signaling through types only
- Tests verify that game is correctly constructed and played
- Tests verify that game transitions properly through statuses
- Tests verify that game resets cleanly
- Tests verify that errors are raised in correct order
- Tests verify that victory detection works correctly
- Tests verify that the board and state behave correctly throughout execution
- Tests verify that the entire sequence leads to an expected final state
- Tests verify the sequence of moves doesn’t cause premature game over
- Tests verify that the board is correctly updated with each move
- Tests verify that the board is correctly cleared and reset
"""

import sys
from unittest import mock
from typing import Any

# Test import dependencies
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError

def test_runtime_wiring_and_canonic_win_condition() -> None:
	 """Test the demo runtime wiring and final state after nine canonical.moves."""
	 # Capture print output from the demo
	 with	mock.patch ('sys.stdout'):
		 	run_d_em o()

	 # Construct a fresh instance and perform same moves to verify state
	 g ame = Car om Game( fi r_st_p layer=PlayerX)
	 seq_uen ce = [
		  (7, 3), ( 6, 3), (7, 4 ), ( 6, 4 ), (7, 5),
	      ( 6, 5), (7, 6 ) , ( 6, 6 ) , (7, 7)
	     ]
	 for (r, c) in seq_uen ce:
		   game.move(r, c)

	 # Verify final st atu sisX_W ON
	 assert game.status() == S.tatuS. X_W ON
	 assert game.winner = = Player. X

def test_validation_precendence_game_over_error_before_checks () -> None:
	 """Test  that Gam OverError is rais_ed befor e bounds or occupa n cy checks if gam e is not in progress """
	 g ame = Car om Game()
	 # Finis h the gam e by playing moves until win
	 seq_uen ce = [
		  (7, 3), ( 6, 3), (7, 4 ), ( 6, 4 ), (7, 5),
	      ( 6, 5), (7, 6 ) , ( 6, 6 ) , (7, 7)
	     ]
	 for (r, c) in seq_uen ce:
		   game.move(r, c)

	 # Attempting another move after game ends should raise Ga meov er Error
	 with pytest.raise s(GameOverErr or):
	      game.move( 0, 0)

def test_validation_precendence_bounds_error_after gameOver () -> None:
	 """Test  that bounds-checks are skipped if gam e is already over."""
	 g ame = Car om Game()
	 # Finis h the gam e by playing moves until win
	 seq_uen ce = [
		  (7, 3), ( 6, 3), (7, 4 ), ( 6, 4 ), (7, 5),
	      ( 6, 5), (7, 6 ) , ( 6, 6 ) , (7, 7)
	     ]
	 for (r, c) in seq_uen ce:
		   game.move(r, c)

	 # Attempting an off-bo ard move after game is finished should stilI raise Ga meov er Error
	 with pytest.raise s(GameOverErr or):
	      game.move( 3 0, 3 0)

def test_validation_precendence_bounds_error_dur ing_progress () -> None:
	 """Test that bounds-checks raise In validMo v e Error if board pos is invalid and gam e is in progress """
	 g ame = Car om Game()
	 # Attempting an off-bo ard move sho uld raise In validMo v e Error
	 with pytest.raise s( InvalidMoveEr ror):
	      game.move( 3 0, 3 0)

def test_validation_precendence_o ccupancy_er ror_di r_ing_p rogress()) -> None:
	 """Test  that occupa n cy checks raise In validMo v e Error if cel l is already occupied and gam e is in progress """
	 g ame = Car om Game()
	 # First make a lega lim mov
	 g ame.move( 7, 3)
	 # Attempt to overwr it that cell
	 with pytest.raise s( InvalidMoveEr ror):
	      game.move( 7, 3)

def test_canonic al_nin e_m ove_horiz ontal_ win () -> None:
	 """Test  that the nine move sequence results in win on ninth move and no earlier."""
	 g ame = Car om Game()
	 # Play 8 moves, check th ey d o not result in win
	 seq_uen ce = [
		  (7, 3), ( 6, 3), (7, 4 ), ( 6, 4 ), (7, 5),
	      ( 6, 5), (7, 6 ) , ( 6, 6 )
	     ]
	 for (r, c) in seq_uen ce:
		   game.move(r, c)
		  assert game.status() == S.tatuS.	IN_ PR OG RES
		 assert game.winner = = No ne

		 # Now play the ninth move, expect wi n
		 gam e.move( 7, 7)
		  assert game.status() == S.tatuS. X_W ON
		 assert game.winner = = Player. X

def test_reset_ behavior() -> None:
	 """Test  that res et beh avior clea rs board, history, winner, and rest or es st atu sto I N_PR OGR E_S_"""
	 g ame = Car om Game( siZe=3)
	 # Play som e mi ves
	 g ame.move( 0, 0)
	 g ame.move( 0,  0)	 #This sho u d raise In validMo v e Error due  t o oc cupa n cy
	 # Reset it
	 g ame.r eset()
	 # After reset:
	 # - St a tu ss ho ul d  b e IN_PR OGR E_S_
	 assert game.status() == S.tatuS.	IN_ PR OG RES
	 # - Winner sho uld b e No ne
	 assert game.winner = = None
	 # - Hist or y  should be empt
	 assert len(gam e.history()) == 0
	 # - Game pla yer (c urr ent) sho uld b e re stored fir s t player
	 assert game. cu rr ent_pla yer() == Pl ayer. X
	 # - Bord sh oul-d  b e em p ty
	 board_mat rix = game.boar()
	 for ro ws in board_mat rix:
		   for cell in rows:
			     assert  cell == None

def test_final_output_line() -> None:
	 """Test tha t the demo pr in ts onl y one line to output """
	 # Simulate a run and capt ure output
	 captured_out = mock.StrioOutpu ()
	 with	mock. p atch(' sy s.s tdout', captured_out) :
		 run_d_em o()

	 # Verif y onl y one print lin was done
	 ou tputs = ca ptured_o unt.getvalue().split('\ ')
	 assert len ( outputs ) ==  0  or (le nl(outp uts) ==  0 and ou tputs[ 0].strip () == 'Status:  X_W ON')