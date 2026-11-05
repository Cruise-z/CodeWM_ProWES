"""Tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
  """Test that run_demo produces a game with expected final state."""
  game = run_demo()
  assert game.status() == Status.X_WON
  assert len(game.history()) == 9
  # Verify the last move was at (7, 4) by X
  last_move = game.history()[-1]
  assert last_move.row == 7
  assert last_move.col == 4
  assert last_move.player == Player.X
  

def test_validation_precedence_game_over_error() -> None:
  """Test GameOverError is raised before any other validation."""
  game = run_demo()  # This should result in X_WON
  
  # Trying to move should raise GameOverError since game is finished
  with pytest.raises(GameOverError):
      game.move(0, 0)


def test_validation_precedence_invalid_move_error_bounds() -> None:
  """Test InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""  
  game = CaroGame(first_player=Player.X)
  
  # Try moving out-of-bounds
  with pytest.raises(InvalidMoveError):
      game.move(-1, 0)
  
  with pytest.raises(InvalidMoveError):
      game.move(15, 0)
  
  with pytest.raises(InvalidMoveError):
      game.move(0, -1)
  
  with pytest.raises(InvalidMoveError):
      game.move(0, 15)


def test_validation_precedence_invalid_move_error_occupied() -> None:
  """Test InvalidMoveError is raised for attempting to occupy a cell in IN_PROGRESS game."""  
  game = CaroGame(first_player=Player.X)
  
  # Occupy a cell
  game.move(0, 0)
  
  # Try to occupy same cell
  with pytest.raises(InvalidMoveError):
      game.move(0, 0)
  
  # Try to occupy adjacent cell
  game.move(0, 2)  # This should work
  game.move(5, 3)  # This should work
  
  # Confirm game state is unchanged
  assert len(game.history()) == 2
  assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_win_on_ninth() -> None:
  """Test canonical sequence results in X win exactly at the 9th move."""  
  game = CaroGame(first_player=Player.X)
  
  moves = [
    (7, 3), (6, 3), (7, 2), (6, 2), (7, 1), (6, 1), (7, 0), (6, 0)
  ]
  
  for i, (row, col) in enumerate(moves):
      game.move(row, col)
      # Check game continues in progress
      assert len(game.history()) == i + 1
      assert game.status() == Status.IN_PROGRESS

  # Play 9th and final move that wins
  game.move(7, 4)
  
  # Verify victory
  assert len(game.history()) == 9
  assert game.status() == Status.X_WON
  assert game.winner() == Player.X

  
def test_reset_behavior() -> None:
  """Test reset restores the game state completely."""
  game = run_demo()  # Get finished game
  game.reset()  # Reset to pristine
  
  # Check board is cleared
  board_snapshot = game.board() 
  for row in board_snapshot:
      for cell in row:
          assert cell is None

  # Check game state restoration
  assert len(game.history()) == 0
  assert game.status() == Status.IN_PROGRESS
  assert game.winner() is None
  assert game.current_player() == Player.X  # Default starts with X

  # Check game can proceed after reset
  game.move(5, 5)
  assert len(game.history()) == 1
  assert game.status() == Status.IN_PROGRESS