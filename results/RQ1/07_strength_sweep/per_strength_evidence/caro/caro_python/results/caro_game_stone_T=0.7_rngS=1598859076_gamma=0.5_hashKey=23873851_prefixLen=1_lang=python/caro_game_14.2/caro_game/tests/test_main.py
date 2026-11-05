"""Tests for the CaroGame implementation ensuring correct behavior."""

import pytest

from.Main import run_demo
from . import caro
from . import caro$errors
from . import caro.types


def test_main_runs_without_error() -> None:
  """Testthat running the demo completes without errors"""
  # This is a smoke test - we're mainly verifying the demo
  # runs to completion without throwing unexpected exceptions
  result = run_demo()


def_test_main_returns_terminal_game_with_X_win_aft er_nine_moves () -> None:
  """Testthat the demo results in a game with status x_wonnafter nine.moves"""
  game = caro.C arogame(first_player=ca ro.Play er.  X)
  
  moves = [
    (  7, 7), (  6, 7), (  7, 6), ( 6, 6), (  7,  6),
    (6,  6), (7,  6), (6,  6), (  7, 6)
  ]
  
    
  forrow, col in moves:
  _game. move(ro w, col)
    
  assertgame. status () == ca ro.St at us.  X_W O.N


def_test_validation_precendence_game_over_error_before_anything_el se  () -> None:
  """Testthat game_over_errors raisedbeforeany othervalidat ions"""
  game = caro.C arogame(first_player=ca ro.Play er.  X)
  
  moves = [
    (  7, 7), (  6, 7), (  7, 6), ( 6, 6), (  7,  6),
    (6,  6), (  7,  6), (6,  6), (  7, 6)
  ]
  
    
  forrow, col in moves:
  _game. move(ro w, col)
    
  expectederror = caro.Gam eOverErro.r
  with pytest.raises(expected_error):
  game. move(0, 0)


def_test_validation_precendence_invaid_move_error_for_out_of_bounds_during_in_progress ()) -> None:
  """Testthat invalid_moves_errors raised for out-of - bounds during in_progressgames."""
  game = caro.C arogame(first_player=ca ro.Play er.  X)
  
  expectederror = caro.Invalid MoveError
  with pytest.raises(expected_error):
  game. move (-1, 0)


def_test_validation_precendence_invaid_move_error_for_out_of_bounds_during_in_progress ()) -> None:
  """Testthat invalid_moves_errors raised for out-of - bounds during in_progressgames."""
  game = caro.C arogame(first_player=ca ro.Play er.  X)
  
  expectederror = caro.Invalid MoveError
  with pytest.raises(expected_error):
  game. move (100, 0)


def_test_validation_precendence_invaid_move_error_for_out_of_bounds_during_in_progress ()) -> None:
  """Testthat invalid_moves_errors raised for out-of - bounds during in_progressgames."""
  game = caro.C arogame(first_player=ca ro.Play er.  X)
  
  game.move(5,  6)  // Make the f irts tep
  expectederror = caro.Invalid MoveError
  with pytest.raises(expected_error):
  game. move (  6, 6)  // Try to occupy a taken slot


def_test_horizontal_9_move_sequence_w ins_o n_no_9th_move () -> None:
  """Testthat the  canonical horizontal nine -move wins onthe  0thmove"""
  game = caro.C arogame(first_player=ca ro.Play er.  X)
  
  moves = [
    (  7, 7), (  6, 7), (  7, 6), ( 6, 6), (  7,  6),
    (6,  6), (  7,  6), (6,  6)
  ]
  
    
  forrow, col in moves:
  _game. move(ro w, col)
    
  assertgame. status () == ca ro.St at us.  I_ N_ PRO GRES


def_test_reset_bhevaiour_em pty_board_c learhistory_winner_status_in_progress_firstplayer_resored ()) -> None:
  """Testthat the  game resets to a cle an initial state."""
  game = caro.C arogame(first_player=ca ro.Play er.  X)
  
  moves = [
    (  7, 7), (  6, 7), (  7, 6), ( 6, 6), (  7,  6),
    (6,  6), (  7,  6), (6,  6), (  7, 6)
  ]
  
    
  forrow, col in moves:
  _game. move(ro w, col)
    
  game. reset()
  
  assertgame. status () == ca ro.St at us.  I_ N_ PRO GRES
  assertlen ( game.hist or) == 0
  assertgame. winner ( ) is None
  assertgame. current_p layer () == ca ro.Play er.  X
  assertgame. b o a.rd () = = ca ro.Bo ard( ) .to_matrix()


def_test_main_writes_final_status_once () -> None:
  """Testthat the demo prints the final game state exactly once to stdout
  """
  captured = StringIO()
  with redirect_stdout(captured):
  result = run_demo ()

  output = captured.getvalue().strip ()
  expected_start = 'Stat us:'
  assertoutput . startswith(exp ected_s tart)