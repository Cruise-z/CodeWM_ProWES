"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical nine-move win behavior,
validation precedence, reset behavior, and error handling of the Caro game
through protocol-level tests that are headless and deterministic.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Should be O's turn but game is over
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that validation precedence is strictly enforced:
    GameOverError before any other validation, InvalidMoveError for out-of-bounds/occupied.
    """
    game = CaroGame()
    
    # First make a valid move to get into IN_PROGRESS state
    game.move(7, 7)
    
    # GameOverError should be raised immediately if we try to play after game ends
    # We'll simulate this by manually ending the game
    game._status = Status.X_WON
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Reset game and test invalid moves
    game.reset()
    game.move(7, 7)  # Valid move
    
    # Try to play out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Out of bounds col
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first 8 moves without win
    moves = [
        (7, 0),  # X first
        (6, 0),  # O second
        (7, 1),  # X third
        (6, 1),  # O fourth
        (7, 2),  # X fifth
        (6, 2),  # O sixth
        (7, 3),  # X seventh
        (6, 3),  # O eighth
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # The ninth move should result in a win
    game.move(7, 4)  # X ninth - wins horizontally
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.O)
    
    # Make several moves to change the game state
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify the game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # O played first, so X is next
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset restored initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be first player again
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]