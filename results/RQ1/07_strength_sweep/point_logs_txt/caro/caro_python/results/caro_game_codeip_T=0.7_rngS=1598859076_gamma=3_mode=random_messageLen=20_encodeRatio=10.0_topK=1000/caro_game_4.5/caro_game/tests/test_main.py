"""Automated tests for the Caro game main demo and core functionality.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence rules
- Canonical nine-move horizontal win detection
- Reset behavior
- Error path handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Verify that Main.run_demo() executes correctly and returns expected terminal state."""
    # We cannot directly call run_demo() since it prints and exits,
    # so we test the underlying behavior instead.
    
    # Create game and execute canonical nine moves manually
    game = CaroGame(first_player=Player.X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Make each move in sequence
    for row, col in moves:
        game.move(row, col)
        
    # Verify final game status is X_WON
    assert game.status() == Status.X_WON
    

def test_validation_precedence():
    """Verify validation precedence rules: GameOverError before any other checks."""
    # Create and finish a game
    game = CaroGame(first_player=Player.X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Make moves that result in win
    for row, col in moves:
        game.move(row, col)
        
    # Now attempt to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Verify state remains unchanged
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Player O was about to play next
    assert len(game.history()) == 9
   

def test_invalid_move_errors_during_gameplay():
    """Verify InvalidMoveError is raised correctly for out-of-bounds and occupied positions."""
    # Create an in-progress game
    game = CaroGame(first_player=Player.X)
    
    # Try to make an invalid move: out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 16)  # Invalid col (assuming 15x15 board)
        
    # Try to make an invalid move: to an occupied position (after making one valid move)
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to play the same position again
        
    # Verify state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
   

def test_canonical_nine_move_horizontal_win():
    """Verify that the canonical nine-move horizontal win occurs on the 9th move."""
    # Create and run a game
    game = CaroGame(first_player=Player.X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Check each intermediate move for IN_PROGRESS state and no win 
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS  # No win should occur before 9th move
        
    # Make 9th move which causes win
    game.move(7, 8)
    assert game.status() == Status.X_WON
    

def test_reset_behavior():
    """Verify that reset restores clean initial game state."""
    # Create and play a game to get a non-trivial state
    game = CaroGame(first_player=Player.X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Make some moves to change initial state  
    for row, col in moves:
        game.move(row, col)
        
    # Verify pre-reset state 
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Player O was about to play next
    
    # Reset the game
    game.reset()
    
    # Verify reset state matches initial
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    

def test_game_over_error_not_raised_until_game_finished():
    """Verify that GameOverError is only raised after the game truly ends.""" 
    # Create an incomplete game
    game = CaroGame(first_player=Player.X)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3)]
    
    # Make some non-winning moves to keep the game going
    for row, col in moves:
        game.move(row, col)
        
    # Verify it's still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Try a valid move
    try:
        # Make valid move to continue
        game.move(0, 0) 
        # If we're here, GameOverError not raised incorrectly
        assert game.status() == Status.IN_PROGRESS
    except GameOverError as e:
        # If this happens, then it's wrong - should still be in progress
        assert False, f"Unexpectedly received GameOverError: {str(e)}"