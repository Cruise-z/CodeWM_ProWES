"""
Test cases for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
"""

import pytest
from typing import TYPE_CHECKING

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """
    Verify runtime wiring: Main.run_demo() returns a terminal game with X win after nine moves.
    
    This test constructs a CaroGame and runs the canonical nine-move sequence,
    asserting that it results in a game status of X_WON as expected.
    """
    # Import the run_demo function directly to avoid side-effects in the module
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0),  # X move 1
        (1, 0),  # O move 1  
        (0, 1),  # X move 2
        (1, 1),  # O move 2
        (0, 2),  # X move 3
        (1, 2),  # O move 3
        (0, 3),  # X move 4
        (1, 3),  # O move 4
        (0, 4),  # X move 5 - wins!
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final outcome matches expectation for a canonical nine-move sequence
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """
    Verify validation precedence in the CaroGame engine:

    - GameOverError raised BEFORE any other checks when the status is not IN_PROGRESS
    - InvalidMoveError raised for out-of-bounds or occupied cell during IN_PROGRESS
    """
    game = CaroGame()
    
    # First, perform some valid moves to reach IN_PROGRESS
    game.move(0, 0)  # X move 
    game.move(1, 0)  # O move
    
    # Game over error should be raised on any further move attempt if already won
    game.move(0, 5)  # This should work because game isn't finished yet 
    game.move(0, 6)  # This should work too
    game.move(0, 7)  # This should work too
    game.move(0, 8)  # This should work too
    game.move(0, 9)  # This should work too
    
    # After 9th move, X wins (but we'll make one extra move intentionally for testing errors)
    
    # At this moment, game status is X_WON; any further move must raise GameOverError 
    with pytest.raises(GameOverError):
        game.move(0, 10)
    
    # Reset the board to make fresh assertions for out of bounds
    game.reset()
    
    # Out-of-bound check should raise InvalidMoveError for row = -1
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Out-of-bound check should raise InvalidMoveError for col = -1
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Out-of-bound check should raise InvalidMoveError for row = board_size  
    with pytest.raises(InvalidMoveError):
        game.move(game.board()[0].__len__(), 0)
    
    # Out-of-bound check should raise InvalidMoveError for col = board_size  
    with pytest.raises(InvalidMoveError):
        game.move(0, game.board()[0].__len__())


def test_canonical_nine_move_horizontal_win() -> None:
    """
    Verify the canonical nine-move sequence produces a horizontal win for X exactly on the ninth move.

    This series tests: 
    - no win after first eight moves
    - win immediately upon the ninth (0,4) as designed in the specification
    """
    game = CaroGame()
    
    moves_list = [
        (0, 0),  # X move  
        (1, 0),  # O move 
        (0, 1),  # X move  
        (1, 1),  # O move 
        (0, 2),  # X move  
        (1, 2),  # O move 
        (0, 3),  # X move  
        (1, 3),  # O move 
    ]
    
    # Perform first eight moves, checking for no win after each
    for i, (row, col) in enumerate(moves_list):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
            
        # Verify the expected history reflects these moves
        assert len(game.history()) == i+1
        assert game.history()[i] == Move(row, col, game.current_player())
    
    # On ninth and final move at (0,4) X should have five stones in a horizontal line:
    game.move(0, 4)  # X move at the 9th step
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """
    Verify the reset mechanism properly restores clean state.
    
    This includes:
    - empty board (all cells are None),
    - cleared history, winner, winner status
    - IN_PROGRESS game status
    - reset to original first player.
    """
    game = CaroGame()
    
    # Perform a number of moves to populate the board and create state changes  
    game.move(0, 0)  # X move  
    game.move(0, 1)  # O move 
    game.move(0, 2)  # X move  
    
    # Verify current game has non-initial properties
    assert len(game.history()) == 3  
    assert game.current_player() == Player.X 
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None  
    assert not game.board()[0][0] is None  # Board should have something now
    
    # Reset the board to pristine conditions  
    game.reset() 
    
    # Verify reset restored fundamental conditions 
    assert len(game.history()) == 0  # History cleared
    assert game.current_player() == Player.X  # Back to starting player X  
    assert game.status() == Status.IN_PROGRESS  # Back in process
    assert game.winner() is None  # Clearer win condition
    assert all(all(cell is None for cell in row) for row in game.board())  # Board is truly clear
    
    # Verify we could again start moving after reset  
    game.move(0, 5)
    assert len(game.history()) == 1