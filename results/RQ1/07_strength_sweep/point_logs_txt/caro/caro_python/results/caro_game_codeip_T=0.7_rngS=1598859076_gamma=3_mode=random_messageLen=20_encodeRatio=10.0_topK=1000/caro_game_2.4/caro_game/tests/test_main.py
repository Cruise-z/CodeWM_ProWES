"""Automated tests for the Caro game main demo and core functionalities.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo runs correctly and results in X_WIN."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    
    # Make enough moves to end the game (win for X)
    game.move(7, 0)  # X
    game.move(7, 1)  # O
    game.move(7, 2)  # X
    game.move(7, 3)  # O
    game.move(7, 4)  # X
    game.move(7, 5)  # O
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X - wins
    
    # Attempting to move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
        
    # Game state should remain unchanged after failed move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try moving out-of-bounds (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try moving out-of-bounds (beyond board limits)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # 15 is out of bounds for 15x15 board
        
    # Try moving to occupied cell
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play at same position


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    # Create and play a game to make it non-trivial
    game = CaroGame()
    game.move(7, 0)  # X
    game.move(7, 1)  # O
    
    # Reset the game
    game.reset()
    
    # After reset, board should be empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X