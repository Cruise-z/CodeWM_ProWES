"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine,
including runtime wiring, validation precedence, canonical win conditions,
and reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify the final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to reach a win state
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Verify the game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Play a valid move
    game.move(7, 0)
    
    # Try to play on the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
    
    # Verify the game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only the first move should be in history


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move horizontal X win happens exactly on the 9th move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win before the 9th move
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Play 9th move - this should result in a win for X
    game.move(7, 8)
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the game state
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we have a winner
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify the reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None