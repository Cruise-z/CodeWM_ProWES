""" Automated tests for Caro game Main.py and core functionality.

These tests verify:
- Runtime wiring and demo execution
- Core game mechanics: validation precedence, win detection, reset behavior
- Error conditions: GameOverError and InvalidMoveError
"""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import GameOverError as ExternalGameOverError
from caro.types import Player as ExternalPlayer, Status as ExternalStatus


def test_runtime_wiring_and_demo_execution():
    """Verify Main.py runs correctly and produces expected result."""
    # Run the demo as in Main.py
    final_game = run_demo()
    
    # Verify game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify last move was X in expected position
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 6


def test_validation_precedenceGameOverBeforeOtherChecks():
    """Verify GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a terminal state (X wins)
    moves = [(7, 2), (6, 2), (7, 3), (6, 3), (7, 4), (6, 4), (7, 5), (6, 5), (7, 6)]
    for row, col in moves:
        game.move(row, col)

    # Verify game is now won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Previous state unchanged  
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalidmoveerror_outside_bounds_during_progress():
    """Verify InvalidMoveError for out-of-bounds move on an IN_PROGRESS game."""
    game = CaroGame()

    # Trying to move outside board bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, -1) 

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Make valid first move so game continues (not GameOver yet)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Now try out-of-bounds again - still InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)


def test_invalidmoveerror_occupancy_check_during_progress():
    """Verify InvalidMoveError for occupied position on an IN_PROGRESS game."""   
    game = CaroGame()

    # Make valid first two moves 
    game.move(7, 7)  # X
    game.move(7, 6)  # O
    
    # Trying to claim an occupied spot fails with InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # already taken by X
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # already taken by O
    
    # Check that game state unchanged after failed attempt
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.history()[0].player == Player.X
    assert game.history()[1].player == Player.O
  

def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move sequence results in X winning on 9th move."""
    game = CaroGame()

    # Define the exact canonical nine-move sequence to produce horizontal win for X
    moves = [
        (7, 2),  # X first
        (6, 2),  # O second  
        (7, 3),  # X third
        (6, 3),  # O fourth
        (7, 4),  # X fifth
        (6, 4),  # O sixth
        (7, 5),  # X seventh
        (6, 5),  # O eighth
        (7, 6),  # X ninth - causes win
    ]
    
    # Play through each move and verify intermediate states
    for i, (row, col) in enumerate(moves):
        
        if i < 8:  # All moves before final should be valid and not win
            game.move(row, col)
            
            # Check game continues progressing - no win yet
            assert game.status() == Status.IN_PROGRESS
            
            # Check move history updated 
            assert len(game.history()) == i + 1
        
        else:  # Ninth move is final and causes win
            game.move(row, col) 
            
            # Check final outcome
            assert game.status() == Status.X_WON  
            assert game.winner() == Player.X
            
            # Check final move was recorded
            final_history = game.history() 
            assert len(final_history) == 9
            
            # Check final move was X in expected spot
            final_move = final_history[-1]
            assert final_move.row == row
            assert final_move.col == col
            assert final_move.player == Player.X


def test_reset_behavior():
    """Verify reset() properly reinitializes game to clean state."""
    game = CaroGame()

    # Make several moves to put game into progress state
    moves = [(7, 2), (6, 2), (7, 3), (6, 3), (7, 4)] 
    for row, col in moves:
        game.move(row, col)

    # Check pre-reset state
    original_history = game.history()  
    original_board = game.board()
    original_status = game.status()
    original_winner = game.winner()
    original_current_player = game.current_player()

    # Reset game
    game.reset()
   
    # Check that game returned to initial conditions  
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # first player defaults back
    assert len(game.history()) == 0
    assert all(all(cell is None for cell in row) for row in game.board())

    # Check the history and board have been cleared/reset
    new_board = game.board()
    new_history = game.history() 
    
    # Ensure board matrix has new references (not the same objects)
    assert new_board != original_board
    # And is fully cleared (no pieces left)
    assert all(all(square is None for square in line) for line in new_board)
    # And matches expected dimensions (default 15x15)
    assert len(new_board) == 15
    assert all(len(row) == 15 for row in new_board)
    # And history has cleared (not the same list)
    assert new_history != original_history


def test_imports_and_api_compatibility():
    """Verify correct imports are usable in test environment"""
    # All modules imported without error
    
    # Can access core API components from main package imports 
    from caro import CaroGame
    from caro import Player
    from caro import Status  
    from caro import Move 
    from caro import InvalidMoveError
    from caro import GameOverError
    
    # Can access them as direct members of respective modules too  
    from caro.errors import GameOverError as DirectGameOverError
    from caro.types import Player as DirectPlayer, Status as DirectStatus
    
    # All should work together properly
    g = CaroGame()  
    g.move(7, 7)
    g.move(7, 6)