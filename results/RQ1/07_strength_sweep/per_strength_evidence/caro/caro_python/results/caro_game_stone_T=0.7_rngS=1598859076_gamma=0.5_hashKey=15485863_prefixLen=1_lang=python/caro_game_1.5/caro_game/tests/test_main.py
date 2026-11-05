"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This creates a won game
    
    # Attempting to make a move on a won game should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # The game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    

def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Game should still be in progress and unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Game should still be in progress and history should only have one move
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical moves for a horizontal win
    moves = [
        (7, 5),  # X places at center-left
        (8, 5),  # O places below X
        (7, 6),  # X places to the right of first X
        (8, 6),  # O places below second X
        (7, 7),  # X places to the right of second X
        (8, 7),  # O places below third X
        (7, 8),  # X places to the right of third X
        (8, 8),  # O places below fourth X
        (7, 9),  # X places to the right of fourth X - completes 5-in-a-row!
    ]
    
    # Play first 8 moves - none should result in a win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Game should be in progress after move {i+1}"
        assert game.winner() is None, f"No winner should be declared after move {i+1}"
    
    # Play final move - this should create a win
    game.move(*moves[-1])  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a game that has played some moves
    game = run_demo()  # Won game
    
    # Reset the game
    game.reset()
    
    # Verify state is back to initial
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None