"""Automated tests verifying the Caro game implementation and runtime demo."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends with a win
    moves = [(7, 3), (7, 2), (7, 4), (7, 1), (7, 5), (7, 0), (7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Try to make another move after game end
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try moving out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try moving to occupied cell
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell again


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win pattern."""
    game = CaroGame(first_player=Player.X)

    # Execute moves up to eight (no win expected)
    moves_before_win = [(7, 3), (7, 2), (7, 4), (7, 1), (7, 5), (7, 0), (7, 6), (7, 7)]
    for row, col in moves_before_win:
        game.move(row, col)
        # Check game remains in progress
        assert game.status() == Status.IN_PROGRESS

    # Play ninth move that results in a win
    game.move(7, 8)  # This should result in X win
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)

    # Play some moves
    moves = [(7, 3), (7, 2), (7, 4), (7, 1)]
    for row, col in moves:
        game.move(row, col)

    # Verify board is not empty and history is populated
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS

    # Reset game
    game.reset()

    # Check reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X

    # Board should be completely empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)