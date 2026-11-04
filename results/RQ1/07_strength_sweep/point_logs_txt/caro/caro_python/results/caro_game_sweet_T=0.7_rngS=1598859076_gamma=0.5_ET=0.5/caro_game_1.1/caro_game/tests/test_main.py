"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    # Play until game ends
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 8)
    game.move(7, 5)
    game.move(7, 9)
    game.move(7, 4)
    game.move(7, 10)
    game.move(7, 3)
    game.move(7, 11)  # This should cause X to win

    # Verify game is over
    assert game.status() == Status.X_WON

    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)

    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move on occupied cell


def test_canonical_nine_move_win():
    """Test that the canonical nine-move sequence results in a horizontal X win on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)

    # Play first eight moves without win
    moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
    ]

    for row, col in moves:
        game.move(row, col)
        # Ensure game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS

    # Play ninth move which should result in a win
    game.move(7, 11)  # X wins

    # Verify win condition
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)

    # Play some moves
    game.move(7, 7)
    game.move(7, 6)

    # Reset the game
    game.reset()

    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None

    # Verify history is cleared
    assert game.history() == []

    # Verify winner is None
    assert game.winner() is None

    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS

    # Verify current player is first player
    assert game.current_player() == Player.X