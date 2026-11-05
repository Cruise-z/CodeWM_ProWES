"""Test suite for the Caro game main demo and core functionality."""

import sys
from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Status as StatusType


def test_demo_runtime_wiring() -> None:
    """Test that the demo runs correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final state matches expectations
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that validation errors follow strict precedence: GameOverError before others."""
    game = CaroGame()
    
    # Play enough moves to trigger a win
    for i in range(9):
        game.move(7, i)
    
    # At this point, game should be won, so any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game for next part of test
    game.reset()
    
    # Try move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    # Reset the game for next part of test
    game.reset()
    
    # Try move to occupied cell - should raise InvalidMoveError
    game.move(7, 0)  # First legal move
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Second move to same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical horizontal win sequence: plays 8 moves, no win; ninth move causes win."""
    game = CaroGame()
    
    # Move 1 through 8: should not result in a win
    horizontal_moves: List[tuple[int, int]] = [(7, i) for i in range(9)]
    for row, col in horizontal_moves[:-1]:  # Skip last to avoid win
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9 should win
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean state."""
    game = CaroGame()
    
    # Play some moves, get to a non-initial state
    horizontal_moves: List[tuple[int, int]] = [(7, i) for i in range(3)]
    for row, col in horizontal_moves:
        game.move(row, col)
    
    # Store expected initial state
    expected_history_length = 3
    expected_size = 15
    expected_first_player = Player.X
    
    # Reset the game state
    game.reset()
    
    # Reset verifies:
    # 1. Board should now be empty
    assert game.board() == [[None for _ in range(expected_size)] for _ in range(expected_size)]
    # 2. History must be empty and winner none
    assert len(game.history()) == 0
    assert game.winner() is None
    # 3. Status and current player restored appropriately
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == expected_first_player
    
    # Reset verifies:
    # Reset the initial status
    second_game = CaroGame()
    
    # Reset the initial status
    second_game.reset()
    
    assert second_game.board() == [[None for _ in range(expected_size)] for _ in range(expected_size)]
    assert len(second_game.history()) == 0
    assert second_game.winner() is None
    assert second_game.status() == Status.IN_PROGRESS
    assert second_game.current_player() == Player.X
  

def test_demo_execution_counts() -> None:
    """Verify the demo makes exact number of moves with deterministic output."""
    import io
    import contextlib
    
    f = io.StringIO()
    
    # Call with redirect outputs
    with contextlib.redirect_stdout(f):
        try:
            run_demo()
        except SystemExit:
            # Handle case where script calls sys.exit()
            pass
    
    output = f.getvalue()
    
    # Output format validated against expectation from Main.py implementation
    assert "Status: X_WON" == output.strip()
    
# End of Test Suite