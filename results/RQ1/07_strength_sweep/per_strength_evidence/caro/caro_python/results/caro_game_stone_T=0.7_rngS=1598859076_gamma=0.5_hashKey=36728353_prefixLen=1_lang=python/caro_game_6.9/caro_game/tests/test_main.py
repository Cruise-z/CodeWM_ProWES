"""Tests for the Caro game demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs and results in an X win after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    # Complete the game with a win
    moves_to_win = [
        (7, 3), (7, 7), (7, 4), (7, 2), (7, 5),
        (7, 1), (7, 6), (7, 0), (7, 8)
    ]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_moves() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Test out of bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test occupied position
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify the board and state haven't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].row == 7
    assert game.history()[0].col == 7
    assert game.history()[0].player == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win case where X wins on move 9."""    
    game = CaroGame()
    
    moves = [
        (7, 3), (7, 7), (7, 4), (7, 2), (7, 5),
        (7, 1), (7, 6), (7, 0), (7, 8)
    ]
    
    for i, (row, col) in enumerate(moves, 1):
        game.move(row, col)
        if i < 9:
            # Not won yet
            assert game.status() == Status.IN_PROGRESS
        else:
            # Won on 9th move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test the reset method correctly restores initial state."""
    original_game = CaroGame()
    moves = [
        (7, 3), (7, 7), (7, 4), (7, 2), (7, 5),
        (7, 1), (7, 6), (7, 0), (7, 8)
    ]
    for row, col in moves:
        original_game.move(row, col)
    
    # Reset should clear the board and state
    original_game.reset()

    # Verify cleared state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X
    
    # Verify the board is cleared
    board = original_game.board()
    for row in board:
        for cell in row:
            assert cell is None