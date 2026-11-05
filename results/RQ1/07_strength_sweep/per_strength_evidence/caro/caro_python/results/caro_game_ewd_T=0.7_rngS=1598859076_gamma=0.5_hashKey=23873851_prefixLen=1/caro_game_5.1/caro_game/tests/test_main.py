"""Tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()
    # The game should be in X_WON state after run_demo
    assert game.status() == Status.X_WON
    
    # Trying to move should raise GameOverError regardless of coordinates
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board edge
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board edge

    # Occupied cell should raise InvalidMoveError
    game.move(7, 7)  # Make first valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical九_move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, none should result in a win
    moves = [(7, 3), (7, 2), (7, 4), (7, 8), (7, 5), (6, 4), (7, 6), (8, 4)]
    for row, col in moves:
        game.move(row, col)
        # Verify no win after any of the first 8 moves
        assert game.status() == Status.IN_PROGRESS

    # The ninth move should result in a win
    game.move(7, 7)  # This should be the winning move
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() is not None

    # Reset the game
    game.reset()

    # Verify board is cleared
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None

    # Verify history is cleared
    assert len(game.history()) == 0

    # Verify game state is restored to defaults
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player