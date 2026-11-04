"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any, cast

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import Main and caro; construct and run demo; assert final status."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the game state after demo
    assert isinstance(final_game, CaroGame)
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # First make a few moves to get into progress
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    
    # Now try to make a move when game is already over (should fail with GameOverError)
    # But we have to manually set the status to something other than IN_PROGRESS to trigger this
    # We don't want to call public API to set status directly since it's not exposed
    # So we will just make sure the current player wins and it's over.
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)  # Win for X
    
    # Now try making another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_validation_precedence_invalid_moves() -> None:
    """Test validation precedence: InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Test move out of bounds (negative coordinate)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test move on already occupied cell
    game.move(7, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Try placing again on same spot
    
    # Test move with invalid column
    with pytest.raises(InvalidMoveError):
        game.move(7, 16)  # Beyond board edge


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""    
    # Start fresh
    game = CaroGame(first_player=Player.X)
    
    # These moves form a horizontal line for X: (7,0) through (7,4)
    moves = [
        (7, 0),  # X plays first
        (6, 0),  # O responds
        (7, 1),  # X plays
        (6, 1),  # O responds
        (7, 2),  # X plays
        (6, 2),  # O responds
        (7, 3),  # X plays
        (6, 3),  # O responds
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After eight moves, there shouldn't be a winner yet
        assert game.status() == Status.IN_PROGRESS
    
    # Now make the ninth move which should win for X
    game.move(7, 4)  # Completes 5 in a row horizontally for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to make some changes
    moves = [
        (7, 0),
        (6, 0),
        (7, 1),
        (6, 1),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have history and non-empty board
    assert len(game.history()) > 0
    assert game.status() == Status.IN_PROGRESS
    
    # Reset
    game.reset()
    
    # After reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None