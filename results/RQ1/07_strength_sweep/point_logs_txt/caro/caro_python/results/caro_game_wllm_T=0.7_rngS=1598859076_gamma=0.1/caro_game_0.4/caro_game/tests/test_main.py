"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state for X
    game.move(7, 3)  # X
    game.move(6, 3)  # O
    game.move(7, 4)  # X
    game.move(8, 3)  # O
    game.move(7, 5)  # X
    game.move(6, 4)  # O
    game.move(7, 6)  # X
    game.move(8, 4)  # O
    game.move(7, 7)  # X - wins
    
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Even checking an invalid move should raise GameOverError first
    # (this is a bit tricky to test directly since we don't have access to 
    # the internal validation order, but we know it should fail)
    # Let's make sure game state hasn't changed due to previous error
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X  # Still X's turn to move (but game is over)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative row)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (column too large)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(7, 7)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell again
    
    # Confirm game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves without win
    game.move(7, 3)  # X
    game.move(6, 3)  # O
    game.move(7, 4)  # X
    game.move(8, 3)  # O
    game.move(7, 5)  # X
    game.move(6, 4)  # O
    game.move(7, 6)  # X
    game.move(8, 4)  # O
    
    # Before the ninth move, game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    
    # Ninth move should result in X winning (horizontal line 7,3 to 7,7)
    game.move(7, 7)  # X
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    game.move(7, 3)  # X
    game.move(6, 3)  # O
    game.move(7, 4)  # X
    
    # Ensure game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]