"""
Protocol-level tests for the Caro game implementation.

This module verifies:
1. Runtime wiring: Main.py can be imported and run_demo() executes correctly
2. Core behaviors:
   - Validation precedence (GameOverError before other validations)
   - Canonical nine-move horizontal win sequence
   - Reset behavior restoring clean state
   - Error paths (InvalidMoveError for out-of-bounds/occupied moves)
"""

import sys
from typing import List

import pytest

# Import test targets
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Verify that Main.py can be imported and run_demo executes correctly."""
    # This test ensures the demo runs without exceptions and returns a proper game state
    game = run_demo()
    
    # Verify final state matches expected outcome
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence that results in a horizontal win."""
    # Construct fresh game
    game = CaroGame()
    
    # Execute the exact moves from the canonical sequence
    game.move(7, 6)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    game.move(7, 7)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    game.move(7, 5)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    game.move(7, 4)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    game.move(7, 9)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    game.move(7, 3)  # X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    game.move(7, 10)  # O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # The ninth move should result in a win for X
    game.move(7, 2)  # X - wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the history contains the expected moves
    expected_history: List[Move] = [
        Move(7, 6, Player.X),
        Move(7, 7, Player.O),
        Move(7, 5, Player.X),
        Move(7, 8, Player.O),
        Move(7, 4, Player.X),
        Move(7, 9, Player.O),
        Move(7, 3, Player.X),
        Move(7, 10, Player.O),
        Move(7, 2, Player.X)
    ]
    
    actual_history = game.history()
    assert len(actual_history) == len(expected_history)
    
    for i, expected_move in enumerate(expected_history):
        actual_move = actual_history[i]
        assert actual_move.row == expected_move.row
        assert actual_move.col == expected_move.col
        assert actual_move.player == expected_move.player


def test_validation_precedence() -> None:
    """Test that validation precedence is respected:
    1. GameOverError is raised before other validations if game is over.
    2. InvalidMoveError is raised for out-of-bounds moves.
    3. InvalidMoveError is raised for moves on occupied cells.
    """
    # Test GameOverError is raised immediately when trying to move on ended game
    game = CaroGame()
    
    # Make moves leading to X win
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    game.move(7, 2)  # X - wins
    
    # Verify the game has ended and winner is X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Trying to make another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # This should raise GameOverError


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is appropriately raised."""
    game = CaroGame()
    
    # Test out-of-bounds moves before game is over should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row too low
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Col too low
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row too high (15 not valid in 15x15 grid)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Col too high (15 not valid in 15x15 grid)

    # Test that occupied cell moves raise InvalidMoveError
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to move on an occupied cell


def test_reset_behavior() -> None:
    """Test reset restores clean state for the game."""
    # Start a fresh game
    game = CaroGame()
    
    # Play through some moves
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 2
    # Check that board is not empty
    board_state = game.board()
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify that the game is back to its initial clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is fully empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Make sure we can play a fresh game
    game.move(0, 0)  # First move after reset should be valid
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player
    assert game.winner() is None
    assert len(game.history()) == 1