"""Automated tests for the Caro game runtime and core logic."""

import sys
from typing import List

import pytest

from Main import main
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that runtime wiring works and produces expected canonical horizontal win."""
    # Capture stdout
    import io
    import contextlib

    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        main()
    
    output = f.getvalue().strip()
    
    # Should print exactly one line with the final status
    assert output == "Status: X_WON"


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a few valid moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Attempting a move when game is over should raise GameOverError
    # (Note: we don't have a way to artificially end game here except through wins/draws)
    # So we'll do a forced win condition by playing moves leading to win
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X - This should win
    
    # At this point, game should be over and any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Any further move causes GameOverError
        
    # Additionally, try an invalid move to trigger InvalidMoveError
    # Move is out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid: past board limit
    
    # Move is out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid: negative
        
    # Move is out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid: negative
        
    
def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specified canonical horizontal win sequence."""
    game = CaroGame()
    
    # List of moves corresponding to horizontal 5-in-a-row from position (7,1) to (7,5)
    # X goes first, plays positions: (7,5), (7,4), (7,3), (7,2), (7,1)
    # Total moves listed = 9. But we need a precise check, not relying on enumeration until 9th
    positions = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X
    ]
        
    # Move through only first 8 moves, expecting neither win nor draw
    for i, (row, col) in enumerate(positions[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Last move completes sequence: should win now 
    game.move(7, 1)  # X
    assert game.status() == Status.X_WON
  

def test_reset_behavior() -> None:
    """Test reset restores clean state."""
    game = CaroGame()
    
    # Play some moves, get a non-standard state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Reset the game state
    game.reset()
    
    # After reset, state should reflect initial conditions
    assert game.status() == Status.IN_PROGRESS
    
    # Current Player should be set to first player again
    assert game.current_player() == Player.X
    
    # Winner should be none
    assert game.winner() is None
    
    # Move history should be empty
    assert game.history() == []
    
    # Board should reflect empty state
    board_state = game.board()
    
    # Grid dimensionality is implied, actually just testing structure integrity:
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
    # With every position set to None in a fresh board state
    for row in board_state:
        for cell in row:
            assert cell is None