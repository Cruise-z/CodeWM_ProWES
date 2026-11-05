"""Test suite for the Caro game main demo and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history has exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify move sequence
    expected_moves = [
        (7, 7, Player.X),
        (7, 6, Player.O),
        (7, 8, Player.X),
        (7, 5, Player.O),
        (7, 9, Player.X),
        (7, 4, Player.O),
        (7, 10, Player.X),
        (7, 3, Player.O),
        (7, 11, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        assert history[i].row == row
        assert history[i].col == col
        assert history[i].player == player
    
    # Verify board reflects final state
    board = final_game.board()
    assert board[7][7] == Player.X
    assert board[7][11] == Player.X


def test_validation_precedence() -> None:
    """Test that validation order is strictly enforced."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    
    # Try to make move when game is already over (should raise GameOverError)
    # We'll simulate this by creating a won game manually
    game._status = Status.X_WON
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Reset game and try move that would be out of bounds
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Reset game and try move that would be out of bounds (high)
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Reset game and try move that would be occupied
    game.reset()
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence specifically for horizontal win detection."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - none should produce a win
    moves = [
        (7, 7),  # Move 1: X
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X
        (7, 3),  # Move 8: O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Should not have won yet
        assert game.status() == Status.IN_PROGRESS
    
    # Now play ninth move that creates a horizontal win
    game.move(7, 11)  # Move 9: X - wins horizontally
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset brings the game back to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 8)
    
    # Save initial state
    initial_history_len = len(game.history())
    initial_status = game.status()
    initial_winner = game.winner()
    initial_current_player = game.current_player()
    
    # Reset the game
    game.reset()
    
    # Check that reset brings back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Make sure we still have a fresh board
    assert game.board()[7][7] is None


def test_game_over_error_after_win() -> None:
    """Test that playing after game is won raises GameOverError."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create horizontal win for X
    moves = [
        (7, 7),  # Move 1: X
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X
        (7, 3),  # Move 8: O
        (7, 11), # Move 9: X - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point game should be won
    assert game.status() == Status.X_WON
    
    # All future moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)


def test_invalid_move_errors() -> None:
    """Test various scenarios that raise InvalidMoveError."""
    game = CaroGame(first_player=Player.X)
    
    # Move outside bound (below)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Move outside bound (above)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Move outside bound (left)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Move outside bound (right)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Move to occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Make sure game state didn't change after InvalidMoveErrors
    assert game.board()[7][7] == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should alternate to O