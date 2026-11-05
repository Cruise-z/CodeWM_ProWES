"""Automated tests verifying the canonical nine-move demo and core game behaviors."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Should be O's turn, but game ended


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before other validations when game is ended."""
    game = run_demo()  # Creates game ending in X_WIN
    
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out of bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 7)  # Valid move
    assert game.status() == Status.IN_PROGRESS
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical move sequence results in X win exactly on the ninth move."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Play first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate([
        (7, 0),  # Move 1: X
        (7, 1),  # Move 2: O
        (7, 2),  # Move 3: X
        (7, 3),  # Move 4: O
        (7, 4),  # Move 5: X
        (7, 5),  # Move 6: O
        (7, 6),  # Move 7: X
        (7, 7),  # Move 8: O
        # Move 9 will be done below
    ]):
        game.move(row, col)
        # All except last should keep game IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert game.current_player() == Player.X  # Should alternate to X again
    
    # Final move: (7, 8) by X - this should result in X win 
    game.move(7, 8) 
    assert game.status() == Status.X_WON  # Should now be WON 
    assert game.winner() == Player.X
    assert game.current_player() == Player.O  # Current should be next (O), but the game over


def test_reset_behavior_restores_clean_state() -> None:
    """Ensure reset cleans board, history, and restores game to initial state.""" 
    game = run_demo()  # Start and complete a game to get it in non-default state
    
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.history() == []  # History should be cleared
    
    board = game.board()
    assert all(cell is None for row in board for cell in row)
    assert len(board) == 15  # Size preserved
    assert all(len(row) == 15 for row in board)  # All rows correct width