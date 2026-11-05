"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_run_demo_returns_ended_game_with_x_win():
    """Test that the demo run produces a game ending in X win."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error_before_other_checks():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    # End the game
    game.move(7, 3)  # O move
    game.move(7, 4)  # X move
    game.move(7, 5)  # O move
    game.move(7, 6)  # X move
    game.move(7, 7)  # O move
    game.move(7, 8)  # X move
    game.move(7, 9)  # O move
    game.move(7, 10)  # X move
    game.move(7, 11)  # O move - wins vertically
    assert game.status() != Status.IN_PROGRESS  # Game should be over

    # Try to make another move, which should raise GameOverError regardless of position
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_for_bounds():
    """Test that InvalidMoveError is properly raised for out-of-bounds moves."""
    game = CaroGame()
    assert game.status() == Status.IN_PROGRESS  # Game must be in progress

    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col


def test_validation_precedence_invalid_move_error_for_occupied():
    """Test that InvalidMoveError is properly raised for occupied cell."""
    game = CaroGame()
    assert game.status() == Status.IN_PROGRESS  # Game must be in progress

    # Occupy a cell
    game.move(7, 7)  # Valid first move
    assert game.current_player() == Player.O

    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the canonical nine-move horizontal X win sequence."""
    game = CaroGame(size=15, first_player=Player.X)

    # Play until the eighth move
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        # 9th move: (7, 11) - X should win horizontally
    ]

    # Apply first eight moves and check status remains in progress
    for i, (row, col) in enumerate(moves[:-1]):  # Skip last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        expected_current_player = Player.O if i % 2 else Player.X
        assert game.current_player() == expected_current_player
        expected_history_length = i + 1
        assert len(game.history()) == expected_history_length

    # Now make the winning move
    game.move(7, 11)  # This should win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Final check to ensure the history is correctly populated
    expected_history_length = 9
    assert len(game.history()) == expected_history_length
    assert game.history()[8].row == 7
    assert game.history()[8].col == 11
    assert game.history()[8].player == Player.X


def test_reset_behavior_restores_clean_initial_state():
    """Test that reset correctly reinitializes the game to a clean state."""
    game = CaroGame(size=15, first_player=Player.X)

    # Play a few moves first
    game.move(7, 3)  # X
    game.move(7, 4)  # O

    # Verify initial setup is not the same anymore
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.X

    # Now reset
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None

    # Ensure the underlying board structure is clean
    board_snapshot = game.board()
    assert board_snapshot
    assert len(board_snapshot) == 15
    assert len(board_snapshot[0]) == 15
    assert all(all(cell is None for cell in row) for row in board_snapshot)

    # Play a couple more moves after reset
    game.move(7, 3)  # Should work again
    game.move(7, 4)  # Should work again
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS