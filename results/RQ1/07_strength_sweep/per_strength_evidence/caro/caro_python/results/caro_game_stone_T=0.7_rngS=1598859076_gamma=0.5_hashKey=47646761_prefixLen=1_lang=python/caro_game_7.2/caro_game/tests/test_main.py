"""
Automated tests for the Caro game main module and canonical behaviors.

This module ensures that the runtime entry point Main.py correctly
executes the canonical nine-move sequence and demonstrates expected
game behavior under various conditions.
"""

import pytest

from.caro import CaroGame, Player, Status
from.caro.errors import InvalidMoveError, GameOverError
fromMain import run_demo


def test_runtime_wiring():
    """
    Verify that Main.py can import and execute the canonical demo successfully.
    
    This test checks that:
    - Main.py can import necessary modules without errors
    - run_demo function completes without exception
    - Final game status is X_WON as expected
    - Final winner is Player.X
    """
    final_status, final_winner = run_demo()
    
    assert final_status == Status.X_WON
    assert final_winner == Player.X


def test_validation_precedence():
    """
    Ensure validation order is respected: GameOverError before any other checks.
    
    This covers the rule where if a game is completed (won/drawn),
    no other checks are done and GameOverError is raised instead.
    """
    game = CaroGame()
    
    # Complete a game with X win
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),
        (7, 4), (7, 3), (7, 2), (7, 1)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by X, verify final status
    assert game.status() == Status.X_WON
    
    # Trying a move at this point should raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 0)
    
    assert "Cannot make a move in a completed game" in str(excinfo.value)


def test_invalid_move_out_of_bounds():
    """
    Validate that moves outside of board bounds raise InvalidMoveError.
    
    This should happen even on an IN_PROGRESS game, regardless 
    of the cell content.
    """
    game = CaroGame()
    
    # Outside upper left bound
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(-1, 0)
    
    assert "out of board bounds" in str(excinfo.value)
    
    # Outside upper right bound  
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 15)
    
    assert "out of board bounds" in str(excinfo.value)
    
    # Outside lower right bound
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(15, 15)
    
    assert "out of board bounds" in str(excinfo.value)


def test_invalid_move_occupied_cell():
    """
    Validate that moves to occupied cells raise InvalidMoveError.
    
    This check should happen even if board is in_progress.
    """
    game = CaroGame()
    
    game.move(7, 5)  # X makes a move
    
    # Trying the same spot should fail
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(7, 5)
    
    assert "already occupied" in str(excinfo.value)


def test_canonical_horizontal_nine_move_win():
    """
    Execute the canonical nine-move sequence and verify win condition.
    
    This replicates exactly what happens in run_demo but verifies:
    - Game proceeds as normal until the 9th move
    - The 9th move produces a horizontal win for X
    - Game status changes to X_WON at the 9th move
    """
    game = CaroGame()
    
    moves = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 3),  # X
        (7, 2),  # O
        (7, 1),  # X - Should win here
    ]
    
    expected_states = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON  # Final move makes 5 in a horizontal line
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == expected_states[i], f"Failed at move {i}: expected {expected_states[i]}, got {game.status()}"
    
        # Winner should be set after last move
        if i == len(moves) - 1:
            assert game.winner() == Player.X


def test_reset_behavior():
    """
    Validate the reset mechanism correctly reverts state.
    
    This includes:
    - Clear empty board (all cells None)
    - Clear history list
    - Clear winner (None)
    - Return status to IN_PROGRESS
    - Set current player to original first player
    """
    game = CaroGame()
    
    moves = [
        (7, 5), (7, 6), (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    game.reset()  # Reset the state
    
    # Board should be empty
    matrix = game.board() 
    
    for row in range(len(matrix)):
        for col in range(len(matrix[row])): 
            assert matrix[row][col] is None, f"Cell {row},{col} was not reset to None"

    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Game status back to in_progress
    assert game.status() == Status.IN_PROGRESS

    # Current player should be first player (X)
    assert game.current_player() == Player.X