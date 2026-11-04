"""Automated tests for the Caro game implementation.

This module contains protocol-level tests that verify:
- Runtime wiring and execution of the canonical demo
- Core game logic behaviors including validation precedence
- Canonical nine-move horizontal win scenario
- Reset functionality
- Error handling for invalid moves and game-over conditions
"""

import pytest
from typing import List

# Import required modules
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was by Player.X at position (7, 7)
    last_move = history[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 7


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Create a new game and play until it ends
    game = CaroGame()
    
    # Play moves to create a win for X
    moves = [
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to make a move out of bounds - should still raise GameOverError 
    # because game is already over
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(20, 20)
    
    # Try to make a move on an occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_win() -> None:
    """Test the exact canonical nine-move horizontal win scenario."""
    # Create game
    game = CaroGame()
    
    # Execute moves step by step to watch the progression
    moves = [
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X - wins
    ]
    
    # Play first 8 moves - no win should occur
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last
        game.move(row, col)
        # After 8 moves, should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Play 9th move - should result in win
    game.move(7, 7)  # This completes the horizontal line of 5 for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a new game
    original_game = CaroGame()
    
    # Play some moves to change the state
    moves = [
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X
    ]
    
    for row, col in moves:
        original_game.move(row, col)
    
    # Verify state changed
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 3
    
    # Reset the game
    original_game.reset()
    
    # Verify state restored
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # Default first player
    assert original_game.board() != [[None] * 15 for _ in range(15)]  # Just checking it's a new board


def test_game_board_state_after_reset() -> None:
    """Test that after reset, the board is truly empty."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 7)
    game.move(6, 7)
    
    # Reset the game
    game.reset()
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None