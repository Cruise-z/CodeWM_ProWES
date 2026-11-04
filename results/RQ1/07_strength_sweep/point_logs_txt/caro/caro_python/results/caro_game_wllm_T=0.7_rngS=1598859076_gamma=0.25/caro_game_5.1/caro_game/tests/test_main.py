"""
Test suite for the Caro game main module and canonical behavior.
This module verifies the runtime wiring, core rules, and expected behaviors
of the canonical nine-move demonstration.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo runs correctly and ends with X_WON status."""
    # GIVEN the demo is run
    final_game = run_demo()
    
    # THEN the game should have X as the winner
    assert final_game.winner() == Player.X
    # AND the game should be in X_WON status
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # GIVEN a completed game (X_WON)
    game = run_demo()
    
    # WHEN trying to make another move
    # THEN GameOverError is raised immediately
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied positions."""
    # GIVEN an in-progress game 
    game = CaroGame()
    
    # WHEN making an out-of-bounds move
    # THEN InvalidMoveError is raised  
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # GIVEN an occupied cell
    game.move(0, 0)  # Make a valid move
    
    # WHEN making a move to the same occupied cell
    # THEN InvalidMoveError is raised 
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical sequence that produces a horizontal win on the 9th move."""
    # GIVEN fresh game state
    game = CaroGame()
    
    # WHEN playing the canonical sequence step-by-step:
    # Move 1: X at (7,0) 
    game.move(7, 0)
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    
    # Move 2: O at (7,1)
    game.move(7, 1)
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    
    # Move 3: X at (7,2)
    game.move(7, 2)
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    
    # Move 4: O at (7,3)
    game.move(7, 3)
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    
    # Move 5: X at (7,4) 
    game.move(7, 4)
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    
    # Move 6: O at (7,5)
    game.move(7, 5)
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    
    # Move 7: X at (7,6)
    game.move(7, 6)
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    
    # Move 8: O at (7,7) 
    game.move(7, 7)
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    
    # Move 9: X at (7,8) - Creates a line of 5 and should win 
    game.move(7, 8)
    assert game.winner() == Player.X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the game correctly resets to initial conditions."""
    # GIVEN a completed game 
    game = run_demo()
    
    # WHEN the game is reset
    game.reset()
    
    # THEN the board should be empty (no moves made) 
    board_state = game.board()
    expected_empty = [[None] * 15 for _ in range(15)]
    assert board_state == expected_empty
    
    # AND there should be no move history  
    assert game.history() == []
    
    # AND there should be no winner
    assert game.winner() is None
    
    # AND the game should be in progress again
    assert game.status() == Status.IN_PROGRESS
    
    # AND the current player should be the first player (X)
    assert game.current_player() == Player.X