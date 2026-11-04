"""Test suite for the Caro game main execution and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected terminal state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    # Note: We cannot directly assert the print output without mocking stdout,
    # but the functional behavior is verified through the returned game object.


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, play until game ends
    moves_to_end = [
        (7, 3), (6, 3),  # X, O
        (7, 4), (6, 4),  # X, O
        (7, 5), (6, 5),  # X, O
        (7, 6), (6, 6),  # X, O
        (7, 7),          # X wins
    ]
    for row, col in moves_to_end:
        game.move(row, col)
    
    # Now attempt to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col (assuming 15x15 board)
    
    # Test occupied cell
    game.move(0, 0)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to play on occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves (no win expected)
    moves = [
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
    ]
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in win for X
    game.move(7, 7)  # X completes 5 in a row
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores game to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change state
    moves = [
        (7, 3),
        (6, 3),
        (7, 4),
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state change
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.board()[7][3] == Player.X
    assert game.board()[6][3] == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Check board is empty
    for row in game.board():
        for cell in row:
            assert cell is None