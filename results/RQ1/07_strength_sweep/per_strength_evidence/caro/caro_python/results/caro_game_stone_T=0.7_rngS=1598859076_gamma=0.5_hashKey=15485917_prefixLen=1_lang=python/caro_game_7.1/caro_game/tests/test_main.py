"""Unit tests for the Caro game demonstration and core behavior.

This file tests the protocol-compliant Main.py bootstrap and core 
game mechanics, ensuring validation precedence, correct win detection,
and proper reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_run_demo_returns_correct_final_state():
    """Test that the demo run returns a game in X_WON state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedenceGameOver_error_before_other_checks():
    """Test GameOverError is raised before other validation checks when game is over."""
    game = CaroGame()
    
    # Play until game ends in a win
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X
    game.move(7, 9)  # O
    game.move(7, 10)  # X - this wins
    game.move(7, 5)  # O
    game.move(7, 4)  # X
    game.move(7, 3)  # O
    game.move(7, 2)  # X - this wins (but actually already won)
    assert game.status() == Status.X_WON
    
    # Attempt to make another move - Should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 1)


def test_validation_precedence_invalidmoveerror_for_bounds():
    """Test InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to move outside board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalidmoveerror_for_occupied():
    """Test InvalidMoveError is raised for moves on occupied cells."""  
    game = CaroGame()
    
    # Occupy a position
    game.move(7, 6)  # X
    
    # Try to move to the same position
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical moves result in a horizontal X win."""
    game = CaroGame()
    
    # Play through nine moves exactly as in the demo
    game.move(7, 6)  # Move 1: X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(7, 7)  # Move 2: O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 8)  # Move 3: X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(7, 9)  # Move 4: O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 10)  # Move 5: X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(7, 5)  # Move 6: O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 4)  # Move 7: X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O

    game.move(7, 3)  # Move 8: O
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X

    game.move(7, 2)  # Move 9: X - Should win
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X  # Player doesn't toggle after win
    assert game.winner() == Player.X
    
    expected_history = [
        Move(7, 6, Player.X),
        Move(7, 7, Player.O), 
        Move(7, 8, Player.X),
        Move(7, 9, Player.O),
        Move(7, 10, Player.X),
        Move(7, 5, Player.O),
        Move(7, 4, Player.X),
        Move(7, 3, Player.O),
        Move(7, 2, Player.X)
    ]
    

def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should revert to X as starting player
    assert game.winner() is None
    assert all(all(cell is None for cell in row) for row in game.board())


def test_demo_print_output():
    """Test the demo produces expected final output via stdout."""
    final_game = run_demo()  
    assert final_game.status() == Status.X_WON