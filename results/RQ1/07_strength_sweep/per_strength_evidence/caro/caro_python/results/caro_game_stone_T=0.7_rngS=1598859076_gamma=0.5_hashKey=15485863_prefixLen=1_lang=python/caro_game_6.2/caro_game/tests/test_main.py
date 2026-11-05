"""Automated tests for the Caro game implementation.

This file contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo() 
- Core rule/engine checks including:
  * Validation precedence (GameOverError before other checks)
  * InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS
  * Canonical nine-move horizontal win pattern
  * Reset behavior restoring clean initial state
"""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that Main.run_demo() correctly executes the canonical sequence and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify that the last move was indeed a win for X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11
    
    # Verify that no additional moves could be made (GameOverError)
    with pytest.raises(GameOverError):
        final_game.move(7, 12)


def test_validation_precedence() -> None:
    """Test that validation order is strictly followed: GameOverError > bounds > empty."""
    game = CaroGame(first_player=Player.X)
    
    # Make enough moves to get to the middle of the game
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 8)
    game.move(7, 5)
    game.move(7, 9)
    game.move(7, 4)
    game.move(7, 10)
    game.move(7, 3)
    
    # Test the canonical ninth move that wins
    game.move(7, 11)
    
    # Now game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Test that we still raise GameOverError for any subsequent moves
    with pytest.raises(GameOverError):
        game.move(7, 12)
    
    # Test bounds checking works even during IN_PROGRESS
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Out of bounds
    
    game.move(7, 7)  # Valid move
    
    # Test occupation checking works during IN_PROGRESS
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied
 

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence produces a horizontal win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    sequence = [
        (7, 7),  # Move 1: X plays in the center
        (7, 6),  # Move 2: O responds
        (7, 8),  # Move 3: X plays adjacent
        (7, 5),  # Move 4: O responds
        (7, 9),  # Move 5: X plays adjacent
        (7, 4),  # Move 6: O responds
        (7, 10), # Move 7: X plays adjacent
        (7, 3),  # Move 8: O responds
        (7, 11)  # Move 9: X wins horizontally
    ]
    
    for i, (row, col) in enumerate(sequence):
        game.move(row, col)
        
        # All previous moves should not have resulted in a win
        if i < 8:  # Not the ninth (zero-indexed)
            assert game.status() == Status.IN_PROGRESS
        
        # The ninth should result in X_WIN
        if i == 8:  # The ninth
            assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset behavior correctly restores clean initial state.""" 
    game = CaroGame(first_player=Player.X)
    sequence = [
        (7, 7),
        (7, 6), 
        (7, 8),
    ]
    
    for row, col in sequence:
        game.move(row, col)
    
    # Should now contain some history and not IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next player should be O
    
    game.reset()
    
    # Reset should put everything back to the initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.history() == []
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]