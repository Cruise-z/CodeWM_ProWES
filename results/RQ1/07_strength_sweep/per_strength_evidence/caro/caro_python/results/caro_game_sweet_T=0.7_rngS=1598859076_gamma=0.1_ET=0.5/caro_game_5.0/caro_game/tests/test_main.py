"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    # Verify the game has exactly 9 moves in history
    assert len(game.history()) == 9
    # Verify final player is X (since X started and won)
    assert game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = run_demo()  # This should end in X_WON
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell
    game.move(0, 0)  # First move valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Move sequence that leads to horizontal win on 9th move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins horizontally
    ]
    
    # Play first 8 moves, should be IN_PROGRESS
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Last move should win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should contain all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Reset the game
    game.reset()
    
    # Should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    # Board should be empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)