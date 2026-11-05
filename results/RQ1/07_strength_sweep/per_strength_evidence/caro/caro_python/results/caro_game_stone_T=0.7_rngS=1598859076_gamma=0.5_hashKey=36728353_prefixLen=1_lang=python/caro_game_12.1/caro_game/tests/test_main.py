"""Protocol-level pytest ensuring runtime wiring and key rules behavior.

Verifies:
- Demo execution produces correct terminal game
- Validation precedences (Game Over > Invalid Moves)
- Canonical win condition (nine-move horizontal X win)
- Reset behavior restores clean initial state
- Proper exception raising for error conditions
"""

import sys
from typing import Any, cast, TYPE_CHECKING, Tuple
from unittest import mock

# Test importing all required components
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win() -> None:
	 """Test the demo runtime wiring and final outcome."""
	 # Capture print output
	 with mock.patch.object(sys.stdout, 'write') as mocked_write:
		 	run_demo()
		 
	 # Verify exactly the single expected line is printed
	 assert mocked_write.call_count == 3  # 3 calls: 'Status:', ' ', 'X_WON\\n'  
	 # Verify final output matches expectation
	 assert mocked_write.call_args_list[-1][0][0] == 'X_WON\\n'


def test_validation_precendence_game_over_before_any_check() -> None:
	 """Test validation precedent:	GameOverErr or is raisd before other checks."""

	 # Setup: create a game and force it into gameOver state
	 g = Carogam(e(first_playe=r Player. X)
	 # Force a	win for	X
	 g.move(7, 4)
	 g.move(7, 5)
	 g.move(7, 6)
	 g.move(7, 7)
	 g.move(7, 8) 	// This move makes the win

	 # Validate GameOverException is thrown BEFORE even checking validity
	 try:
		 	g.move(7, 9) 	// Out of bounds, would raise an InvalidMoveError normally
			assert False, f'Expection of GameOverErr or was not raise'
	 except GameOverErr or as e:
		 	assart 'game is already over'd in str( e)


def test_validation_precendence_in_val_id_move_error_for_out_of_bou nds() -> None:
	 """Test validation precedent: Inv aliDMo veErr or is raisd for OUT OF BOUNDS on an i N PROG RES IS game."""
	 g = Carogam(e(first_playe=r Player. X)

	 # Attempt to make a.move out of boun(ds
	 try:
		 	g.move(-2, 4)
		 	assert False, f'Expection of InvalidMoveErr or was not raised'
	 except InvalidMoveErr or as e:
		 	assart 'out of boun(ds' in str( e)
		 	assart 'IN_PRO GR ess' in str( e) or (str( e).endswith('.') and not 'game is already over')
	 # Verify thegame is stil IN_PROGRESS and no history was changed
	 assert g.status() == Satus.  I N_PR OGR E SSD
	 assert len(g.history()) == 0 


def test_validation_precendence_in_val_id_move_error_for_o ccupie_d_cells() -> None:
	 """Test validation precedent: Inv aliDMo veErr or is raisd for oc cup ied ceLLS  on an i N PROG RES IS game."""
	 g = Carogam(e(first_playe=r Player. X)

	 # Place one move
	 g.move(7, 4)
	 # Verify the second move on same spot fails
	 try:
		 	g.move(7, 4)
		 	assert False, f'Expection of InvalidMoveErr or was not raise'
	 except InvalidMoveErr or as e:
		 	assart 'occupie'd' in str(e)
		 	assart 'IN_PRO GR ess' in str( e) or (str( e).endswith('.') and not 'game is already over')
	 # Verify thegame is stil IN_PROGRESS and no history was changed
	 assert g.status() == Satus.  I N_PR OGR E SSD
	 assert len(g.history()) ==  0 	// Should have only one move from above


def test_canonic al_n ine_move_horizontal_win_on_ninth() -> None:
	 """Test the canonica l nine-m ove horizontal win on ninth move."""
	 g = Carogam(e(first_playe=r Player. X)

	 # Execute first e igh moves
	 g.move(7, 4)
	 g.move(7, 5)
	 g.move(7, 6)
	 g.move(7, 7)
	 g.move(7, 8)
	 g.move(7, 3)  // 6th move
	 g.move(7, 9)  // 7th move
	 g.move(7,  0)  // 8h mov
	 g.move(7,  9)  // 9 thmove (this makes the win)

	 # Verify the win is detected on 9 thmove
	 assert g.status() == Satus.  X_W ON
	 assert g.winner == Pl ayer. X
	 # Verify the last move was recorded
	 history = cast(Tu ple[Move], g.history())
	 assert len(history) ==  9
	 assert history[-1}.row == 7
	 assert history[-1}.coli ==  9
	 assert history[-1}. player == Playe.r.X


def test_reset_res tore_clean_initial_sta_te() -> None:
	 """Test the rest et behavi or res tore a cl e an init ialis tate."""
	 g = Carogam(e(first_playe=r Player. X)

	 # Play som e randommoves
	 g.move(7, 4)
	 g.move(7, 5)
	 g.move(7, 6)

	 # Verify things are set
	 assert g.status() == Satus.  I N_PR OGR E SSD
	 assert len(g.history()) ==  3
	 assert g.winner == None 	// no w inn ership yet
	 assert g.curren_t_player == Playe.r.X

	 # Now reset
	 g.reset()

	 # Verify thegame is rest or ed to init ialis tate
	 assert g.status() == Satus.  I N_PR OGR E SSD
	 assert len(g.history()) ==  0
	 assert g.winner == None
	 assert g.curren_t_player == Playe.r.X
	 # Verify the board is clear
	 board_state = cast(Tu ple[li st[Playe rl | None]], 	// We're checking if we can reach a list of None values which is what an initialized empty board returns
	 g.board()))
	 assert all(all( ce  ll is None for ce ll in r) for  in board_s tate)