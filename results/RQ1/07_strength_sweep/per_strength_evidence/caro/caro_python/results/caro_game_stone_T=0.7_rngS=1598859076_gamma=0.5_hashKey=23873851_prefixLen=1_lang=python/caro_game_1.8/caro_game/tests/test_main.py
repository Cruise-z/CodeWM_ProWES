"""Automated tests for the Caro game implementation.

This module contains pytest-based tests that verify the correct
behavior of the Caro game implementation, including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves and game over scenarios
"""

import pytest
from typing import List

# Import test targets
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and produces expected final state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the moves were made in the correct order and by the correct players
    expected_moves: List[Move] = [
        Move(7, 0, Player.X),
        Move(6, 0, Player.O),
        Move(7, 1, Player.X),
        Move(6, 1, Player.O),
        Move(7, 2, Player.X),
        Move(6, 2, Player.O),
        Move(7, 3, Player.X),
        Move(6, 3, Player.O),
        Move(7, 4, Player.X),
    ]
    
    assert history == expected_moves


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make moves to reach a win state for X
    moves_to_win = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify game is now in X_WON state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Verify the game state is unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to reoccupy same cell
    
    # Verify the game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # The exact sequence from the demo
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    
    # Play moves one by one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that there's no win before the ninth move
        if i < 8:  # Before the ninth move
            assert game.status() == Status.IN_PROGRESS
        else:  # After the ninth move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Verify the final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify the game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify the reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS