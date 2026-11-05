"""Automated tests for the Caro game implementation, validating core behaviors and runtime wiring."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final game state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This leaves game in X_WON state
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to move on occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # Moves 1-8: No win
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9: X wins
    game.move(7, 4)  # X places at (7, 4) - wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves and create a non-initial state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state restoration
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]