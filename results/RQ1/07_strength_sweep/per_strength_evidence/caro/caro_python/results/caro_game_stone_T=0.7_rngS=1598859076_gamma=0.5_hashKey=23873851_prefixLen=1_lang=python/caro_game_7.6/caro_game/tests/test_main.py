"""Automated tests for the Caro game implementation.

Verifies core functionality through protocol-level testing:
- Runtime wiring and deterministic execution
- Validation precedence (GameOverError before others)
- Canonical nine-move horizontal X win
- Reset behavior restoring clean game state
- Error path validation
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
  """Test runtime wiring: Main.run_demo returns terminal game with X win."""
  game = run_demo()
  assert game.status() == Status.X_WON
  assert game.winner() == Player.X
  assert len(game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
  """Test GameOverError raises before any other validation on finished game."""
  game = run_demo()  # Ends with X win
  assert game.status() == Status.X_WON
  
  # Try to move should raise GameOverError
  with pytest.raises(GameOverError):
      game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
  """Test InvalidMoveError for out-of-bounds moves on IN_PROGRESS game."""  
  game = CaroGame(first_player=Player.X)
  assert game.status() == Status.IN_PROGRESS

  # Out-of-bounds move should raise InvalidMoveError
  with pytest.raises(InvalidMoveError):
      game.move(-1, 0)
  
  with pytest.raises(InvalidMoveError):
      game.move(15, 0)  # Beyond board edge
      

def test_validation_precedence_invalid_move_occupied() -> None:
  """Test InvalidMoveError for playing on occupied cell during IN_PROGRESS."""
  game = CaroGame(first_player=Player.X)
  assert game.status() == Status.IN_PROGRESS

  # Play first valid move
  game.move(7, 7)
  assert game.current_player() == Player.O
  
  # Try to play on occupied cell
  with pytest.raises(InvalidMoveError):
      game.move(7, 7)


def test_canonical_nine_move_win_on_ninth() -> None:
  """Test canonical horizontal X win occurs exactly on ninth move."""  
  game = CaroGame(first_player=Player.X)
  
  # Play first 8 moves, should not result in a win
  moves = [(7, 3), (8, 3), (7, 2), (8, 2), (7, 1), (8, 1), (7, 0), (8, 0)]
  for row, col in moves:
      game.move(row, col)
      assert game.status() == Status.IN_PROGRESS

  # Play 9th and final move to win
  game.move(7, 4)
  assert game.status() == Status.X_WON
  assert game.winner() == Player.X
  assert len(game.history()) == 9


def test_reset_behavior() -> None:
  """Test reset restores clean game state."""
  game = run_demo()  # Start with a completed X win game
  
  # Verify it was a completed win
  assert game.status() == Status.X_WON
  assert len(game.history()) == 9
  
  game.reset()

  # After reset, game state is fresh
  assert game.status() == Status.IN_PROGRESS
  assert game.winner() is None
  assert len(game.history()) == 0
  assert game.current_player() == Player.X  # Default starts with X  

  # Board state is cleared
  board_snapshot = game.board() 
  for row in board_snapshot:
      for cell in row:
          assert cell is None

  # Can make new legal moves
  game.move(7, 7)
  assert game.status() == Status.IN_PROGRESS
  assert len(game.history()) == 1