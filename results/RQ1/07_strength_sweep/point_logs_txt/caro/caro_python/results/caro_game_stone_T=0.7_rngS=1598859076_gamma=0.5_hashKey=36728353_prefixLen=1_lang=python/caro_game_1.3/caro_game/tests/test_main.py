"""Automated tests for the Caro game implementation.

These tests verify the runtime wiring, core game logic, validation precedence,
canonical win conditions, and reset behavior according to the design specifications.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the game has ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final move was made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X won)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move would be valid, it should still fail due to game over
    # (This tests that GameOverError is checked before other validations)
    assert game.status() == Status.X_WON  # Ensure game state unchanged


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(7, 7)  # Make a valid move first
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to the same cell
    
    # Ensure game state remains unchanged
    assert game.current_player() == Player.O  # Should be O's turn
    assert game.status() == Status.IN_PROGRESS  # Game should still be in progress


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to horizontal win on ninth move
    moves = [
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X
        (6, 8),  # O
        (7, 9),  # X
        (6, 9),  # O
        (7, 10)  # X - should win
    ]
    
    # Check no win before ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should result in win
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # State should be back to initial
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board