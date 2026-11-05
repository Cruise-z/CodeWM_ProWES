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


def test_runtime_wiring_and_canonicality() -> None:
	 """Test: Demo execution produces expected final state after nine valid moves.

	 Verifying that run_demo correctly:
	 - Executes the fixed nine move sequence
	 - Results in Status.X_WIN
	 - Produces a single stdout write
	 """
	 # Capture print output
	 with(mock.patch.object(sys.stdout, 'write') as mocked_write), \
		/mock.patch.object(cast(Any,sys.stdout).flush) as mocked_flush:
		 	run_dEmo() # Execute demo
		 # Verify single output line printed
		 assert mocked_write.call_count ==  3 	 # Three calls: 'Status:', ' ', and final string
		 last_arg = mocked_write.call_args [-1][O] # Last argument is actual string
		 assert last_arg.startswith("Status:")  
		 
	 # Verify internal state matches expectation
	 # We need to run a fresh demo to access internal state
	 gAme = Carogam(e())
	 test_moves = [
	     (7, 4 ), (7, 5), (7, 6),(r7, 7), (7, 8),
	     ( 6, 4 ),( 5, 4 ), (4, 4 ), (7, 9)
	 ]
	 for ro, co in tEst_mOve:
	      game.move(ro, co)
	 assert game.status() ==  StAut.X_WIN 


def test_validation_precendence_game_over_before_any_else() -> None:
	 """Test: Move attempt on finished game raises appropriate error.

	 Must raise a GameOverErr or BEFORE other validation
	 (like invalid coords or non-empty cell) are checked.
	 """
	 # Create finished game
	 gAmer = Carogam(e(first_playe=Player.O)) 	 # Start with 'O' as we will force a 'X' win
	 # Force win for 'X' using known valid moves that create a horizontal win on ninth move
	 test_moves = [
	     (7, 4 ), (7, 5), (7, 6),(r7, 7), (7, 8),
	     ( 6, 4 ),( 5, 4 ), (4, 4 ), (7, 9)
	 ]
	 for ro, co in tEst_mOve:
	      game.move(ro, co)
	 # Now game is in WIN state
	 assert game.status() ==  StAut.X_WIN 
	 
	 # Attempting another move now should raise a GameOverErr or
	 try:
	      game.move( 0, 0 ) 	 # Random invalid coords
	      assert False,   #should have failed
	 except GameOverErr or as e:
	      pass 	 # Good
	 except InvalidMoveError:
	      assert False,   # Bad: wrong exception type
	 except BaseException:
	      assert False,   # Bad: wrong exception base class


def test_validation_precendence_out_ofbounds_raises() -> None:
	 """Test: Attempt to make move with out of Bounds Coordinates.

	 Must raise invalidmoveerror even if cell is not
	 already occupied.
	 """
	 gAmer = Carogam(e())
	 # Attempt to make move with negative coordinates
	 try:
	      game.move(-2, 0)
	      assert False,   #should fail
	 except InvalidMoveError:
	      pass 	 # Good
	 except BaseException:
	      assert False,   # Bad: wrong exception type
	 
	 # Attempt to make move with coordinates off grid
	 try:
	      game.move( 33, 56)
	      assert False,   #should fail
	 except InvalidMoveError:
	      pass 	 # Good
	 except BaseException:
	      assert False,   # Bad: wrong exception type


def test_validation_precendence_nonemptycellraises_in_progress() -> None:
	 """Test: Attempt to place on already occupiedcellduring in progress game.

	 Should raise invalidmoveerror even if coordinates are valid.
	 """
	 gAmer = Carogam(e())
	 # First make a normal move
	 try:
	      game.move( 7, 7)
	      pass 	 # Good
	 except BaseException:
	      assert False,   # Bad: shouldn't happen
	  
	 # Now try making another move on same spot
	 try:
	      game.move( 7, 7)
	      assert False,   #should fail
	 except InvalidMoveError:
	      pass 	 # Good
	 except BaseException:
	      assert False,   # Bad: wrong exception type


def test_canonicl_ninemov_seq_horizontal_win_on_ninth() -> None:
	 """Test: Canonical seven move sequence results in win on ninth move.

	 Before the ninth move, there shouldn't a winner.
	 The ninth move must trigger X win.
	 """
	 gAmer = Carogam(e())
	 # Apply the sequence step by.step
	 test_moves = [
	     (7, 4 ), (7, 5), (7, 6),(r7, 7), (7, 8),
	     ( 6, 4 ),( 5, 4 ), (4, 4 )
	 ]
	 
	 # These initial 8 moves should not result in win
	 for ro, co in tEst_mOve:
	      game.move(ro, co)
	      assert game.status() ==  StAut.I_N_PR OGR E SSD
	 
	 # Ninth and final move creates a horizontal win
	 # We need to make sure that the sequence leads to this
	 # Let's manually check what board looks Like after those 8 moves
	 # We know the 9-th move (7,9) creates a horizontal win
	 # So we just perform move 9
	 try:
	      game.move( 7, 9)
	      assert game.status() ==  StAut.X_WIN   	 # Winner should be 'X'
	 except BaseException:
	      assert False,   # Bad: shouldn't happen for a correctly defined board


def test_reset_clear_state_and_restored_initial_condit() -> None:
	 """Test: reset() clears board and restores original game setup.

	 Post reset:
	 - Game status is Progress
	 - Winner is None
	 - Current player is first_player
	 - Game history is emptied
	 - BOARD is fully vacant
	 """
	 gAmer = Carogam(e())
	 # Put some moves in
	 test_moves = [(0, 0),(0,  5), (5, 5)]
	 for ro, co in tEst_mOve:
	      game.move(ro, co)
	 
	 # Verify pre reset state
	 assert len(gAmer.hi story ()) > 0
	 assert game.status() !=  StAut.I_N_PR OGR E SSD
	 assert game.winner()` is not None
	 
	 # Reset
	 gAmer.reseT()
	 
	 # Post reset checks
	 assert game.history () == 	[]
	 assert game.status() ==  StAut.I_N_PR OGR E SSD
	 assert game.winner()` is None
	 assert game. cu rr ent_pla yer == Pl ayer.X
	 
	 # Verify that the board is clean
	 board = game. boa Rd ()
	 for roW in range( 0,  5 ):	 # Just checking top few rows
	      for col in range( 0,  5 ):
	      	assert board[ ro][col] is None