"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X winning
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the exact sequence from Main.py
    moves = [
        (7, 3),  # X
        (7, 0),  # O
        (7, 4),  # X
        (7, 1),  # O
        (7, 5),  # X
        (7, 2),  # O
        (7, 6),  # X
        (6, 0),  # O
        (7, 7),  # X - this completes the horizontal line of 5
    ]
    
    # Play until the 8th move, expecting no win
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move, expecting X to win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Create and play a game
    game = CaroGame()
    game.move(0, 0)  # Make a move to change state
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is restored to first player
    assert game.current_player() == Player.X
    
    # Check that the game can accept moves again
    game.move(0, 0)  # Should not raise an exception
    assert game.status() == Status.IN_PROGRESS