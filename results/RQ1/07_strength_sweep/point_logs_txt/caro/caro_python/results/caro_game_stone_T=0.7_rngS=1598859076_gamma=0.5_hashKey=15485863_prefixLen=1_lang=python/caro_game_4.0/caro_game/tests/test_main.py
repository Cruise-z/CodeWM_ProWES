"""Test cases for the Caro game main demo and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X
    
    # Verify the final board reflects the expected configuration
    board = game.board()
    assert board[7][0] == Player.X
    assert board[7][1] == Player.X
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is ended."""
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Now game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError (not InvalidMoveError)
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even trying an out of bounds move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(-1, 0)
    
    # Reset the game to test further validations
    game.reset()
    
    # Valid move in progress should work
    game.move(0, 0)  # Should succeed
    assert game.current_player() == Player.O  # Next player
    
    # Out of bound move during IN_PROGRESS should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Move to occupied cell during IN_PROGRESS should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical moves result in X win exactly on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves for horizontal win
    moves = [
        (7, 0),  # Move 1: X
        (6, 0),  # Move 2: O
        (7, 1),  # Move 3: X
        (6, 1),  # Move 4: O
        (7, 2),  # Move 5: X
        (6, 2),  # Move 6: O
        (7, 3),  # Move 7: X
        (6, 3),  # Move 8: O
        (7, 4),  # Move 9: X - wins
    ]
    
    # Play first 8 moves and check that no win occurs
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Should remain in progress after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play final move that causes win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    history = game.history()
    assert len(history) == 9
    assert history[-1].player == Player.X
    assert history[-1].row == 7
    assert history[-1].col == 4
    

def test_reset_behavior() -> None:
    """Test that reset brings the game back to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to change the state
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Make sure we have some history and non-initial status
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Post-reset checks
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.winner() is None
    assert game.history() == []  # History should be cleared
    
    # Board should be completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None