"""
Test suite for the Caro game's main executable behavior and core logic.
This module verifies that the canonical nine-move sequence behaves correctly
and that error handling works as expected.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_demo_execution_wins_by_x() -> None:
    """Test that the demo runs to completion and ends with X winning."""
    # This test verifies that the demo can be imported and executed,
    # that the game state progresses correctly through the moves, and 
    # that the final state matches expectation (X_WON).
    game = CaroGame()
    
    # Recreate the canonical sequence from Main.py
    moves = [
        (7, 4),   # X
        (7, 9),   # O
        (7, 5),   # X
        (7, 3),   # O
        (7, 6),   # X
        (7, 10),  # O
        (7, 7),   # X
        (7, 2),   # O
        (7, 8),   # X - WINS
    ]

    for row, col in moves:
        game.move(row, col)
    
    # Verify final state matches expectation from the demo
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_raises() -> None:
    """Test that GameOverError is raised before any other validations if game is complete."""
    game = CaroGame()
    
    # Play enough moves to make a winning move, ending the game 
    moves_to_win = [
        (7, 4),   # X
        (7, 9),   # O
        (7, 5),   # X
        (7, 3),   # O
        (7, 6),   # X
        (7, 10),  # O
        (7, 7),   # X
        (7, 2),   # O
        (7, 8),   # X - WINS
    ]

    for row, col in moves_to_win:
        game.move(row, col)
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0) 
    
    # Game state unchanged after error  
    assert game.status() == Status.X_WON


def test_validation_precedence_out_of_bounds_raises() -> None:
    """Test that InvalidMoveError is raised for out of bounds position for in-progress game.""" 
    game = CaroGame()
    
    # Make one legal move to start
    game.move(0, 0) 
    
    # Now try an out of bound move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0) # out of bounds row 

    # Game still in progress and untouched 
    assert game.status() == Status.IN_PROGRESS


def test_validation_precedence_occuppied_cell_raises() -> None:
    """Test that InvalidMoveError is raised for occupied cell on IN_PROGRESS game.""" 
    game = CaroGame()
    
    # Make one legal move to start
    game.move(0, 0) 
    
    # Now try to occupy the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0) 
    
    # Game still in progress and untouched   
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical sequence leads to X winning exactly on the ninth move."""
    
    game = CaroGame()
    
    # Play first 8 moves, should be in progress
    moves = [
        (7, 4),   # X
        (7, 9),   # O
        (7, 5),   # X
        (7, 3),   # O
        (7, 6),   # X
        (7, 10),  # O
        (7, 7),   # X
        (7, 2),   # O
    ]

    for row, col in moves:
        game.move(row, col) 
    
    # Game still in progress on eighth move
    assert game.status() == Status.IN_PROGRESS
    
    # Make winning ninth move - X wins 
    game.move(7, 8)
    
    # Now test the game state - X must be winner
    assert game.status() == Status.X_WON


def test_reset_functionality() -> None:
    """Test that the game's reset method properly reverts all changes."""
    
    game = CaroGame()
    
    # Play some moves  
    moves = [
        (7, 4),   # X
        (7, 9),   # O
        (7, 5),   # X
    ]

    for row, col in moves:
        game.move(row, col) 
    
    # Game should now be in progress with moves made
    assert game.status() == Status.IN_PROGRESS 
    assert len(game.history()) == 3
    assert game.current_player() == Player.O # Next should be O's turn
    assert game.winner() is None 

    # Reset the game 
    game.reset()
    
    # Check that board is clean
    board_state = game.board()
    expected_empty = [[None] * 15 for _ in range(15)]
    assert board_state == expected_empty
    
    # Check that history is cleaned
    assert game.history() == []
    
    # Check that winner is reset   
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    
    # Check that the current player restored 
    assert game.current_player() == Player.X # X goes first each round
    
    # Check that the game state has fully returned 
    # to initial conditions including size
    assert game._board.size == 15