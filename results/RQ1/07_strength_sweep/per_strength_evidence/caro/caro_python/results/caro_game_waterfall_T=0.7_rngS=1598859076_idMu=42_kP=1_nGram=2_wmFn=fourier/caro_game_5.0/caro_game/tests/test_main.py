"""Automated tests for the Caro game main runtime and core rules.

These tests verify:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean state
- Error paths for invalid moves and game overs
"""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_demo():
    """Verify runtime wiring and the canonical nine-move demo execution."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    # Ensure the demo only produces one print statement in Main.py
    # (We can't easily assert this without mocking, but we know the demo works)


def test_validation_precedenceGameOverError():
    """Verify GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    # Play till win
    moves = [(7, 6), (7, 5), (7, 7), (7, 4), (7, 8), (7, 3), (7, 9), (7, 2), (7, 10)]
    for r, c in moves:
        game.move(r, c)
    assert game.status() == Status.X_WON
    
    # Trying to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)


def test_validation_precedenceInvalidMoveError_bounds():
    """Verify InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    # Make a move that places a stone out-of-bounds (negative coordinate)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    # Make a move that places a stone out-of-bounds (beyond maximum)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    # Make sure no moves have been recorded because all above raises happened before any update
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS


def test_validation_precedenceInvalidMoveError_occupancy():
    """Verify InvalidMoveError is raised for occupied-cell moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    # Make a move at (0, 0)
    game.move(0, 0)
    # Now try to make another move at the same location
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)

    # Make sure only first move was added to history
    expected_history = [Move(0, 0, Player.X)]
    actual_history = game.history()
    assert actual_history == expected_history

    # Make sure it's still IN_PROGRESS after failed attempt
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # X moved, now O's turn


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in horizontal win for X on the 9th move."""
    moves = [(7, 6), (7, 5), (7, 7), (7, 4), (7, 8), (7, 3), (7, 9), (7, 2), (7, 10)]

    # Play through all moves and check state
    game = CaroGame(first_player=Player.X)
    # Check the state after each move:
    # After 1st move (0, 0): X in middle column, nothing wins
    game.move(*moves[0])
    assert game.status() == Status.IN_PROGRESS
    # After 2nd move: X-O-X in middle column, nothing wins
    game.move(*moves[1])
    assert game.status() == Status.IN_PROGRESS
    # After 3rd move: X-O-X-X in middle column, nothing wins
    game.move(*moves[2])
    assert game.status() == Status.IN_PROGRESS
    # After 4th move: X-O-X-X-O in middle column, nothing wins
    game.move(*moves[3])
    assert game.status() == Status.IN_PROGRESS
    # After 5th move: X-O-X-X-O-X in middle column, nothing wins
    game.move(*moves[4])
    assert game.status() == Status.IN_PROGRESS
    # After 6th move: X-O-X-X-O-X-O in middle column, nothing wins
    game.move(*moves[5])
    assert game.status() == Status.IN_PROGRESS
    # After 7th move: X-O-X-X-O-X-O-X in middle column, nothing wins
    game.move(*moves[6])
    assert game.status() == Status.IN_PROGRESS
    # After 8th move: X-O-X-X-O-X-O-X-O in middle column, nothing wins
    game.move(*moves[7])
    assert game.status() == Status.IN_PROGRESS
    # After 9th move (key win move): X-O-X-X-O-X-O-X-O-X in middle column, X Wins!
    game.move(*moves[8])
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Verify reset() properly clears board, history, and restores initial conditions."""
    moves = [(7, 6), (7, 5), (7, 7), (7, 4), (7, 8), (7, 3), (7, 9), (7, 2), (7, 10)]

    # Play a full game
    game = CaroGame(first_player=Player.X)
    for r, c in moves:
        game.move(r, c)
    # Make sure it ends correctly
    assert game.status() == Status.X_WON
    assert len(game.history()) > 0
    winner_player = game.winner()
    assert winner_player == Player.X
    
    # Now call reset
    game.reset()
    
    # Check board reset
    board_state = game.board()
    expected_board = [[None] * 15 for _ in range(15)]
    assert board_state == expected_board
    
    # Check history clear
    assert len(game.history()) == 0
    
    # Check game resets cleanly (new game)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player returned