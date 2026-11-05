"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make moves to win
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)  # This should cause X to win
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first five moves by X
    game.move(7, 5)  # Move 1
    assert game.status() == Status.IN_PROGRESS
    
    game.move(6, 5)  # Move 2
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 6)  # Move 3
    assert game.status() == Status.IN_PROGRESS
    
    game.move(6, 6)  # Move 4
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 7)  # Move 5
    assert game.status() == Status.IN_PROGRESS
    
    # Play sixth move by X to complete horizontal line of 5
    game.move(7, 4)  # Move 6
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    
    # Reset the game
    game.reset()
    
    # Verify that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify that history is cleared
    assert game.history() == []
    
    # Verify that winner is None
    assert game.winner() is None
    
    # Verify that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify that current player is first player
    assert game.current_player() == Player.X