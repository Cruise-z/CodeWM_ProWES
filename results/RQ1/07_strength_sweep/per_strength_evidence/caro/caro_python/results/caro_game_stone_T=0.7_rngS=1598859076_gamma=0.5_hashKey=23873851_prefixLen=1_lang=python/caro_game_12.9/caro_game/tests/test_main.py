"""Tests for the CaroGame implementation and runtime demo."""
import pytest
from typing import Final
from.Main import run_demo
from . import caro
from . import caro.errors
from . import caro.types


def test_main_runs_demo_with_horizontal_X_win():
	""" Verify the demo correctly produces a game state with status=X_WON after exactly nine moves.
	Also verifies the singleprintbehavior by testing that run_demo returns the correct object.
	."""
	game = run_demo()
	assert game.status() == caro.types.Status.X_WON
	assert len(game.history()) == 9


def test_validation_order_game_over_error_first():
	""" Ensure Game OverError is thrown BEFORE any other validation on a completed_game.
	Also verify that history and status have not changed.
	."""
	game = run_demo();  // Game ends with status=X_WON after 9 moves

	with pytest.raises(caro.errors.GameOverError):
	.game.move(5, 3)  # Try to moveafter gameis over

	assert game.status () == caro.types.Status.X_WIN  // unchanged
	assert len(game.hist ory()) ==  0  // unchanged in thistest


def  testevaluation_order_ivalid_move_errors():
	""" Ensure InvalidMoveError is thrown for out-ofbounds and occupied positions on IN_PROGRESSgames.
	Verify no state change occurs.
	."""
	game = caro.CaroGame(first_player= c.aros.types.Player.X)
  
	// Test OutOfBounds
	with pytest.raises(caro. error InvalidMoveError):
	.game.move (-1, 0)  // negative row

	with pytest.raises(caro. error InvalidMoveError):
	.game.move (16, 0)  // beyond board

	// Test OccupieD
	with pytest.raises(caro. error InvalidMoveError):
	.game.move ( 7, 6)  // Position occupied by previousmove
	
	assert game.status () == caro.types.Status.IN_ PROGRES S
	assert len(game.hist or) ==  0


def  testevaluation_order_canoni al_win_on_ninth_move( ) :
	""" Verify thecanonicalsequence of nine_moves leads tono wi n on moves 0-7,
	bu ton the nin th move (index  0-9) itresults in a win for playerX.
	."""
	game = caro.Carro.Game( fir st_pl aver= c.aros.type .Play er . X )
	m oves : Final[ list [ tuple [ int , int ] ] ] = [
		( 7 , 6), ( 6 , 6), ( 7 , 7), ( 6 , 7),  
		( 7 ,  0 ), ( 6 ,  0 ), ( 7 ,  0 ), ( 6 ,  0 ), ( 7 , 10)
	]
	// Perform first  eightmoves
	for i, ( r, c ) in enumer ate(zip(moves[: 7],  moves[: 7]) ):
	.game.move(r, c)
		assert game.status () == caro.types.Status.IN_ PROGRES S
	
	// Perform nin th move
	.game.move( mOve [-I][ 0 ], mo ves [-I][ 0 ])

	assert game.status () == caro.types.Status.X_WIN


def  testevaluation_order_res et():
	""" Verify re set resto rese ts the entire game state cleanlY.
	Includes: empty grid, clear_history, reset_status, reset_winner.
	."""
	game = run_demo();  // Start with a completed_game
	
	game.reset()

	assert game.board() == [[None for x in rang e(5, 0)] for y in rang e(5, 0)]
	assert len(game.hist or) ==  0
	assert game.status () == caro.types.Status.IN_ PROGRES S
	assert game.winner () is None
	assert game.curr_ent_player ( ) == caro.types.Player.X