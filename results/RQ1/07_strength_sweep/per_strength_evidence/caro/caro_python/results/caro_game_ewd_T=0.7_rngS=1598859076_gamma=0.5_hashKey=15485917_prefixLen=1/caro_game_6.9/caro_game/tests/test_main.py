""" Automated tests for the Caro game runtime and core behavior.

This module validates the protocol compliance and core functionalities
of the Caro game implementation, including the canonical demonstration
and error conditions.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_run_demo_wiring_and_final_state():
    """Test runtime wiring and canonical final game state."""
    game = run_demo()
    
    # Ensure the final game status matches expectations
    assert game.status() == Status.X_WON
    
    # Ensure the history contains exactly nine moves
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Play until game ends in a win for X
    game.move(7, 3)  # Move 1
    game.move(7, 4)  # Move 2
    game.move(7, 5)  # Move 3
    game.move(7, 6)  # Move 4
    game.move(7, 7)  # Move 5
    game.move(7, 8)  # Move 6
    game.move(7, 9)  # Move 7
    game.move(7, 10)  # Move 8
    game.move(7, 11)  # Move 9 - wins!
    
    # Attempt to make another move, which should now raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)
        
    # History should be unchanged
    assert len(game.history()) == 9


def test_invalid_move_bounds_error():
    """Test invalid move due to out-of-bound coordinates."""
    game = CaroGame()
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row coordinate
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row coordinate
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col coordinate
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row coordinate


def test_invalid_move_occupied_cell_error():
    """Test invalid move due to attempting to occupy already filled cell."""
    game = CaroGame()
    
    game.move(7, 3)  # First move - valid
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Try to occupy same cell - invalid


def test_canonical_win_sequence():
    """Test the exact canonical seven-move horizontal sequence leading to X win."""
    game = CaroGame()
    
    # Play through 8 moves - no win should be achieved yet (even-numbered moves)
    game.move(7, 3)  # Move 1 - X
    game.move(7, 4)  # Move 2 - O  
    game.move(7, 5)  # Move 3 - X
    game.move(7, 6)  # Move 4 - O
    game.move(7, 7)  # Move 5 - X
    game.move(7, 8)  # Move 6 - O  
    game.move(7, 9)  # Move 7 - X
    game.move(7, 10)  # Move 8 - O
    
    assert game.status() == Status.IN_PROGRESS, f"After eight moves, status was expected to be IN_PROGRESS, was: {game.status()}"
    
    game.move(7, 11)  # Move 9 - wins for X
    
    assert game.status() == Status.X_WON

    
def test_reset_behavior():
    """Test the correctness of the reset functionality."""
    game = CaroGame()
    
    game.move(7, 3)  # Move 1
    game.move(7, 4)  # Move 2
    game.move(7, 5)  # Move 3
    game.move(7, 6)  # Move 4  
    
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    expected_board_state = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == expected_board_state  
    
    assert game.current_player() == Player.X, f"After resetting and playing first move, current player expected to be 'X' (first player), was: {game.current_player()}"
    
    game.move(7, 3)  # First move of the restarted game
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O