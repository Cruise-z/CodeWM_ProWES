"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly and returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    # Verify the last move was at (7, 0) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 0
    assert last_move.player == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    # Play until game ends (should be a win for X)
    moves = [(7, 4), (7, 5), (7, 3), (7, 6), (7, 2), (7, 7), (7, 1), (7, 8), (7, 0)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over now; trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Test out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied position (after making first move)
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # State should be unchanged (only one move)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create fresh game
    game = CaroGame()
    
    moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
        (7, 0),  # X - should create a horizontal win
    ]

    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        if i < 8:  # Not the last move yet
            # Game shouldn't be over
            assert game.status() == Status.IN_PROGRESS
        else:  # Last move creates a win
            # Game should be won by X
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Verify full history
    assert len(game.history()) == 9
    # Verify each move is recorded
    expected_moves = [
        (7, 4, Player.X),
        (7, 5, Player.O),
        (7, 3, Player.X),
        (7, 6, Player.O),
        (7, 2, Player.X),
        (7, 7, Player.O),
        (7, 1, Player.X),
        (7, 8, Player.O),
        (7, 0, Player.X),
    ]
    
    for i, (expected_row, expected_col, expected_player) in enumerate(expected_moves):
        actual_move = game.history()[i]
        assert (actual_move.row, actual_move.col, actual_move.player) == (expected_row, expected_col, expected_player)


def test_reset_behavior() -> None:
    """Test that the reset method properly resets game to initial state."""
    original_game = CaroGame(first_player=Player.O)
    
    # Play several moves
    original_game.move(7, 4)
    original_game.move(7, 5)
    
    # Reset
    original_game.reset()
    
    # State should be reset 
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.O
    assert len(original_game.history()) == 0
    # Verify the board is cleared
    board = original_game.board()
    for row in board:
        for cell in row:
            assert cell is None


def test_final_status_printed_once() -> None:
    """Test that the demo prints exactly once as required."""
    # Capture output by monkeypatching sys.stdout
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    try:
        with redirect_stdout(f):
            final_game = run_demo()
            # Just make sure the program runs through and finishes
    finally:
        output = f.getvalue()
        # Verify we've got exactly the single expected line printed with correct format
        assert output.strip() == "Status: X_WON"
        
        # Verify that the status and winner are correct on final_game too
        assert final_game.status() == Status.X_WON
        assert final_game.winner() == Player.X