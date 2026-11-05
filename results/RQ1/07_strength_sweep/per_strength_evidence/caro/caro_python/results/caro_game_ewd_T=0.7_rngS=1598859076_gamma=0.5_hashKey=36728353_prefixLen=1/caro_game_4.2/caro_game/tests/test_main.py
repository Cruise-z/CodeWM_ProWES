"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any, cast

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import, construct, run demo, assert final state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # First make a valid move to get into progress state
    game.move(7, 7)
    
    # Now try to make a move when game is already over (should fail)
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Verify we didn't actually change state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None


def test_invalid_moves_during_gameplay() -> None:
    """Test InvalidMoveError on out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied position 
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same position is invalid now


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the sequence step by step to verify each move and result
    moves = [
        (7, 6), (6, 6),
        (7, 7), (6, 7), 
        (7, 8), (6, 8),
        (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # After first 8 moves, there shouldn't be a win
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # On the 9th move, there should be a win
        if i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # First make some moves
    game.move(7, 7)
    game.move(8, 8)
    
    # Reset
    game.reset()
    
    # Verify the board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify other properties are reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O
    assert len(game.history()) == 0