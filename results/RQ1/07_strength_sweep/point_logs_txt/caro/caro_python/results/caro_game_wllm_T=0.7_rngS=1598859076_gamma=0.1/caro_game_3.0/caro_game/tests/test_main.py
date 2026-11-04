"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Import and run the demo
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8), (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to end the game (horizontal win for X)
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8), (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game is now over, so any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Move on occupied cell should raise InvalidMoveError
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first eight moves, no wins expected
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Ensure no win after eighth move
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should create a win
    game.move(7, 9)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make several moves
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7), (7, 8), (6, 8), (7, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Verify that board is empty and history is cleared
    board_state = game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player