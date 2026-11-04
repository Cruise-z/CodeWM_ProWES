"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X at (7, 8)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    game.move(7, 4)  # X
    game.move(7, 3)  # O
    game.move(7, 5)  # X
    game.move(7, 2)  # O
    game.move(7, 6)  # X
    game.move(7, 1)  # O
    game.move(7, 7)  # X
    game.move(7, 0)  # O
    game.move(7, 8)  # X - wins
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is valid and in bounds, it should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds
    
    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same cell
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact sequence from the design
    game.move(7, 4)  # X
    game.move(7, 3)  # O
    game.move(7, 5)  # X
    game.move(7, 2)  # O
    game.move(7, 6)  # X
    game.move(7, 1)  # O
    game.move(7, 7)  # X
    game.move(7, 0)  # O
    game.move(7, 8)  # X - should win
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify correct history
    history = game.history()
    assert len(history) == 9
    assert history[0].player == Player.X
    assert history[1].player == Player.O
    assert history[8].player == Player.X
    assert history[8].row == 7
    assert history[8].col == 8


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves
    game.move(7, 4)  # X
    game.move(7, 3)  # O
    game.move(7, 5)  # X
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)  # X
    assert len(game.history()) == 1
    assert game.current_player() == Player.O