"""Automated tests for the Caro game runtime and core logic."""

import sys
from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that validation precedence is correctly enforced: GameOverError before other checks."""
    game = run_demo()  # This leaves the game in X_WON状态
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game state should remain unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X  # X was the last to move

    # Now test InvalidMoveError on out-of-bounds
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row

    # Game state should remain unchanged after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that results in a horizontal win for X on the ninth move."""
    game = CaroGame()
    
    # Move sequence that creates a horizontal win for X on the ninth move
    expected_moves: List[tuple] = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - completes horizontal line of 5
    ]
    
    # Play through all moves except the last one (no win yet)
    for row, col in expected_moves[:-1]:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the winning move - X should win now
    winning_row, winning_col = expected_moves[-1]
    game.move(winning_row, winning_col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that the history reflects the correct moves
    history = game.history()
    assert len(history) == 9  # Full history has all 9 moves
    
    # Check that the last move was the winning one (row: 7, col: 2, player: X)
    expected_last_move = Move(7, 2, Player.X)
    assert history[-1] == expected_last_move


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    # Start a new game and play several moves
    game = CaroGame()
    
    # Make a few moves to populate board/history
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    game.move(0, 2)  # X
    game.move(0, 3)  # O
    
    # Check that the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Game should now be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check that the board is completely empty (no moves have been made)
    board_state = game.board()
    expected_empty_board = [[None] * 15 for _ in range(15)]
    assert board_state == expected_empty_board
    
    # Check that the current player is reset to first player
    assert game.current_player() == Player.X


def test_game_over_error_raised_after_win():
    """Test that attempting another move after game over raises GameOverError."""
    game = run_demo()
    
    # Game is in X_WON state
    assert game.status() == Status.X_WON
    
    # This should raise an error immediately
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game still in X_WON state after error
    assert game.status() == Status.X_WON


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for various invalid move cases."""
    game = CaroGame()
    
    # Test invalid move outside bounds (row too high)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row index

    # Game remains in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Test invalid move outside bounds (column too high)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column index

    # Game remains in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Play one legal move to make sure subsequent moves work
    game.move(0, 0)  # X
    assert game.current_player() == Player.O
    
    # Now place something else in the same spot to trigger InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied
        
    # Game still in progress and no status change after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Make one legal move to make sure state transitioning works fine
    game.move(0, 1)  # O

    
    # Check that the history has the correct move entries
    expected_history = [
        Move(0, 0, Player.X),
        Move(0, 1, Player.O)
    ]
    
    actual_history = game.history()
    assert len(actual_history) == len(expected_history)
    for i, (expected, actual) in enumerate(zip(expected_history, actual_history)):
        assert (
            actual.row == expected.row and 
            actual.col == expected.col and 
            actual.player == expected.player
        )
    
    # Check that the board state matches what was expected
    expected_board = [[None]*15 for _ in range(15)]
    expected_board[0][0] = Player.X
    expected_board[0][1] = Player.O
    
    assert game.board() == expected_board


def test_different_first_player():
    """Test game starting with different first player O."""
    game = CaroGame(first_player=Player.O)
    
    # First player should be O now
    assert game.current_player() == Player.O
    
    # Play one move to make sure it works correctly
    try:
        game.move(0, 0)  # O's turn
        assert game.current_player() == Player.X  # Next should be X
        assert game.status() == Status.IN_PROGRESS
    
        # Play another move to make sure it works correctly
        game.move(0, 1)  # X's turn
        assert game.current_player() == Player.O  # Next should be O again
        assert game.status() == Status.IN_PROGRESS
    
    except Exception as e:
        print("Exception occurred during alternative starting scenario test: ", e)
        raise  # Re-raise exception after logging