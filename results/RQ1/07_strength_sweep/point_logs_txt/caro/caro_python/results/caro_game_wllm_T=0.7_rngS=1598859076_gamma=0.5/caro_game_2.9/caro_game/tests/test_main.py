"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # O's turn should be next, but game is over


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Trying to move after game is over


def test_validation_precedence_invalid_move_error_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS game."""
    game = CaroGame()
    # Try moving out of bounds (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    # Try moving out of bounds (beyond board size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_validation_precedence_invalid_move_error_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    # Make a move to occupy a cell
    game.move(7, 7)
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute first 8 moves without win
    moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Assert that the game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in a win
    game.move(7, 0)  # X - wins
    # Verify win
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the reset method properly restores the game to its initial state."""
    # Start a new game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves to change the game state
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    
    # Verify the game has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.X  # It's X's turn again
    
    # Reset the game
    game.reset()
    
    # Verify the reset worked
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should restore first player
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None