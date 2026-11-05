"""Automated tests verifying Caro game runtime wiring and core behavior."""

import pytest
from typing import List

# Import from the caro package
from caro import (
    CaroGame,
    Player,
    Status,
    Move,
    InvalidMoveError,
    GameOverError,
)

# Import main functionality
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Verify runtime wiring and that canonical nine-move sequence results in X_WIN."""
    game = run_demo()
    
    # Final state after nine moves should be X_WON
    assert game.status() == Status.X_WON

    # History should contain exactly nine moves 
    assert len(game.history()) == 9

    # The final move in the history should be the winning one
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11 
    assert last_move.player == Player.X


def test_validation_precedence():
    """Ensure GameOverError is raised before other validations on finished games.""" 
    game = run_demo() # Creates a game ending in X_WIN
    
    # Should fail immediately due to GameOverError - before checking bounds or occupancy  
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Validate that InvalidMoveError properly raised for out of bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0) # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1) # Negative col 
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15) # Out of upper bound column 
    
    # Make one valid move (so the cell at (7,7) becomes occupied)
    game.move(7, 7)  
    
    # Now try placing another stone in the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7) # Already occupied cell
    
        
def test_canonical_nine_move_horizontal_win():
    """Confirm horizontal win occurs precisely on the ninth (canonical) move."""
    game = CaroGame(first_player=Player.X)
    sequence = [
        (7, 7),  # Move 1: X 
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X 
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X 
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X 
        (7, 3),  # Move 8: O
        # Move 9 should be winning: X plays (7,11) 
    ]

    for i, (r,c) in enumerate(sequence):
        game.move(r, c)
        
        # Assert no win occurs before the ninth turn 
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play ninth (winning) move  
    game.move(7, 11)
    assert game.status() == Status.X_WON  # Should win now
    assert game.winner() == Player.X


def test_reset_behavior_restores_initial_state():
    """Ensure calling reset puts board in clean starting configuration."""
    game = run_demo() # Start in final win state
    
    # Reset should clear board and history
    game.reset()
        
    # Board should be completely empty
    board_snapshot = game.board()
    for row in board_snapshot: 
        assert all(cell is None for cell in row)
            
    # History should be cleared
    assert game.history() == []
       
    # Current Player should be restored to first player (X by default)
    assert game.current_player() == Player.X
    
    # Should report IN_PROGRESS status
    assert game.status() == Status.IN_PROGRESS
    
    # Should report no winner
    assert game.winner() is None