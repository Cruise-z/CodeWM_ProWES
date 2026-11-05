"""Tests for the Caro game demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo runs correctly and ends with X_WIN after nine moves."""
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify exactly nine moves were recorded
    assert len(final_game.history()) == 9
    
    expected_moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10),
        (7, 11)
    ]
    
    actual_moves = [(move.row, move.col) for move in final_game.history()]
    assert actual_moves == expected_moves


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before other validation checks if game is finished."""
    game = CaroGame()
    
    # Play moves to get to a winning state
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by X at this point
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting another move after game is won should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_validation_precedence_invalid_moves():
    """Test InvalidMoveError is correctly raised for various invalid scenarios on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Test move on an occupied position
    game.move(7, 3)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Same cell again
    
    # Test move with out of bounds row
    with pytest.raises(InvalidMoveError):
        game.move(-1, 3)  # Invalid: row too low
    with pytest.raises(InvalidMoveError):
        game.move(15, 3)  # Invalid: row too high (15 is not allowed, valid indices are 0-14)
    
    # Test move with out of bounds column
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Invalid: column too low
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Invalid: column too high (15 is not allowed, valid indices are 0-14)


def test_canonical_nine_move_horizontal_win():
    """Test the precise nine move sequence results in an X win on move nine."""
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10),
        (7, 11)
    ]
    
    game = CaroGame()
    
    for i, (row, col) in enumerate(moves, 1):
        game.move(row, col)
        
        if i < 9:
            # Game shouldn't have ended before ninth move
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            # Ninth (final) move triggers win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior():
    """Test the reset method properly resets game to initial state."""
    original_first_player = Player.O
    original_size = 12  # Different from default to verify reset handles it
    
    initial_history = None
    initial_status = None
    initial_player = None
    
    def capture_initial_state():  # Capture pre-reset state
        game = CaroGame(size=original_size, first_player=original_first_player)
        game.move(7, 3)  # Play a dummy move
        nonlocal initial_history, initial_status, initial_player
        initial_history = game.history()
        initial_status = game.status()
        initial_player = game.current_player()
        return game
    
    restored_game = capture_initial_state()
    
    # Verify pre-reset state
    assert len(initial_history) == 1
    assert initial_status == Status.IN_PROGRESS
    assert initial_player == Player.O
    assert restored_game.board()[7][3] == Player.X
    
    restored_game.reset()  # Reset game
    
    # Verify that after reset:
    # 1. History is cleared
    assert len(restored_game.history()) == 0
    # 2. Status is set correctly
    assert restored_game.status() == Status.IN_PROGRESS
    # 3. Winner is cleared
    assert restored_game.winner() is None
    # 4. Player is set correctly (back to original first)
    assert restored_game.current_player() == original_first_player
    # 5. The internal grid is cleared
    board = restored_game.board()
    assert all(cell is None for row in board for cell in row)
    # 6. The size is the default (12 in this test case)
    assert len(board) == 12
    assert len(board[0]) == 12