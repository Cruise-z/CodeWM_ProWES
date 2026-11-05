"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest
from typing import List
from . import Main
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_main_run_demo_winning_sequence() -> None:
    """Test that running the demo results in a win for player X after exactly nine moves."""
    final_game = Main.run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9


def test_main_prints_single_line() -> None:
    """Test that running the demo prints exactly one line."""
    import io
    import sys

    captured_output = io.StringIO()
    sys.stdout = captured_output
    
    try:
        Main.run_demo()
    finally:
        sys.stdout = sys.__stdout__  # Restore original stdout

    output_lines = captured_output.getvalue().strip().split('\n')
    assert len(output_lines) == 1
    assert "Status: X_WON" in output_lines[0]


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on a completed game."""
    game = CaroGame(first_player=Player.X)
    
    # Play until completion (X wins)
    moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)
    ]
    for r, c in moves:
        game.move(r, c)
    
    assert game.status() == Status.X_WON

    # Trying to move should raise GameOverError regardless of position
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""  
    game = CaroGame(first_player=Player.X)
    
    # Try moving out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # 15 is out-of-bounds for 15x15
    
    # Verify state unchanged (still IN_PROGRESS, empty history)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test InvalidMoveError is raised for attempting move on occupied cell."""
    game = CaroGame(first_player=Player.X)
    
    # Play a move
    game.move(0, 0)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify state unchanged (still IN_PROGRESS, one move in history)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win_on_ninth() -> None:
    """Test canonical sequence results in no win before ninth move, then immediate X win."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves
    first_eight_moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3)
    ]
    for r, c in first_eight_moves:
        game.move(r, c)
    
    assert game.status() == Status.IN_PROGRESS  # Not a win before ninth move
    
    # Play 9th and final move that wins
    game.move(7, 4)
    
    assert game.status() == Status.X_WON


def test_game_reset_clears_all_state() -> None:
    """Test reset correctly restores the entire game state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    first_moves = [
        (7, 0), (6, 0)
    ]
    for r, c in first_moves:
        game.move(r, c)
    
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # After player X, it should be O
    
    # Call Reset
    game.reset()

    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Back to first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]