"""Tests for the Caro game runtime and core rules.

These tests verify the canonical nine-move demo,
validation precedence, win detection, and reset behavior.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs and produces expected final state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # Complete the game with a win
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should raise GameOverError before other checks
    with pytest.raises(GameOverError):
        game.move(2, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Test out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied position (on IN_PROGRESS game)  
    game.move(0, 0)  # First move valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Same cell occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute first 8 moves (all X)
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1),
        (0, 2), (1, 2), (0, 3), (1, 3)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify the game is still in progress after each move except ninth 
        if i < len(moves) - 1:  # Not the last move
            assert game.status() == Status.IN_PROGRESS
    
    # Ninth and final move completes X win
    game.move(0, 4) 
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly resets game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play several moves
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the board and state are changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    board = game.board()
    assert board[0][0] == Player.X
    
    # Reset the game
    game.reset()  # Reset method is assumed from CaroGame specification

    # Verify the board and state reset properly
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify first_player was restored
    moves = [(0, 0)]  # Only first move needed for verification
    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.IN_PROGRESS  # Still in progress after reset+first-move