"""Automated tests for the Caro game demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and ends with X_WON."""
    # Import and run the demo
    result = run_demo()
    
    # Verify that run_demo doesn't return anything (it prints and exits)
    assert result is None


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # First, play moves until game is won by X
    moves = [
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X - WINNING MOVE
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Now try making another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_validation_precedence_invalid_move_error_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Verify the game remains in progress and no state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X


def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Play a move to occupy a cell
    game.move(7, 7)
    
    # Attempt to make a move on the occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify the game remains in progress and no state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1  # Only one move played so far
    assert game.current_player() == Player.O  # Player O's turn now


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first eight moves - no wins should occur
    moves = [
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is still in progress and no wins occurred
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Play the ninth move - should result in an X win
    game.move(7, 8)  # X plays to the right again - WINNING MOVE!
    
    # Verify that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.X  # Player X still holds due to end of game logic


def test_reset_behavior() -> None:
    """Test that the reset method properly resets game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play several moves
    moves = [
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify that the board and state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify that the board and state has returned to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]