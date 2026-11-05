"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()
    
    # Game should be in X_WON state now
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for various invalid conditions."""
    game = CaroGame()
    
    # Test invalid move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test invalid move on occupied cell
    game.move(0, 0)  # Make first move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to make move on occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Sequence that creates a horizontal win for X on the ninth move
    moves = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - Creates horizontal win
    ]
    
    # Play through moves, checking intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is in progress until the last move
        if i < 8:  # Not the last move
            assert game.status() == Status.IN_PROGRESS
        else:  # Last move - should be a win
            assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the reset method properly reinitializes the game state."""
    # Create a game and play some moves
    game = CaroGame()
    game.move(0, 0)  # Make one move
    
    # Verify that the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # X went first, so it's O's turn
    
    # Reset the game
    game.reset()
    
    # Game should be reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board