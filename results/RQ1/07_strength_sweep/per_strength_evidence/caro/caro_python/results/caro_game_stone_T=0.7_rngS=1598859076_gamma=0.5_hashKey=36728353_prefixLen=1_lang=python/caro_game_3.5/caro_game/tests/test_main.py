"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any, cast

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    # Verify the last move was placed by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Test other validation still works on a fresh IN_PROGRESS game
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    
    # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Occupied cell
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Test each move in sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify we haven't won yet until the last move
        if i < 8:  # Not the 9th move
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:  # 9th move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Reset
    game.reset()
    
    # Verify clean initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [
        [None for _ in range(15)] for _ in range(15)
    ]


def test_no_print_in_tests() -> None:
    """Test that our test suite doesn't have accidental prints."""
    # Capture output from the demo run
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        final_game = run_demo()
        captured_output = f.getvalue()
    
    # We expect nothing printed during the demo
    # since it only prints once in Main.py at the end
    assert not captured_output
    
    # But we can still access the return value for verification
    assert final_game.status() == Status.X_WON