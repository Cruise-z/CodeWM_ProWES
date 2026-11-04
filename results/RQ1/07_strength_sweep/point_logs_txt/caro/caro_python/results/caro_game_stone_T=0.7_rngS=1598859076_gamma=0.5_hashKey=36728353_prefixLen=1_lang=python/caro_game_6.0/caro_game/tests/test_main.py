"""Protocol-level pytest verifying runtime wiring and core rules.

Tests cover:
- Runtime wiring via Main.run_demo()
- Canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError on out-of-bounds/occupied during IN_PROGRESS
- Reset behavior restoring clean initial state
"""

import sys
from typing import Any

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and run canonical demo."""
    # Import and run the demo function
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create fresh game
    game = CaroGame()
    
    # Play the precise nine moves to form a horizontal win for X
    moves = [(7, i) for i in range(9)]  # Horizontal win on row 7
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify that no win occurs until the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth move should trigger X win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Play 9 moves to get an X win
    moves = [(7, i) for i in range(9)]  # Horizontal win on row 7
    for row, col in moves:
        game.move(row, col)
    
    # Verify the win happened and status is X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Now trying any further moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test validation precedence: InvalidMoveError for bounds/occupied on IN_PROGRESS."""
    game = CaroGame()
    
    # Test moving out of bounds (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test moving on an occupied position (should raise InvalidMoveError)
    game.move(7, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Same cell again
    
    # Verify the board changed only once
    assert game.status() == Status.IN_PROGRESS
    assert game.history()[0].player == Player.X


def test_reset_behavior() -> None:
    """Test the reset method properly resets to initial state."""
    # Start with a game and play some moves
    initial_size = 15
    initial_first_player = Player.X
    
    game = CaroGame(size=initial_size, first_player=initial_first_player)
    
    # Play a few moves
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the board and state has changed
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # After three moves, O's turn
    
    # Call reset
    game.reset()
    
    # Verify the board is cleared
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify that there's nothing in history
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == initial_first_player