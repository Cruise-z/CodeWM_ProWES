"""
Automated tests for the canonical Caro game demo and core game logic.

This file contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo() 
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that Main.run_demo() produces a game ending in X_WIN after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations on finished games."""
    game = run_demo()  # Creates game in X_WON state
    
    # Should raise GameOverError before even checking bounds
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Should also raise GameOverError for out of bounds moves
    game2 = run_demo()  # Reset to get fresh game
    with pytest.raises(GameOverError):
        game2.move(16, 0)  # Out of bounds


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to an X win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Make first 8 moves, none should result in a win
    for i, (r, c) in enumerate([
        (7, 7),  # Move 1
        (7, 6),  # Move 2  
        (7, 8),  # Move 3
        (7, 5),  # Move 4
        (7, 9),  # Move 5
        (7, 4),  # Move 6
        (7, 10), # Move 7
        (7, 3)   # Move 8
    ]):
        game.move(r, c)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Validate the history is properly accumulated
        assert game.history()[i].row == r
        assert game.history()[i].col == c
        assert game.history()[i].player == (Player.X if i % 2 == 0 else Player.O)
    
    # On the ninth (_final) move, we should get a WIN
    game.move(7, 11)  # Move 9 - X wins horizontally
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
  

def test_reset_behavior():
    """Test that reset cleans board, history, and restores game to initial state.""" 
    game = run_demo()  # Get a game in X_WIN state
    
    game.reset()
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for cell in range(len(board_snapshot[row])):
            assert board_snapshot[row][cell] is None

    # History should be cleared
    assert game.history() == []
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should default to first player
 

def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out of bound and occupied moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Test out of bound move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(16, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col

    with pytest.raises(InvalidMoveError):
        game.move(0, 16)  # Invalid col

    # Test move onto occupied cell
    game.move(7, 7)  # Valid, first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Invalid, occupied cell
    
    assert game.status() == Status.IN_PROGRESS  # Should not have changed
    assert game.current_player() == Player.O  # Should switch to O
    assert game.history() == [Move(7, 7, Player.X)]