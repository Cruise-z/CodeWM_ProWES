"""Automated tests for the Caro game implementation.

This module verifies the correctness of the Caro game implementation
by testing the runtime wiring, core rules, validation precedence,
canonical nine-move sequence, and reset behavior.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime wiring works correctly."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 12


def test_validation_precedence():
    """Test that validation precedence is correctly implemented."""
    game = CaroGame(first_player=Player.X)
    
    # First, make a valid move
    game.move(7, 5)
    
    # Try to make another move - should be valid
    game.move(7, 6)
    
    # Now, try to make a move when game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 7)
    
    # Reset the game
    game.reset()
    
    # Make a move to put the game in progress
    game.move(0, 0)
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make another out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 16)  # Beyond board size
    
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves 1-8: No win yet
    game.move(7, 5)  # X
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 6)  # O
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 9)  # X
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 10)  # O
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 11)  # X
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 4)  # O
    assert game.status() == Status.IN_PROGRESS
    
    # Make move 9: X wins with horizontal line
    game.move(7, 12)  # X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset behavior properly resets the game state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to change the game state
    game.move(0, 0)
    game.move(0, 1)
    game.move(0, 2)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]
    
    # Make a new move after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1
    assert game.winner() is None