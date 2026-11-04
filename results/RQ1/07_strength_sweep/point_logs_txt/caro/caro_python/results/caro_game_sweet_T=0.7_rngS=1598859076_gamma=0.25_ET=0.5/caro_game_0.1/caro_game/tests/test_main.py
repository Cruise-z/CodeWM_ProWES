"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Player O's turn would be next, but game ended
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Valid position but let's make it occupied
        new_game.move(0, 0)  # Trying to occupy same cell again


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame()
    
    # Play the first 8 moves (no win yet)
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
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in a win for X
    game.move(7, 11)  # X - should win here
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    # Start with a demo game
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # Verify state is reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.X  # First player
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    
    # Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_error_types():
    """Test that the correct error types are raised for various conditions."""
    game = CaroGame()
    
    # Test InvalidMoveError for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds
    
    # Test InvalidMoveError for occupied cell
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on occupied cell
    
    # Test GameOverError after game ends
    # Complete a game to get it into a finished state
    while game.status() == Status.IN_PROGRESS:
        try:
            # Make a valid move until game ends
            # We'll just pick an arbitrary valid move
            game.move(1, 1)
        except InvalidMoveError:
            # If we hit an occupied cell, try another
            continue
            
    # Now any further moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 2)