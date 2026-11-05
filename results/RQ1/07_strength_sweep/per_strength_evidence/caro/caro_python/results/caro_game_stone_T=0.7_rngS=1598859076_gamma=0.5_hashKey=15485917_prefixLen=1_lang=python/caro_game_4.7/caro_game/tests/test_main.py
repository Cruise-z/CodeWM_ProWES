"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo runs correctly and ends with X_WON."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn if game ended
    assert len(game.history()) == 9


def test_validation_precedenceGameOverError_before_other_checks():
    """Test GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_InvalidMoveError_out_of_bounds():
    """Test InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds


def test_validation_precedence_InvalidMoveError_occupied():
    """Test InvalidMoveError is raised for occupied cell moves on IN_PROGRESS game."""
    game = CaroGame()
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical moves result in a win on the ninth move."""
    game = CaroGame()
    
    # Play first 8 moves without a win
    moves = [
        (7, 0),  # Player X
        (7, 1),  # Player O
        (7, 2),  # Player X
        (7, 3),  # Player O
        (7, 4),  # Player X
        (7, 5),  # Player O
        (7, 6),  # Player X
        (7, 7),  # Player O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Ensure game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should win
    game.move(7, 8)  # Player X - wins here
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    game.move(7, 9)
    game.move(7, 5)
    game.move(7, 10)
    game.move(7, 4)
    game.move(7, 11)
    game.move(7, 3)
    game.move(7, 12)  # Now X has 5 in a row horizontally
        
    assert game.status() == Status.X_WON
    assert len(game.history()) == 10
    assert game.current_player() == Player.O
    
    game.reset()
    
    # Check everything is reset properly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Check board is completely empty
    matrix = game.board()
    for row in matrix:
        for cell in row:
            assert cell is None