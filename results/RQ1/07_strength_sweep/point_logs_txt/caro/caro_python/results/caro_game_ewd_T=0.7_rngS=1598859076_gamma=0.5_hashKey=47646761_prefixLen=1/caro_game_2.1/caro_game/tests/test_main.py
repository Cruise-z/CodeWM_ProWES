"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py correctly wires up the canonical demo."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # First, make a few moves to get into progress
    game.move(7, 0)
    game.move(7, 1)
    
    # Now try to move when game is over (should raise GameOverError even if position is valid)
    game.move(7, 2)  # This should cause win condition, thus end game
    
    # After game ended, trying to move again should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 3)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    
    # Try to move to same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the exact sequence from Main.py
    # X places stones horizontally: (7,0) to (7,4)
    for col in range(5):
        game.move(7, col)
    
    # At this point, no win should happen
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # O places stones horizontally: (7,5) to (7,6)
    for col in range(5, 7):
        game.move(7, col)
    
    # Still no win
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # X places stones horizontally: (7,7) to (7,8)
    for col in range(7, 9):
        game.move(7, col)
    
    # This should result in an X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset puts game back to initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 0)
    game.move(7, 1)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None