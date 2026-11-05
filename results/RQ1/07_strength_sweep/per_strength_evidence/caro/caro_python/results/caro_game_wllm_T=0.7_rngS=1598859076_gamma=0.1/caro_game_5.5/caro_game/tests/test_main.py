"""Automated tests for the Caro game runtime and core logic."""

import sys
from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that runtime wiring works and canonical sequence leads to X_WIN."""
    # Capture stdout to verify single print
    import io
    import contextlib
    
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    
    output = f.getvalue().strip()
    
    # Should print exactly one line with Status: X_WON
    assert output == "Status: X_WON"


def test_validation_precedence() -> None:
    """Test that validation errors occur in correct precedence."""
    game = CaroGame()
    
    # First, try to make a move on a non-empty cell (should raise InvalidMoveError)
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Then, try an out-of-bounds move (should still raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)
    
    # Finally, try an invalid move on an already finished game (Should raise GameOverError)
    # By putting O in a non-winning position that finishes the game.
    game2 = CaroGame()
    
    # Fill the board except for the last move to trigger a draw.
    positions = [(i, j) for i in range(15) for j in range(15) if not (i == 7 and j == 7)]
    positions = positions[:224]  # Leaving last open position to trigger draw.
    player = Player.X
    for row, col in positions:
        game2.move(row, col)
        player = Player.O if player == Player.X else Player.X
    
    # At this state we are just about to trigger a draw.
    # Try and perform another move to trigger GameOverError
    with pytest.raises(GameOverError):
        game2.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical horizontal 9 move sequence correctly ends on 9th move."""
    game = CaroGame()
    
    # Sequence taken from Main.py to match specification
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Move through until step 8: should end in IN_PROGRESS 
    for row, col in moves[:8]:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Step 9 should end in a win for X
    game.move(moves[8][0], moves[8][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean state ready for next game."""
    game = CaroGame()
    
    # Move through several turns
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    
    # Store expected initial state
    expected_history = [
        (7, 7, Player.X),
        (6, 7, Player.O),
        (7, 8, Player.X)
    ]
    
    # Reset the game
    game.reset()
    
    # Everything should now be equal to fresh start.
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be fully blank again
    board_state = game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None