"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final state is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(0, 0)  # Make first move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves without winning
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move that should result in a win for X
    game.move(7, 11)  # X - Completes horizontal win
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a demo game
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be the first player
    assert game.current_player() == Player.X