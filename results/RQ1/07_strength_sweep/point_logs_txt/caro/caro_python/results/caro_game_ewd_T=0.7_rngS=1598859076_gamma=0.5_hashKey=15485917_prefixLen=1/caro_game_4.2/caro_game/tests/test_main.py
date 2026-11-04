"""Automated tests for the Caro game protocol compliance.

These tests verify that the runtime bootstrapping and core game mechanics
work correctly according to the specified protocol.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test runtime wiring and canonical nine-move horizontal win."""
    # Execute the demo and get the final game state
    final_game = run_demo()
    
    # Verify that the final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Verify that the final move was indeed placed by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Make moves until game ends in a win for X
    game.move(7, 4)  # X
    game.move(7, 3)  # O  
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 8)  # X
    game.move(7, 7)  # O
    game.move(7, 10) # X
    game.move(7, 9)  # O
    game.move(7, 11) # X - wins horizontal
    
    # Now attempt to make another move, which should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)
    
    # Ensure game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds
    
    # Try to make a move on an already occupied cell
    game.move(7, 4)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 4)  # Already occupied
    
    # Ensure game state remained unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical nine-move sequence leading to a horizontal X win."""
    game = CaroGame()
    
    # Sequence that leads to a horizontal X win on the ninth move
    sequence = [
        (7, 4),  # X
        (7, 3),  # O  
        (7, 6),  # X
        (7, 5),  # O
        (7, 8),  # X
        (7, 7),  # O
        (7, 10), # X
        (7, 9),  # O
        (7, 11), # X - wins horizontal
    ]
    
    # Execute each move sequentially
    for i, (row, col) in enumerate(sequence):
        game.move(row, col)
        
        # Check intermediate states:
        # First eight moves: game in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # Ninth move: should win for X
        else:
            assert game.status() == Status.X_WON
    
    # Final check
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that the winning move is correctly recorded
    winning_move = game.history()[8]
    assert winning_move.player == Player.X
    assert winning_move.row == 7
    assert winning_move.col == 11


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame()
    
    # Play through some moves to make the game non-trivial
    game.move(7, 4)  # X
    game.move(7, 3)  # O  
    game.move(7, 6)  # X
    
    # At this point we expect IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Now reset
    game.reset()
    
    # Post-reset state check
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is completely empty
    board_snapshot = game.board()
    assert all(all(cell is None for cell in row) for row in board_snapshot)
    
    # Check initial game settings are restored
    assert game._board.size == 15
    assert game._first_player == Player.X
    
    # Play a single move after reset
    game.move(7, 4)  # Should work fine
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_single_print_requirement():
    """Test the single print requirement in Main.py."""
    # This is essentially a smoke test to ensure the demo does not raise errors
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    
    # We don't actually assert anything about the print output since that's 
    # a side effect, but we want to make sure it would succeed without errors
    expected_status_line = f"Status: {final_game.status().value}"
    
    # Just verify that the expected string would result from the protocol behavior
    assert expected_status_line == "Status: X_WON"