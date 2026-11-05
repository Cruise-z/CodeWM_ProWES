"""
Automated tests for the Caro game implementation.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Core behaviors: Canonical nine-move sequence, validation precedence,
  reset behavior, and error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.py executes correctly and produces expected outcome."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player X
    assert final_game.winner() == Player.X
    
    # Verify current player is still X (since X won and didn't get to play again)
    assert final_game.current_player() == Player.X


def test_validation_precedenceGameOverError_before_other_checks():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to get to a win condition
    # X at (7, 5)
    game.move(7, 5)
    # O at (7, 6)
    game.move(7, 6)
    # X at (7, 7)
    game.move(7, 7)
    # O at (7, 8)
    game.move(7, 8)
    # X at (7, 9)
    game.move(7, 9)
    # O at (7, 10)
    game.move(7, 10)
    # X at (7, 11)
    game.move(7, 11)
    # O at (7, 12)
    game.move(7, 12)
    # X at (7, 13) - wins
    game.move(7, 13)
    
    # Now the game is over (X won)
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 14)
        
    # The game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_validation_precedence_InvalidMoveError_outofbounds():
    """Test that InvalidMoveError is properly raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try yet another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try yet another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)
        
    # The game state should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None


def test_validation_precedence_InvalidMoveError_occupied_cell():
    """Test that InvalidMoveError is properly raised for occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move to set up subsequent test
    # X at (7, 5)
    game.move(7, 5)
    # O at (7, 6)
    game.move(7, 6)
    # X at (7, 7)
    game.move(7, 7)
    # Try to make a move on an already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Already occupied by X
    
    # Try to make a move on another already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Already occupied by O
        
    # The game state should remain the same as before
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O  # Should still be O's turn


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence results in a horizontal win on the ninth move."""
    # Initialize a fresh game
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Perform the exact sequence from main.py
    # 1. X at (7, 5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.winner() is None
    assert game.current_player() == Player.O  # Next move is O's

    # 2. O at (7, 6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.winner() is None
    assert game.current_player() == Player.X  # Next move is X's

    # 3. X at (7, 7)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O  # Next move is O's

    # 4. O at (7, 8)
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    assert game.winner() is None
    assert game.current_player() == Player.X  # Next move is X's

    # 5. X at (7, 9)
    game.move(7, 9)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.winner() is None
    assert game.current_player() == Player.O  # Next move is O's

    # 6. O at (7, 10)
    game.move(7, 10)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 6
    assert game.winner() is None
    assert game.current_player() == Player.X  # Next move is X's

    # 7. X at (7, 11)
    game.move(7, 11)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 7
    assert game.winner() is None
    assert game.current_player() == Player.O  # Next move is O's

    # 8. O at (7, 12)
    game.move(7, 12)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    assert game.winner() is None
    assert game.current_player() == Player.X  # Next move is X's

    # 9. X at (7, 13) - wins
    game.move(7, 13)
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # X doesn't get to play again since game is over


def test_reset_behavior():
    """Test that reset() restores the game to initial clean state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Perform some moves
    # X at (7, 5)
    game.move(7, 5)
    # O at (7, 6)
    game.move(7, 6)
    # X at (7, 7)
    game.move(7, 7)
    # Verify we've made moves
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # Next move is O's

    # Now call reset
    game.reset()

    # Validate reset behavior
    # Board should be clean
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0

    # Winner should be None
    assert game.winner() is None

    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS

    # Current player should revert to X (the first player)
    assert game.current_player() == Player.X

    # The board should have its default size
    assert len(board_state) == 15
    assert len(board_state[0]) == 15