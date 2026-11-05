"""Automated tests for the Caro game implementation.

This file contains protocol-level tests verifying:
- Runtime wiring and demo execution
- Core game logic including validation precedence
- Canonical nine-move horizontal win scenario
- Reset behavior and error handling
"""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo() -> None:
    """Test that the canonical demo runs correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that there's a winner
    assert final_game.winner() == Player.X
    
    # Verify history length is exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify all moves in history match expected sequence
    expected_moves: List[Move] = [
        Move(7, 0, Player.X),
        Move(8, 0, Player.O),
        Move(7, 1, Player.X),
        Move(8, 1, Player.O),
        Move(7, 2, Player.X),
        Move(8, 2, Player.O),
        Move(7, 3, Player.X),
        Move(8, 3, Player.O),
        Move(7, 4, Player.X),
    ]
    assert final_game.history() == expected_moves
    
    # Verify current player is still X (should not have changed after win)
    assert final_game.current_player() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before other validations when game is ended."""
    game = run_demo()  # Creates game in X_WON state
    
    # Attempting a move after game has ended should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedenceOutOfBounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()  # Start fresh game
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column


def test_validation_precedenceOccupiedCell() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on IN_PROGRESS game."""
    game = CaroGame()  # Start fresh game
    
    # Make first move successfully
    game.move(7, 7)
    
    # Attempting to play at same position should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence resulting in horizontal X win."""
    game = CaroGame()  # Create new game
    
    # Define canonical moves for X win
    moves = [
        (7, 0), (8, 0),  # X, O
        (7, 1), (8, 1),  # X, O
        (7, 2), (8, 2),  # X, O
        (7, 3), (8, 3),  # X, O
        (7, 4),          # X wins
    ]
    
    # Play all moves except last
    for i in range(9):  # Play first 8 moves
        row, col = moves[i]
        game.move(row, col)
        
        # Check that we still don't have a winner before 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # On 9th move, we should be in X_WON status
            assert game.status() == Status.X_WON
            
    
    # Final verification: check that we have a clear winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset brings the game back to pristine initial state."""
    game = run_demo()  # Get a game in X_WON state
    
    # Reset the game
    game.reset()
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[row])):
            assert board_snapshot[row][col] is None
    
    # History should be cleared
    assert game.history() == []
    
    # Current player should revert to first player (X)
    assert game.current_player() == Player.X
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None