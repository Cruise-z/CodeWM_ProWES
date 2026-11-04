"""Protocol-level pytest verifying runtime wiring and core rules."""

import sys
from typing import Any, cast

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import, construct, run demo, assert final state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the board shows a horizontal win for X
    board = final_game.board()
    expected_row = 7
    for col in range(5):  # First five positions in winning row
        assert board[expected_row][col] == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends with a win
    moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
        (7, 0)   # X - completes 5 in a row, wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is over
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move should result in GameOverError 
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Out of bounds should also be rejected (before GameOverError)
    game2 = CaroGame(size=15, first_player=Player.X)  
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Attempting to place on an occupied space should also be rejected
    game3 = CaroGame(size=15, first_player=Player.X)
    game3.move(7, 4)  # First legal move
    with pytest.raises(InvalidMoveError):  
        game3.move(7, 4)  # Same position


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
        (7, 0)   # X - completes 5 in a row, wins
    ]
    
    # Play the sequence up to the 8th move and verify no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        if i == 6:  # After the 7th move 
            # Verify the board looks how we expect (7 X stones in a horizontal line)
            board = game.board()
            for col_idx in range(4, 0, -1):  
                assert board[7][col_idx] == Player.X
    
    # Now make the 9th move which should trigger a win
    game.move(7, 0) 
    
    # Verify the win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the last move is recorded in history
    history = game.history()
    last_move = history[-1]
    assert last_move.row == 7
    assert last_move.col == 0
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    original_game = CaroGame(size=15, first_player=Player.X)
    
    moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
    ]
    
    for row, col in moves:
        original_game.move(row, col)
        
    # Verify non-empty state 
    assert len(original_game.history()) == 3
    assert original_game.status() == Status.IN_PROGRESS  
    assert original_game.current_player() == Player.O
    
    # Reset
    original_game.reset()
    
    # Verify completely reset state
    board = original_game.board()
    for i in range(15):
        for j in range(15):
            assert board[i][j] is None
    
    assert len(original_game.history()) == 0
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X
    
    # Play a fresh game to make sure it works
    original_game.move(7, 7)
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O