"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and ends with X_WON."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validations."""
    game = run_demo()  # This should end with X_WON
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Should fail because game is over


def test_validation_precedence_invalid_move_error_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col


def test_validation_precedence_invalid_move_error_occupied():
    """Test that InvalidMoveError is raised for occupied cells on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - no win expected
    moves = [
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in win for X
    game.move(7, 8)  # X - This should create a horizontal win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = run_demo()  # Start with a completed game
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that game state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored