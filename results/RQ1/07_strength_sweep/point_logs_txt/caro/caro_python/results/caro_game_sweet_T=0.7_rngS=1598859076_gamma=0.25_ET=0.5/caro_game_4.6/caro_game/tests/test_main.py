"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make a move to end the game
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 5)
    game.move(7, 8)
    game.move(7, 4)
    game.move(7, 9)
    game.move(7, 3)
    game.move(7, 10)
    game.move(7, 2)  # This should cause X to win
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell move
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move - X wins
    game.move(7, 2)
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 5)
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Current player should be the first player
    assert game.current_player() == Player.X