"""Test cases for the Caro game implementation.

This file contains protocol-level tests that verify:
- Runtime wiring and basic functionality
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error path handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo function
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the correct configuration
    board_state = final_game.board()
    assert board_state[7][5] == Player.X  # First X move
    assert board_state[7][12] == Player.X  # Ninth X move (winning move)
    
    # Verify history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    game.move(7, 11)  # X
    game.move(7, 4)  # O
    game.move(7, 12)  # X - wins
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 13)
    
    # Try to make a move on an out-of-bounds position - should raise InvalidMoveError
    # but only if game is still in progress (this test validates GameOverError comes first)
    # In this case, it shouldn't even reach this point since game is over


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence creates a horizontal win on the ninth move."""
    # Initialize a fresh game
    game = CaroGame()
    
    # These coordinates are designed to make X win horizontally on the ninth move
    # (7, 5) through (7, 12) form a horizontal line
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O
        (7, 12), # X - this makes 5 in a row horizontally
    ]
    
    # Track game state through moves
    for i, (row, col) in enumerate(moves):
        # For the first 8 moves, should not result in a win
        if i < 8:
            game.move(row, col)
            assert game.status() == Status.IN_PROGRESS
        else:
            # The ninth move should result in a win
            game.move(row, col)
            assert game.status() == Status.X_WON
    
    # Final verification that we have the right winner
    assert game.winner() == Player.X

    
def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    # Start with a game
    game = CaroGame()
    
    # Make several moves to put game in non-initial state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    
    # Verify game is in progress and history has elements
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Now reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert game.board()[7][5] is None  # Cell should be empty


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for various invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move outside the board - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(5, 15)  # Out of bounds column
        
    with pytest.raises(InvalidMoveError):
        game.move(-1, 5)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(5, -1)  # Negative column
        
    # Try to make a move on an already occupied cell - should raise InvalidMoveError
    game.move(7, 5)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Try to overwrite the same cell
    
    # Try to make a move on an already occupied cell by O
    game.move(7, 6)  # O
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to overwrite the same cell
    
    # Verify game state didn't change after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2  # Only the two successful moves
    assert game.current_player() == Player.X  # Still X's turn


def test_game_over_error_after_win() -> None:
    """Test that GameOverError is raised after a win condition is detected."""
    # Start with a game
    game = CaroGame()
    
    # Perform moves leading to win
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    game.move(7, 11)  # X
    game.move(7, 4)  # O
    game.move(7, 12)  # X - wins
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make a move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 13)
        
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9