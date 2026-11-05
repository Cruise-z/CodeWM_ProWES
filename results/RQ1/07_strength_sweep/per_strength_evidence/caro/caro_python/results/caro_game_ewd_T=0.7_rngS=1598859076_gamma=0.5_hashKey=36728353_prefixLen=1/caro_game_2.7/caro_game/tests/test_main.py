"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and returns a terminal game with X win."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    # Play moves until game is won
    moves = [
        (7, 6),
        (7, 7),
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),
        (7, 3),
        (7, 10),
        (7, 2),
    ]
    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.X_WON
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    # Attempting to move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame()
    # Occupy a cell
    game.move(7, 7)
    # Attempting to move to the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - should win here
    ]

    # Play first 8 moves, check no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None

    # Play the 9th move which should result in a win
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6),
        (7, 7),
        (7, 5),
        (7, 8),
        (7, 4),
        (7, 9),
        (7, 3),
        (7, 10),
        (7, 2),
    ]
    for row, col in moves:
        game.move(row, col)
    # Verify game is in terminal state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

    # Reset the game
    game.reset()

    # Verify the board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None

    # Verify history is cleared
    assert len(game.history()) == 0

    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS

    # Verify winner is None
    assert game.winner() is None

    # Verify current player is first player
    assert game.current_player() == Player.X

    # Verify the board is full of None values
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None