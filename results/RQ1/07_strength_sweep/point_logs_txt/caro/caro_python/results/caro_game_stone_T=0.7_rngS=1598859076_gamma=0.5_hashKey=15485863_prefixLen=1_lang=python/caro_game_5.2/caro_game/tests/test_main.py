"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected canonical win."""
    game: Final[CaroGame] = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify the last move in history is the winning move
    last_move: Final[Move] = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 12
    assert last_move.player == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before any other validations on finished games."""
    game: Final[CaroGame] = run_demo()  # Creates a game with X win
    # Attempting a move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    # History should be unchanged
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS games."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    # Out of bounds row
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    # Out of bounds col
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    # History should be unchanged
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on IN_PROGRESS games."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    game.move(7, 7)  # Make first move
    # Try to play on the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    # History should only have one move
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win only on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    move_sequence: Final[list[tuple[int, int]]] = [
        (7, 7), (7, 8), (7, 9), (7, 10), (7, 11),  # X horizontal attempt
        (6, 7), (8, 7),  # O blocking attempts
        (7, 6), (7, 12)   # X continuation
    ]
    move_index: int = 0
    # Play first 8 moves
    for row, col in move_sequence[:8]:
        game.move(row, col)
        # Should not have a winner before the ninth move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == move_index + 1
        move_index += 1
    
    # Make the ninth and final move
    game.move(7, 12)  # Should cause X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior_restores_clean_state() -> None:
    """Test that reset brings the game back to an initial clean state."""
    game: Final[CaroGame] = run_demo()  # Get a game with X win
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    # History should be cleared
    assert len(game.history()) == 0
    # Should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    # Should have no winner
    assert game.winner() is None
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    # Board size should be default (15)
    assert len(board_snapshot) == 15
    assert len(board_snapshot[0]) == 15