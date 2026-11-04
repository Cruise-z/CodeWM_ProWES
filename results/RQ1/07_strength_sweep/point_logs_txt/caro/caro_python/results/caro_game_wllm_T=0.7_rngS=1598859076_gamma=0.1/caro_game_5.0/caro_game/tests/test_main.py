"""Automated tests for the Caro game runtime and core logic."""

import sys
from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that runtime wiring works and canonical sequence leads to X win."""
    # Capture stdout to verify single print
    import io
    import contextlib
    
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    
    output = f.getvalue().strip()
    
    # Should print exactly one line with Status: X_WON
    assert output == "Status: X_WON"


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # First, make a move to put us in progress
    game.move(7, 6)
    
    # Now make another move to get to X_WON
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # This should win for X

    # At this point, game should be over and raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Any further move should fail

    # Verify the actual winning state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied."""
    game = CaroGame()
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
    
    # Test occupied cell (make first move to occupy cell (7,6))
    game.move(7, 6)
    
    # Try to occupy same cell again
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
    
    # Game should still be IN_PROGRESS 
    assert game.status() == Status.IN_PROGRESS
    
    # With game state unchanged, try again: should get same error  
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that 9 move sequence correctly produces victory for X on 9th move."""
    # Reset board each time
    game = CaroGame()
    
    # Move sequence that should win on 9th
    moves = [
        (7, 6),   # X
        (6, 6),   # O
        (7, 7),   # X  
        (6, 7),   # O
        (7, 8),   # X
        (6, 8),   # O
        (7, 9),   # X
        (6, 9),   # O
        (7, 10),   # X -> This should win!
    ]
    
    # Step through until penultimate move to check no premature win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # None of these intermediate moves should end game 
        assert game.status() == Status.IN_PROGRESS
    
    # Last move to trigger win
    game.move(7, 10)  
    
    # At 9th turn, X should win horizontally
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
  

def test_reset_behavior() -> None:
    """Test reset restores clean initial state.""" 
    game = CaroGame()
    
    # Play some moves  
    moves = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Reset board state should show empty cells, not populated from prior game
    board_state = game.board()
    
    # Full empty board state expected - no cell occupied except initial None
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            # All board positions initialized to None in a fresh board 
            assert board_state[row][col] is None 

    # Reset player settings also should show defaults
    assert game.current_player() == Player.X  # X as first player always default 
    assert game.status() == Status.IN_PROGRESS 
    assert game.winner() is None
      
    # Reset history should now also be empty  
    assert len(game.history()) == 0
    
    # Reset board state has real board reset with full-size grid at correct size
    assert len(board_state) == 15
    assert len(board_state[0]) == 15