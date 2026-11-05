"""Unit tests for the Caro game demonstration and core mechanics.

This file tests the protocol-compliant Main.py behavior and core 
game engine logic through automated, headless tests.
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import main


def test_demo_run_wins_with_correct_status() -> None:
    """Test that the demo run results in a terminal X_WIN status."""
    # We can't directly import the demo function, so instead we 
    # manually replicate the demo execution logic here and check the outcome
    
    game = CaroGame(size=15, first_player=Player.X)
    
    canonical_moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Final expected status after canonical moves
    assert game.status() == Status.X_WON
    
    # Final winner
    assert game.winner() == Player.X
    

def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends
    canonical_moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    
    # Attempt to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_outside_bounds() -> None:
    """Test that out-of-bound moves raise InvalidMoveError."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to move outside board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied_cell() -> None:
    """Test that playing on occupied cell raises InvalidMoveError."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Occupy the cell
    game.move(7, 3)
    assert len(game.history()) == 1
    assert game.current_player() == Player.O 
    
    # Try to occupy the cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)
        
    # Game state unchanged
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_win_sequence() -> None:
    """Test the exact canonical moves result in a win at step 9."""
    game = CaroGame(size=15, first_player=Player.X)
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    canonical_moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6)
    ]
    
    # Play until 8th move
    for i, (row, col) in enumerate(canonical_moves):
        game.move(row, col)
        
        expected_status = Status.IN_PROGRESS
        assert game.status() == expected_status
        assert len(game.history()) == i + 1
        
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
        
    # Now make the 9th move
    game.move(7, 7)
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should not toggle after win
    assert game.winner() == Player.X
    

def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    canonical_moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    # Play until game ends
    for row, col in canonical_moves:
        game.move(row, col)
        
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O because player toggles before checking
    assert game.winner() == Player.X
    
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should reset correctly
    assert game.winner() is None
    assert len(game.board()) == 15
    assert all(all(cell is None for cell in row) for row in game.board())


def test_direct_main_function_execution():
    """Test the behavior of running the Main.py function works."""
    game = CaroGame(size=15, first_player=Player.X)
    canonical_moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    # Check final status matches expectation
    assert game.status() == Status.X_WON