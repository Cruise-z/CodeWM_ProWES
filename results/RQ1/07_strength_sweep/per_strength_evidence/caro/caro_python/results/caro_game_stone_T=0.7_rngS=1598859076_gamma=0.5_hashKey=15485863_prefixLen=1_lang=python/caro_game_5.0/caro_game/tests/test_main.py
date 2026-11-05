"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime entrypoint runs correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Should be O's turn, but game ended
    assert game.winner() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before other validations when game is ended."""
    game = run_demo()  # Should end with X_WIN
    assert game.status() == Status.X_WON

    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col

    # Make a valid move to get to IN_PROGRESS
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    
    # Now try invalid move again - must still raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Still invalid even with state changes
        game.move(7, 7)  # Already occupied
        assert game.status() == Status.IN_PROGRESS  # Should still be IN_PROGRESS
        assert len(game.history()) == 1  # History should not have changed


def test_canonical_nine_move_horizontal_win() -> None:
    """Ensure wins occur only on the ninth move in the canonical sequence."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Play first 8 moves - none should result in victory
    for i, (row, col) in enumerate(((7, 7), (7, 6), (7, 8), (7, 5),
                                     (7, 9), (7, 4), (7, 10), (7, 3))):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"After {i+1} moves, game should be in progress"
        assert game.winner() is None, f"After {i+1} moves, winner should be None"
        
    # Make the ninth move - this should result in X_WIN
    game.move(7, 11)  # The final move that creates a horizontal win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.O  # Current should be the other player


def test_reset_behavior_restores_initial_state() -> None:
    """Ensure calling reset brings the game back to pristine state."""
    game = run_demo()  # Start with canonical moves leading to win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.O
    assert len(game.history()) == 9
    
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]