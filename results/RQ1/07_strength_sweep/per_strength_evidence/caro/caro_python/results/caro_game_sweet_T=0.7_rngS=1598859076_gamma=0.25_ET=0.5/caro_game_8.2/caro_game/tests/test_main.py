"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations if game is over."""
    game = run_demo()  # This results in a completed game state
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell moves."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test occupied cell move - play a move first, then try to occupy again
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)

    # Game state should remain unchanged after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play through to the eighth move, should not produce a win yet
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Check that the game continues to be in progress during these moves
        assert game.status() == Status.IN_PROGRESS
    
    # Now test the ninth move, which should result in a win for X
    game.move(7, 1)  # X - Creates a line of 5 in a horizontal direction from (7,1) to (7,5)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    # Play through some moves, including into a win or draw state
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None