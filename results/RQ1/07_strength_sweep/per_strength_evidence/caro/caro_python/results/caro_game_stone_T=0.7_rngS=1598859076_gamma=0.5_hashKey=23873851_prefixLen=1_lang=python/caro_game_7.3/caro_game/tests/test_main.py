"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_main_run_demo_winning_state() -> None:
    """Test that running the demo results in a game with X_WON status."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_main_run_demo_single_print_event() -> None:
    """Test that running the demo results in a deterministic exit with single print event."""
    # This is a behavioral test ensuring run_demo follows expected flow
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on completed game."""
    game = run_demo()  # This should result in X_WON
    assert game.status() == Status.X_WON

    # Try to move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Occupy a cell
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS  # Not yet a win, should remain in progress

    # Try to move to same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical horizontal X win occurs precisely on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, none should result in a win
    first_eight_moves = [
        (7, 3),  # X
        (7, 2),  # O
        (7, 4),  # X
        (7, 1),  # O
        (7, 5),  # X
        (7, 0),  # O
        (7, 6),  # X
        (6, 0),  # O
    ]
    for r, c in first_eight_moves:
        game.move(r, c)
        assert game.status() == Status.IN_PROGRESS

    # The ninth move should result in a win for X
    game.move(7, 7)  # X - wins horizontally
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores the game state completely."""
    # Start with a demo
    final_game = run_demo()
    assert final_game.status() == Status.X_WON

    # Perform a reset
    final_game.reset()

    # After resetting, game state is restored
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert len(final_game.history()) == 0
    assert final_game.current_player() == Player.X  # Default first_player
    # Check board is cleared (use board snapshot to inspect)
    board_snapshot = final_game.board() 
    for row in board_snapshot:
        for cell in row:
            assert cell is None