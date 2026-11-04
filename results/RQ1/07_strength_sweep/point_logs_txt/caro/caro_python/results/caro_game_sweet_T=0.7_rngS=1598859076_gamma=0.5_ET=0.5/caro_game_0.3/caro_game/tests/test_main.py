"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level tests that focus on runtime wiring, core rules,
validation precedence, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and results in X_WIN."""
    # Execute the canonical nine-move demo
    final_game = run_demo()
    
    # Verify the game reached the expected terminal state
    assert final_game.status() == Status.X_WON
    
    # Verify the game has exactly 9 moves in history
    assert len(final_game.history()) == 9
    
    # Verify the final player was X (since X went first and won)
    assert final_game.current_player() == Player.X
    
    # Verify the winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    # Create a game and let it end
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # First move should succeed
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to move to same cell should fail


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    moves_8 = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9)
    ]
    
    for row, col in moves_8:
        game.move(row, col)
        
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move that causes X to win horizontally
    game.move(7, 10)
    
    # After the 9th move, X should win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game ended
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None