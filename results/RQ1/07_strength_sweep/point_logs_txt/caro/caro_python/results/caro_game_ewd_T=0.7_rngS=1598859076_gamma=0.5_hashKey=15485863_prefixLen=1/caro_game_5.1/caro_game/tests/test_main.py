"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify that the last move in history is the winning one
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before other validations on finished games."""
    game = run_demo()  # Creates a won game
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bound moves on IN_PROGRESS games."""
    game = CaroGame()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on IN_PROGRESS games."""
    game = CaroGame()
    game.move(7, 7)  # Make first move successfully
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to repeat move


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical moves result in X win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X
        (7, 3),  # Move 8: O
        (7, 11), # Move 9: X - WIN
    ]

    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Assert no win after first 8 moves
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # Assert win only on the ninth (last) move
        elif i == 8:
            assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the initial clean game state."""
    game = run_demo()  # Start and complete a game to get it in terminal state
    game.reset()
    
    # Board should be empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None

    # History should be cleared
    assert game.history() == []

    # Current player should be restored to first player
    assert game.current_player() == Player.X

    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS

    # Winner should be None
    assert game.winner() is None