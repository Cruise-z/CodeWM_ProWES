"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level tests that focus on runtime wiring, validation precedence,
canonical win conditions, reset behavior, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the game state after the demo
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X
    
    # Verify board state reflects the winning move
    board_state = final_game.board()
    # Check that the winning row (row 7) has X's in positions 0-8
    for col in range(9):
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves = [(7, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Make a valid move
    game.move(0, 0)
    
    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[0][0] == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves (no win)
    moves = [(7, i) for i in range(8)]
    for row, col in moves:
        game.move(row, col)
        # Verify no win after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move that causes a win
    game.move(7, 8)
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]