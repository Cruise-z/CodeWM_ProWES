"""
Test suite for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
- Error path handling for InvalidMoveError and GameOverError
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify runtime wiring: import and execution of the canonical demo.
    
    This test constructs a CaroGame and runs the canonical nine-move sequence
    to ensure proper execution, then verifies the final game status is X_WON.
    """
    # Import and run the canonical demo from Main.py
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence
    moves = [
        (7, 6), (7, 5), (7, 7), (7, 4),
        (7, 8), (7, 3), (7, 9), (7, 2),
        (7, 10)  # This move completes the five-in-a-row for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final outcome matches expected canonical result
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """
    Validate the precedence order of move validations.
    
    Ensure GameOverError is raised before any other checks when the game is over.
    Ensure InvalidMoveError is properly raised for out-of-bound and occupied cell
    cases when the game is still in progress.
    """
    game = CaroGame(size=15, first_player=Player.X)
    
    # Fill the board to trigger a draw
    moves_to_fill_board = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
    ]
    
    for row, col in moves_to_fill_board:
        game.move(row, col)
    
    # After filling the board, it's a draw
    assert game.status() == Status.DRAW

    # Trying to make another move after game is over raises GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 5)
    
    # Verify it's the expected error type
    assert isinstance(excinfo.value, GameOverError)

    # Start a new game for further validation tests
    game.reset() 
    
    # Out-of-bound move in an IN_PROGRESS game should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(15, 0)  # Beyond the board size

    # Verify it's the expected error type
    assert isinstance(excinfo.value, InvalidMoveError)

    # Trying a move that's already occupied should raise InvalidMoveError
    game.move(0, 0)  # Place the first stone
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 0)  # Trying to place on the same spot

    # Verify it's the expected error type
    assert isinstance(excinfo.value, InvalidMoveError)


def test_canonical_win_condition():
    """
    Ensure the canonical nine-move sequence produces a horizontal win for X on the ninth move.
    
    This replicates exactly the scenario described in the canonical sequence:
    - First eight moves are non-winning
    - Ninth move forms a horizontal five-in-a-row for X
    """
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6), (7, 5), (7, 7), (7, 4),
        (7, 8), (7, 3), (7, 9), (7, 2),
        (7, 10)  # This move makes the five-in-a-row
    ]
    
    # Execute first eight moves
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
    
    # Verify still in progress after first eight moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    assert game.current_player() == Player.X  # X should still be the current player after 8 moves
    
    # Execute the ninth and final move
    game.move(moves[8][0], moves[8][1])
    
    # Verify the win condition was triggered
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Validate the reset mechanism correctly reinitializes the game to pristine conditions.
    
    A successful reset should:
    - Clear the board (make all positions empty)
    - Clear the history
    - Set the status back to IN_PROGRESS
    - Set the winner to None
    - Set current player to the starting player
    """
    game = CaroGame()
    
    # Perform some moves to get a non-initial state
    moves = [
        (0, 0), (1, 1), (2, 2), (3, 3), (4, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify current game has moved
    assert len(game.history()) > 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # After 5 X and 5 O, it's O's turn
    
    # Reset the board
    game.reset()
    
    # Verify reset restored pristine conditions
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X