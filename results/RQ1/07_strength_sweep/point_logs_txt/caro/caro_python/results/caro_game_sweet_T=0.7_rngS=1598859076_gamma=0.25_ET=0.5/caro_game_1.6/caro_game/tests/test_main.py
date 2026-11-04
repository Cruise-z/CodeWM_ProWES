"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py's run_demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(0, 0)  # Make a move to occupy (0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # The first 8 moves should not result in a win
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
        # After each of these moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # The ninth move should result in a win for X
    game.move(7, 1)  # X - completes horizontal line of 5
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play some moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is restored to first player
    assert game.current_player() == Player.O