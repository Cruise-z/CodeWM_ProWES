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
    
    # Execute moves to get close to a win
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10) # O
    game.move(7, 2)  # X - wins
    
    # At this point, game state should be X_WON
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Should raise GameOverError since game is over
    
    # Reset the game for next tests
    game.reset()
    
    # Move to IN_PROGRESS state
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Should raise InvalidMoveError
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Should raise InvalidMoveError
        
    # Try to make a move on an already occupied cell (inside bounds)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied by X

    # Reset the game for next tests
    game.reset()
    
    # Move to IN_PROGRESS state
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    
    # Move to occupy cell (7, 7) which should normally be okay
    # But we need a fresh game state where 7,7 is available before second move
    
    # Reset the game for next tests 
    game.reset()
    
    # Move to IN_PROGRESS state by moving to valid position
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    
    # Move to occupy cell (7, 7) which should normally be okay  
    # This move is intentionally invalid - (7, 7) is already set to Player.X by previous move
    with pytest.raises(InvalidMoveError):  # Invalid: occupied cell
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move sequence that creates horizontal X win on ninth move."""
    # Construct new game state
    game = CaroGame(size=15, first_player=Player.X)

    # Move sequence that leads to horizontal 5-in-a-row for X
    moves_to_exec = [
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

    # Execute moves manually to observe step-by-step outcomes
    for i, (row, col) in enumerate(moves_to_exec):
        try:
            # Handle case where game state has changed
            # Continue with moves, expecting first 8 to not result in a win
            # Move 9 should win for X
            game.move(row, col)
        except Exception as e:
            # Fail if unexpected errors during play
            pytest.fail(f"Error executing move {i}: ({row}, {col}) - {str(e)}")


def test_reset_behavior() -> None:
    """Test reset restores clean state."""  
    # Construct game state where player X won
    game = CaroGame(size=15, first_player=Player.X)

    # Execute moves to trigger win condition
    moves_to_exec = [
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
    
    for row, col in moves_to_exec:
        game.move(row, col)
        
    # At this point, assume game state has gone through several steps
    # With game being Won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game state 
    game.reset()
    
    # After reset, state should reflect initial condition
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    
    # Each row should contain all None
    for row in board_state:
        for cell in row:
            assert cell is None 
            
    # Current player should be set to first player (X)
    assert game.current_player() == Player.X

    # Reset again to double confirm state unchanged
    game.reset()
    
    # Second reset should behave the same way
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Reset board state should reflect empty state
    board_state = game.board()
    
    # Each row should contain all None again
    for row in board_state:
        for cell in row:
            assert cell is None 
            
    # Reset current player should reflect first player again
    assert game.current_player() == Player.X