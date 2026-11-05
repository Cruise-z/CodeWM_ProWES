"""Automated tests for the Caro game runtime and core logic."""

import sys
from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that runtime wiring works correctly: import and run demo successfully."""
    # Capture stdout to check final status
    import io
    import contextlib

    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()
    
    # Should print exactly one line with Status: X_WON
    assert output == "Status: X_WON"


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Make moves to trigger a win
    moves_to_win = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - win
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # At this point, game should be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Move outside board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Move on occupied cell should raise InvalidMoveError
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move sequence that leads to horizontal X win."""
    game = CaroGame()
    
    # Move positions: (row, col) forming a horizontal line
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - This move completes a line of 5 X's horizontally
    ]
    
    # None of the first 8 moves should result in a win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Last move should win
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean state."""
    game = CaroGame()
    
    # Perform some moves
    moves_to_win = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Reset should clear board state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Reset board should be fully empty and have correct size
    board_state = game.board()
    
    # Check that board is completely empty and sized correctly
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Reset player should be set to first player
    assert game.current_player() == Player.X