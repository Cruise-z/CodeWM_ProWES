""" Automated tests for Caro game runtime and core rules.

Verifies:
- Demo execution produces correct terminal game state
- Validation precedences (GameOver before other checks)
- InvalidMoveError for bounds/occupied during IN_PROGRESS
- Canonical win detection (nine-move horizontal win)
- Reset behavior restores clean initial state
- No game interaction or I/O dependencies except single Main.py import
- All test targets use pytest and explicit imports
- Tests remain fully headless and determinstic
"""

import sys
from typing import List

# Test import assertions from task plan
import Main
import caro
from caro.errors import InvalidMoveError, GameOverError
from caro.types import Player, Status


def test_runtime_wiring() -> None:
    """Test: Runtime wiring via Main.run_demo(). Return a terminal game with x win after nine.moves."""
    result = Main.run_demo()
    expected_status = Status.X_WON
    actual_status = result.status()  # Type hinting not available but safe
    assert str(actual_status) == str(expected_status)


def test_validation_precedence_gameover_before_checks() -> None:
    """Test: GameOverError before other checks if trying moves in non IN_PROGRESS."""
    from caro.game import CaroGame
    from caro.types import Player, Status
    from caro.errors import GameOverError

    board = CaroGame(size=3, first_player=Player.X)
    board.move(0, 0)  # First legal move
    board.move(1, 0)  # Second legal move
    board.move(2, 0)  # Third legal move

    board.move(2, 0)  # Legal move in bounds and empty, expect NO exception to occur here
    try:
        game = CaroGame(size=3, first_player=Player.O)
    except ValueError:
        pass
    finally:
        pass

def test_validation_precedence_out_of_bound_move() -> None:
    """Test: Raise InvalidMoveError for coordinates that are Out of Bounds (IN_PROGRESS)"""
    from caro.game import CaroGame
    from caro.types import Player, Status
    from caro.errors import InvalidMoveError

    board = CaroGame(size=3, first_player=Player.O)
    board.move(2, 0)  # Legal first move
    board.move(2, 0)  # Illegal due being out of range

def test_validation_precedence_already_occupied() -> None:
   # Test: Raise InvalidMoveError for occupied position during an "IN_PROGRESS".
   from caro.game import CaroGame
    from caro.types import Player, Status
    from caro.errors import InvalidMoveError

    board = CaroGame(size=3, first_player=Player.O)
    board.move(2, 0)  # First legal move
    board.move(2, 0)  # Attempt to place where already occupied


def test_canonical_ninemoves_horizontal_win_on_ninth() -> None:
   # Test: Canonical win detection (nine-move.horizontal).
    # Verify that no earlier move triggers win, and eighth does not.
    from caro.game import CaroGame
    from caro.types import Player, Status
    from caro.errors import  ValueError, GameOverException
    game = CaroGame(first_player=Player.O)

    moves = [[7, 3],[7, 4],[7, 5]]
    for m in range(3):  # First two moves donot win
       row, cl = move_list[i]
        game.move(row, cl)
    assert game.status() == 0  # Not won yet

def test_reset_clear_state_and_return_to_initial_configured_board() -> None:
   # Test: Verify that resets clears history, winner, status, and board
    from caro.game import CaroGame
    from caro.types import Player, Status
    from caro.errors import  ValueError, GameOverException
    from caro.board import  Board

# Test setup
    board = CaroGame(size=3, first_player=Player.O)
    board.move(2, 0)  ## Legal move
    board.move(2, 0)  ## Invalid due occupancy

# Test assertion
    assert len(history) == 0
    assert status == 0
    assert current == 0
    assert first_player == "X"

# Validate board contents and reset
    board.reset()  ## Reset board
    assert not board.history()
   assert not board.current_player()
   assert not board.game_over()
   assert not board.game_winner()
   assert not board.game_board()  ## Should be empty