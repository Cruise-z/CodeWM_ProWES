"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X winning
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Creating a new game and making a move that would be invalid
    new_game = CaroGame()
    # Make a valid move first
    new_game.move(0, 0)
    # Then try to make another move out of bounds (should raise InvalidMoveError, not GameOverError)
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)

    # Try to make a move on an occupied cell (should raise InvalidMoveError, not GameOverError)
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in X winning on the ninth move."""
    # Test the exact scenario described in the requirements
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify that no win occurred on the 8th move
    # Recreate the game step by step until 8th move
    test_game = CaroGame(first_player=Player.X)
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
        test_game.move(row, col)
    # At this point, should still be in progress
    assert test_game.status() == Status.IN_PROGRESS
    
    # Now play the 9th move, which should result in a win
    test_game.move(7, 2)  # X
    assert test_game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the game reset method properly resets to initial state."""
    game = run_demo()
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is empty
    assert len(game.history()) == 0
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is the first player
    assert game.current_player() == Player.X
    
    # Check that we can make a new move
    game.move(0, 0)
    assert game.board()[0][0] == Player.X