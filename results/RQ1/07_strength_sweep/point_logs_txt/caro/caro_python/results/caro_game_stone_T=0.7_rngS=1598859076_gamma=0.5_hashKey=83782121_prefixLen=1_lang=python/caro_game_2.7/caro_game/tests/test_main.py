"""Automated tests for the Caro game implementation.

This file contains pytest tests that verify the runtime wiring,
canonical nine-move sequence, validation precedence, reset behavior,
and error paths of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play it to completion (should be X_WON)
    game = CaroGame()
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to make an invalid move (out of bounds) after game over - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # Try to make an invalid move (occupied) after game over - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)


def test_invalid_move_errors_during_progress():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to make a move at an out-of-bounds position
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to make a move at an already occupied position
    # First make a valid move
    game.move(7, 7)
    # Now try to make a move at the same position
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move horizontal win sequence as specified in the design."""
    # Create a new game
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Apply moves one by one and verify intermediate states
    # Move 1: X at (7, 0)
    game.move(7, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 7
    assert game.history()[0].col == 0
    
    # Move 2: O at (7, 1)
    game.move(7, 1)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 2
    assert game.history()[1].player == Player.O
    assert game.history()[1].row == 7
    assert game.history()[1].col == 1
    
    # Move 3: X at (7, 2)
    game.move(7, 2)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Move 4: O at (7, 3)
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 4
    
    # Move 5: X at (7, 4)
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 5
    
    # Move 6: O at (7, 5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 6
    
    # Move 7: X at (7, 6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 7
    
    # Move 8: O at (7, 7)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 8
    
    # Move 9: X at (7, 8) - this should result in a win for X
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Should remain X after win
    assert len(game.history()) == 9
    
    # Verify final state of board matches expected configuration
    board_state = game.board()
    # Check that all positions (7, 0) through (7, 8) are occupied by X
    for col in range(9):
        assert board_state[7][col] == Player.X
    # Verify other cells are empty
    for row in range(15):
        for col in range(15):
            if row != 7 or col not in range(9):
                assert board_state[row][col] is None


def test_reset_behavior():
    """Test that reset restores the game to initial state."""
    # Create and play a game to some point
    game = CaroGame()
    moves = [
        (7, 0), (7, 1), (7, 2)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None
    
    # Verify we can still play normally after reset
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O