"""Automated tests for the Caro game implementation.

This module verifies the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    # Complete a win
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 4)
    game.move(7, 7)
    game.move(7, 3)
    game.move(7, 8)
    game.move(7, 2)
    game.move(7, 9)
    game.move(7, 1)  # X wins
    assert game.status() == Status.X_WON

    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    game = CaroGame()
    # Occupy a cell
    game.move(7, 7)
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to a win on the 9th move
    moves = [
        (7, 5),  # X first
        (7, 6),  # O second
        (7, 4),  # X third
        (7, 7),  # O fourth
        (7, 3),  # X fifth
        (7, 8),  # O sixth
        (7, 2),  # X seventh
        (7, 9),  # O eighth
        (7, 1),  # X ninth - creates horizontal line of 5, X wins
    ]
    
    # Play moves 1-8, verify no win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
        
    # Play the 9th move that causes win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the last move in history is correct
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 1
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 4)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None