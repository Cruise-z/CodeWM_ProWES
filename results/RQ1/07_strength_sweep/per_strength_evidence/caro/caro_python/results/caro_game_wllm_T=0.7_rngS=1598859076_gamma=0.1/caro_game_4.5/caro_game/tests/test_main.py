"""Automated tests for the Caro game runtime and core logic."""

import sys
from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that runtime wiring works and produces expected canonical win."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game board state reflects the moves
    board_state = final_game.board()
    
    # Check that the winning row (7) has the correct pattern
    # X at positions 2, 3, 4, 5, 6 (5 in a row)
    expected_row = [None] * 15
    expected_row[2] = Player.X
    expected_row[3] = Player.X
    expected_row[4] = Player.X
    expected_row[5] = Player.X
    expected_row[6] = Player.X
    assert board_state[7] == expected_row
    
    # Verify the game history has exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify moves follow the canonical sequence
    expected_moves = [
        (7, 6, Player.X),
        (7, 7, Player.O),
        (7, 5, Player.X),
        (7, 8, Player.O),
        (7, 4, Player.X),
        (7, 9, Player.O),
        (7, 3, Player.X),
        (7, 10, Player.O),
        (7, 2, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        assert history[i].row == row
        assert history[i].col == col
        assert history[i].player == player


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly handled:
    GameOverError before any other checks, InvalidMoveError for out-of-bounds
    and occupied on an IN_PROGRESS game.
    """
    # Construct a game state where X just won
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute moves resulting in X win
    moves_to_win = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - win
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
        
    # At this point, game should be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Construct new game state where it's IN_PROGRESS
    game2 = CaroGame(size=15, first_player=Player.X)
    
    # Move that's outside board bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)  # Out of bounds
    
    # Move that occupies existing cell - should raise InvalidMoveError
    game2.move(0, 0)  # First move is valid
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)  # Second move to same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that leads to horizontal win."""
    # Construct new game for the scenario
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exactly the canonical moves, expecting no wins until the last one
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X
    ]
    
    # Move through all but the last one to check no wins yet
    for row, col in moves[:-1]:  # Last move not applied yet
        game.move(row, col)
        # At no point should the game state be won or drawn
        assert game.status() == Status.IN_PROGRESS
    
    # Now apply the final move to trigger win
    game.move(moves[-1][0], moves[-1][1])
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean state."""
    # Construct new game for the scenario
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play some moves to change the state
    moves_to_win = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
        
    # At this point, game state should show the win
    assert game.status() == Status.X_WON
    assert game.winner() is not None
    
    # Reset it 
    game.reset()
    
    # Reset board should now be empty and history cleared
    board_state = game.board()
    assert all(all(cell is None for cell in row) for row in board_state)
    assert game.history() == []
    
    # Reset player settings should reflect initial state
    assert game.current_player() == Player.X  # First player restored 
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None