"""Automated tests for the Caro game runtime and core behavior.

These tests verify the protocol compliance, core rules, and expected
behaviors of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test runtime wiring and canonical nine-move horizontal X win."""
    # Execute the demo and check the final status
    final_game = run_demo()
    
    # Verify that the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Check that the final move was indeed placed
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends (should win for X)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Ensure game state did not change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a move on an occupied cell
    game.move(7, 3)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Should fail because cell is occupied
        
    # Ensure game state did not change
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_win_sequence():
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play through 8 moves without winning
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check intermediate state
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Now make the winning move
    game.move(7, 11)  # X - wins here
    
    # Check win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Final history should have 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    
    # Check intermediate state
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Check that the state is reset correctly
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None