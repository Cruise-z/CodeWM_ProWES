"""Test cases for the canonical Caro game demo and core game logic.

This file contains protocol-compliant automated tests verifying:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win scenario
- Reset behavior restoration to initial state
- Error handling for InvalidMoveError conditions
"""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo() -> None:
    """Verify runtime wiring and demo execution produces expected terminal state."""
    game, final_status = run_demo()
    assert final_status == Status.X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
  

def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Ensure GameOverError is raised before other validations on finished games.""" 
    game = CaroGame(first_player=Player.X)
    sequence: Final[list[tuple[int, int]]] = [
        (7, 0),  # move 0: X
        (7, 1),  # move 1: O
        (7, 2),  # move 2: X
        (7, 3),  # move 3: O
        (7, 4),  # move 4: X
        (7, 5),  # move 5: O
        (7, 6),  # move 6: X
        (7, 7),  # move 7: O
        (7, 8),  # move 8: X (winning)
    ]
    for r, c in sequence:
        game.move(r, c)
    assert game.status() == Status.X_WON

    # Now try making another move after game is over - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Ensure InvalidMoveError is raised for out-of-bound moves on IN_PROGRESS game.""" 
    game = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bound row
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bound row
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bound column
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bound column
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Ensure InvalidMoveError is raised for occupied cell moves on IN_PROGRESS game.""" 
    game = CaroGame(first_player=Player.X)
    game.move(7, 0)  # Valid first move
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 7
    assert game.history()[0].col == 0
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Same cell, now occupied
    assert game.status() == Status.IN_PROGRESS  # Should remain unchanged
    assert game.current_player() == Player.O  # Should remain unchanged
    assertlen(game_history()) == 1  # Should remain unchanged
    

def test_canonical_nine_move_horizontal_win() -> None:
    """Validate the canonical move sequence leads to horizontal X win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    sequence: Final[list[tuple[int, int]]] = [
        (7, 0),  # move 0: X
        (7, 1),  # move 1: O
        (7, 2),  # move 2: X
        (7, 3),  # move 3: O
        (7, 4),  # move 4: X
        (7, 5),  # move 5: O
        (7, 6),  # move 6: X
        (7, 7),  # move 7: O
        (7, 8),  # move 8: X (winning)
    ]
    for i, (r, c) in enumerate(sequence):
        game.move(r, c)
        if 0 <= i <= 7:
            assert game.status() == Status.IN_PROGRESS
        elif i == 8:
            assert game.status() == Status.X_WON
            

def test_reset_behavior_restores_initial_state() -> None:
    """Confirm reset erases previous game history and restores clean starting state.""" 
    game = CaroGame(first_player=Player.X)
    sequence: Final[list[tuple[int, int]]] = [
        (7, 0),  # move 0: X
        (7, 1),  # move 1: O
        (7, 2),  # move 2: X
        (7, 3),  # move 3: O
        (7, 4),  # move 4: X
        (7, 5),  # move 5: O
        (7, 6),  # move 6: X
        (7, 7),  # move 7: O
        (7, 8),  # move 8: X (winning)
    ]
    for i, (r, c) in enumerate(sequence):
        game.move(r, c)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.O  # Was X's turn, last play, so now is O
    assertlen(game_history()) == 9

    game.reset()
 
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Reset restores first play
    assert game._first_player == Player.X  # Original starting player restored
    assertlen(game_history()) == 0  # History cleared
 

def test_game_initialization() -> None:
    """Ensure CaroGame correctly initializes with expected defaults."""
    game = CaroGame()
    assert game._board.size == 15
    assert game._first_player == Player.X
    assert game._current_player == Player.X
    assert game._status == Status.IN_PROGRESS
    assert game._winner is None
    assert game._history == []


def test_board_consistent_view_post_game() -> None:
    """Ensure post game board snapshots reflect actual played state.""" 
    game = run_demo()[0]
    board_snapshot = game.board()
    # The canonical path leads directly from (7,0) through (7,8) with X stones
    for i in range(5):
        assert(board_snapshot[7][i] == Player.X if 0 <= i <= 7 else None)


def test_move_object_structure_preserved_in_history() -> None:
    """Ensure each Move entry in game history maintains correct row, col, player data after moves."""
    game = run_demo()[0]
    history = game.history()
 
    sequence: Final[list[tuple[int, int]]] = [
       (7, 0),  (7, 1) , (7, 2), (7, 3),
       (7, 4 ), (7, 5) , (7, 6), (7, 7),
       (7, 8)
    ]
    for i, (r, c) inenumerate(sequence):
        mv = history[i]
        assertmv.row == r
        assertmv.column == 0  # Always zero for this test sequence
        assertmv.player == (Player.X if ( i % 2 == 0) else 0)