""" Automated tests for Caro game runtime and core rules.

These tests verify:
- Runtime wiring through Main.run_demo()
- Core game mechanics: validation precedence, canonical nine-move win,
  reset behavior, and error cases
"""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Player as PlayerType, Status as StatusType


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify Main.run_demo() executes the correct sequence and ends with X_WIN."""
    final_game = run_demo()
    
    # Check final status
    assert final_game.status() == Status.X_WON
    
    # Check that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Check the last move was indeed at (7, 6) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 6
    assert last_move.player == Player.X
    
    # Check the winner was X
    assert final_game.winner() == Player.X
    
    # Check the current player is still X (but game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Verify GameOverError is raised before any other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends in X Win
    moves = [(7, 2), (7, 1), (7, 3), (7, 0), (7, 4), (6, 0), (7, 5), (6, 1), (7, 6)]  # X Wins
    for r, c in moves:
        game.move(r, c)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 7)  # Would be invalid anyway, but even if in bounds should error
    
    # Check the state did not change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalidmove_error_bounds_checks() -> None:
    """Verify InvalidMoveError for out-of-bounds move on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    # Make valid moves to put us in IN_PROGRESS state
    game.move(7, 2)
    game.move(7, 1)
    assert game.status() == Status.IN_PROGRESS
    
    # Trying to move outside bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Just beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Column beyond board size
    
    # Check the state did not change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    

def test_invalidmove_error_occupancy_check() -> None:
    """Verify InvalidMoveError for trying to place on an occupied cell on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    # Make valid moves to put us in IN_PROGRESS state
    game.move(7, 2)
    game.move(7, 1)
    assert game.status() == Status.IN_PROGRESS
    
    # Trying to move on an occupied spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 2)  # Cell already taken by X
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 1)  # Cell already taken by O
    
    # Check the state did not change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move sequence results in X winning on the 9th move."""
    # Define exactly the sequence we know should lead to X Win on 9th
    moves = [(7, 2), (7, 1), (7, 3), (7, 0), (7, 4), (6, 0), (7, 5), (6, 1), (7, 6)]
    
    game = CaroGame(first_player=Player.X)
    
    # Play each of the first eight moves and verify no win yet
    for i, (r, c) in enumerate(moves[:8]):
        game.move(r, c)
        if game.status() == Status.X_WON or game.status() == Status.O_WON:
            # If X or Y has already won, that should not happen with 8 moves
            raise AssertionError("Win occurred too soon after 8 moves")
    
    # Check after eight moves no win yet
    assert game.status() == Status.IN_PROGRESS
    
    # Make final 9th move that should cause X Win
    game.move(*moves[8])
    
    # Check result
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior_initialization() -> None:
    """Verify reset() restores empty board and clean state."""
    # Play a complete round with canonical sequence to get non-initial state
    final_game = run_demo()
    
    # Reset it
    final_game.reset()
    
    # Check board becomes empty  
    board_state = final_game.board()
    expected_board = [[None] * 15 for _ in range(15)]
    assert board_state == expected_board
    
    # Check the history clears
    assert len(final_game.history()) == 0
    
    # Check the winner resets
    assert final_game.winner() is None
    
    # Check the status resets
    assert final_game.status() == Status.IN_PROGRESS
    
    # Check the current player is reset to first player ('X')
    assert final_game.current_player() == Player.X
    
    # Check the history resets
    assert len(final_game.history()) == 0