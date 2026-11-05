"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify current player is still Player.X (since game is over)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Create a game and finish it
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 6)  # X
    game.move(7, 9)  # O
    game.move(7, 5)  # X
    game.move(7, 10) # O
    game.move(7, 4)  # X
    game.move(7, 11) # O
    game.move(7, 3)  # X - wins
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS games."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move outside the board - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move outside the board - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    game.move(7, 7)  # X makes a move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place on same cell
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical sequence that leads to X winning horizontally on the 9th move."""
    # Create game exactly as run_demo does
    game = CaroGame(first_player=Player.X)
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Apply moves one by one to trace the sequence
    # Move 1: X at (7, 7)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1
    
    # Move 2: O at (7, 8)
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 2
    
    # Move 3: X at (7, 6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Move 4: O at (7, 9)
    game.move(7, 9)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 4
    
    # Move 5: X at (7, 5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 5
    
    # Move 6: O at (7, 10)
    game.move(7, 10)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 6
    
    # Move 7: X at (7, 4)
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 7
    
    # Move 8: O at (7, 11)
    game.move(7, 11)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 8
    
    # Move 9: X at (7, 3) - this should result in X winning
    game.move(7, 3)
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X  # Still X since game is over
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset() restores the game to its initial state."""
    # Start a game and play some moves
    game = CaroGame(first_player=Player.X)
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 6)  # X
    
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should be first player
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O