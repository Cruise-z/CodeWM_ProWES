"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py correctly wires up the canonical demo."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # Make a move to start the game
    game.move(7, 7)
    
    # Now finish the game with a win
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)
    
    # Game should now be over
    assert game.status() != Status.IN_PROGRESS
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Move outside bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Move on occupied cell should raise InvalidMoveError
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves without winning
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should remain in progress through 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make winning move - 9th move completes a horizontal line for X
    game.move(7, 10)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 7)
    game.move(6, 6)
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None