"""Protocol-level tests for the Caro game demo and core functionality."""

import sys
from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution."""
    # Capture stdout
    import io
    from contextlib import redirect_stdout
    
    f = io.StringIO()
    with redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()
    
    # Verify single print output
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # First, win the game
    moves_to_win = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)
    ]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should be won now
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_moves_during_game() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied position
    game.move(7, 7)  # First move OK
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same position, should fail


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact sequence leading to X win on ninth move
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
        (6, 6), (6, 7), (6, 8), (6, 9)
    ]
    
    # Verify no win before ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All but last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Should be in progress after move {i+1}"
        
    # Ninth move triggers win
    game.move(6, 9)  # Last move
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play a few moves
    moves = [(7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have history and non-empty board
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset
    game.reset()
    
    # Verify clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    board = game.board()
    assert all(cell is None for row in board for cell in row)