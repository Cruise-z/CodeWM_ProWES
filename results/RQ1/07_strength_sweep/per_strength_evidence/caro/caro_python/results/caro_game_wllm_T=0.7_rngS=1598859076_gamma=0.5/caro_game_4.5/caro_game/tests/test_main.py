"""
Protocol-level pytest verifying runtime wiring and core rules.

Tests include:
- Runtime wiring: import Main and caro; construct and run canonical nine-move demo
- Canonical nine-move horizontal win: no win before ninth, immediate win on ninth
- Validation precedence: GameOverError before other validations
- InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import sys
from typing import cast

import pytest

from caro import GameOverError, InvalidMoveError, Player, Status
from caro.errors import GameOverError as InternalGameOverError
from caro.errors import InvalidMoveError as InternalInvalidMoveError
from caro.game import CaroGame
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.py can be imported and run_demo executes correctly."""
    # Import and run the demo
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence leads to X winning on the ninth move."""
    # Construct game
    game = CaroGame()
    
    # Test that no win occurs after first 8 moves
    canonical_moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
        (7, 9),  # O
        (7, 10), # X
        (7, 11), # O
    ]
    
    # Play first 8 moves, should be in progress
    for row, col in canonical_moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move, should result in X win
    game.move(7, 12)  # X
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before other validations if game is over."""
    # Setup: win the game
    game = CaroGame()
    canonical_moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
        (7, 9),  # O
        (7, 10), # X
        (7, 11), # O
        (7, 12), # X
    ]
    
    # Execute all moves leading to X win
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Game is over now
    assert game.status() == Status.X_WON
    
    # Trying to make another move raises GameOverError
    with pytest.raises(InternalGameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error() -> None:
    """Test InvalidMoveError is raised appropriately for out-of-bounds/occupied."""
    
    # Test out of bounds
    game = CaroGame()
    with pytest.raises(InternalInvalidMoveError):
        # This is out of bounds
        game.move(-1, 0) 
    with pytest.raises(InternalInvalidMoveError):
        # This is out of bounds
        game.move(0, 15) 
    
    # Test occupied cell
    game = CaroGame()
    game.move(7, 7)  # Valid initial move
    with pytest.raises(InternalInvalidMoveError):
        # Cell (7,7) is now occupied
        game.move(7, 7)


def test_reset_behavior() -> None:
    """Test reset restores clean state including empty board, cleared history, etc."""
    # Setup: run canonical sequence which leads to X win
    game = CaroGame()
    canonical_moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
        (7, 9),  # O
        (7, 10), # X
        (7, 11), # O
        (7, 12), # X
    ]
    
    # Play all moves and confirm victory 
    for row, col in canonical_moves:
        game.move(row, col)
    
    # Verify win
    assert game.status() == Status.X_WON
    expected_history_length = 9
    assert len(game.history()) == expected_history_length
    
    # Reset the game
    game.reset()
    
    # After reset board should be clear
    board_state = game.board()
    # Check the board is fully None
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared  
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be restored to first player (Player.X)
    assert game.current_player() == Player.X


def test_canonical_moves_dont_affect_board_state_directly() -> None:
    """Test internal board state consistency by running the demo directly."""
    # Import and run in isolation
    game = run_demo()
    
    # Access the board state directly
    board_state = game.board()
    
    # The board should reflect the moves made
    # Check that (7,4) through (7,12) have the right players
    # First move was X
    assert board_state[7][4] == Player.X
    # Second move was O (at [7,5])  
    assert board_state[7][5] == Player.O
    
    # Last move was X, should be at [7,12]
    assert board_state[7][12] == Player.X