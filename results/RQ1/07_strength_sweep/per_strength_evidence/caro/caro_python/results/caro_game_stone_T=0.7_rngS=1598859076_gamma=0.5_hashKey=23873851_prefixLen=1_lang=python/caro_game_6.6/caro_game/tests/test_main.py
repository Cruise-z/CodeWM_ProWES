"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that run_demo properly constructs and executes the canonical sequence."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # After 9 moves, O should be next
    assert final_game.winner() == Player.X  # X wins after 9 moves
    assert final_game.board() is not None  # Board state exists


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on completed games."""
    game = run_demo()  # This should result in X winning after 9 moves
    assert game.status() == Status.X_WON

    # Trying to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied cells in IN_PROGRESS state."""
    game = CaroGame(first_player=Player.X)
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Occupied cell should raise InvalidMoveError
    game.move(0, 0)  # This should work
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should fail


def test_canonical_nine_move_win() -> None:
    """Test canonical sequence results in a win exactly at move 9."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, should not result in a win
    for i in range(8):
        game.move(7, i)
        assert game.status() == Status.IN_PROGRESS

    # Play 9th move, should result in a win
    game.move(7, 8)
    
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X
    

def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O

    # Call reset
    game.reset()

    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Verify we can play again
    game.move(2, 2)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS