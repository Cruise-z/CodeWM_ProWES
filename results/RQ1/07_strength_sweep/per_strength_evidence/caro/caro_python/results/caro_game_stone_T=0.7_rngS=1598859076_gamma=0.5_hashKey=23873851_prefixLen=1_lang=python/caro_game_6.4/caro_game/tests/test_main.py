"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that run_demo properly wires up the game and produces correct result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O
    assert final_game.winner() == Player.X
    assert final_game.board()[7][0] == Player.X
    assert final_game.board()[7][4] == Player.X
    assert final_game.board()[7][8] is None


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on completed game."""
    game = run_demo()
    assert game.status() == Status.X_WON

    # Try to move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_occoupied() -> None:
    """Test InvalidMoveError is raised for occupied cell moves on IN_PROGRESS game."""    
    game = CaroGame(first_player=Player.X)
    
    # Play a move to occupy a cell
    game.move(0, 0)
    
    # Try to move to same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    assert len(game.history()) == 1
    assert game.board()[0][0] == Player.X
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_win_on_ninth() -> None:
    """Test canonical sequence results in X win exactly on ninth move."""    
    game = CaroGame(first_player=Player.X)
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS

    # Play first 8 moves - no win expected
    move_history = [
        (7, 0),  # X first
        (6, 0),  # O second
        (7, 1),  # X second
        (6, 1),  # O third
        (7, 2),  # X third
        (6, 2),  # O fourth
        (7, 3),  # X fourth
        (6, 3),  # O fifth
    ]
    for r, c in move_history:
        game.move(r, c)
        assert len(game.history()) == 1 + len(move_history) - 8
        assert game.status() == Status.IN_PROGRESS

    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS

    # Play 9th and final move - should result in X win
    final_row, final_col = 7, 4
    assert not game.board()[final_row][final_col]  # Cell should be None
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS

    # Play 9th and final move
    game.move(final_row, final_col)

    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.board()[final_row][final_col] == Player.X

  
def test_reset_behavior() -> None:
    """Test reset restores the game state completely."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X

    # Call reset
    final_game.reset()

    assert len(final_game.history()) == 0
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert final_game.current_player() == Player.X

    board_snapshot = final_game.board()
    for r in board_snapshot:
        for col in r:
            assert col is None