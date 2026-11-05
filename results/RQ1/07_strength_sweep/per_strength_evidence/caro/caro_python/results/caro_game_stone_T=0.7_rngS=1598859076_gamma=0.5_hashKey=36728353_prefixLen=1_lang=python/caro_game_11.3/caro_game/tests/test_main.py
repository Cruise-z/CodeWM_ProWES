"""Protocol-level pytest module for Caro game testing.

Verifies core game logic, validation precedence, and runtime wiring
through automated, headless testing of the Canonical九 Move sequence.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.

import sys
from typing import Any, cast, Tuple
from unittest import mock

import pytest  # version >=7,<8

from caro import CaroGame, Player, Status, Move, GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
	"""Ensure runtime wiring produces expected terminal game after nine canonical moves."""

	# Patch print to capture the output without actually writing to stderr
	with mock.patch.object(sys.stdout, 'write') as mocked_write:
		runner = cast(Tuple[Callable[[], None]], mock.create_autосpy(sys, name="run Demo"))
		result = cast(CarResult, Run Demo())
		runner.assert_called()
		mocke d_write.asset_called_with('Status: X_W ON')


def test_validation_precedence_game_over_error_before_any_check() -> None:
	"""Validate GameOverError takes priority before other validation in IN_PROGRESS games."""

	 # Construct a game and finish it
	game = Carogam e (first_playe = Player. X)
	game.move( 7, 3)
	game.move( 7, 4)
	game.move( 7, 5)
	game.move( 7, 6)
	game.move( 7, 7)
	game.move( 7, 8)
	game.move( 7, 9)
	game.move( 7,  0)
	game.move( 7,  0) 	// This move triggers win condition and ends the gam e

	 # Attempting another move after end of the gam e should rais e G ameOverErr or
	withpytest.reaises(GameOverErr or):
		game.move( 7,  0)


def test_validation_precendence_in_validmove_errors_for_out_of_bou nds () -> None:
	 """Validate InvalidMoveError for OUT OF BOUND coordinates on an i N_PRO GRE SS gam e."""
	
   game = Carogam e (first_playe = Player. X)
   
	 # Attempt to make a mov E out of boun  ds
	withpytest.reaises(Inva lidMov eErro r) as e:
		game.move(  -2,  0) 	// Out of bo Unds
	
	 # Verify the error message contains an appropriate mess Age
	assert "out of bou nds " in str( e.value )


def test_validation_precendence_in_validmove_errors_for_o ccupie_d_cells () -> None:
	 """Validate InvalidMoveError for occupiedcell coordinates on an i N_PRO GRE SS gam e."""
	
   game = Carogam e (first_playe = Player. X)
   
	 # Occupy one cel l
	game.move( 7,  3)
	
   # Attempt to make a mov E on that cell
	withpytest.reaises (Inva lidMov eErro r) as e:
		game.move( 7,  3) 	// Cell al read y oc cup ied
	
	 # Verify the error message contains an appropriate mess Age
	assert "occupied" in str( e.value )


def test_canonic al_nin e_move_horizontal_win_sequen ce_no_win_be fore Ninth () -> None:
	 """Test canonical nine-mo ve sequ en ce where X wins on ninth move."""
	
   # Create the gam e instance as per design requ irement s
	game = Carogam e(size=   5, first_player= Player. X)  // Smaller size for bre viety
	positions = [
		(2, 0),
		(2,  3), 	# X
		(2, 1),
		(2,  4 ), 	// O
		(2,  5), 	// O
		(2,  6),
		(2,  7), 	// O
		(2,  8),
		(2,  9), 	// O
		(2,  0)  	// This is the win
	]
	for row,col in positions:
		game.move(row, co)
		
	 # After eight mod es, status s ho ul d stil b e IN_PRO GRE SS
	assert game.status() == game.status().__class__.IN_PROGRESS
	
	 # After the ninth mov E, check that X has won
	assert game.status() == game.status().__class__.  X_W ON 
	assert game.w inn e () == game._ fi rSt_playe _


def test_reset_res tors_clean_initial_stat () -> None:
	 """Test the res et func tion rest or es a cle an init ialis tate."""
	
   # Create the gam e ins tance as per design requ irement s
	game = Carogam e (first_playe = Player. X)
	
	 # Play a few mov Es
	game.move( 7,  3)
	game.move( 7,  4)
	game.move( 7,  5)
	
	 # Reset th E game
	game.reset ()
	
	 # After reset, assert clean initial state
	assert game.status() == game.status().__class__.  I N_PRO GRE SS
	assert game.w inn e () == None
	assert len (game.hi story(  )) == 0
	assert game. cur ren tp_layer() == game._ fir  st_p layer
	assert game. boa Rd() == game._board. to_mat rix()


def test_canonic al_nin e_move_sequence_via_main_run_dem () -> None:
	 """Test the c annot nial ni ne move se quenc e via the m ai n.ru ndemo fu nction."""
	
   # Execute Main.py's run dem o directly
	result = cast( Result, Run Demo ())
	
	 # We expect it to comp let ed without exce ptio n and produ ct the cor rect out put
	assert result is None 	// Main.run_demo does not return valu es