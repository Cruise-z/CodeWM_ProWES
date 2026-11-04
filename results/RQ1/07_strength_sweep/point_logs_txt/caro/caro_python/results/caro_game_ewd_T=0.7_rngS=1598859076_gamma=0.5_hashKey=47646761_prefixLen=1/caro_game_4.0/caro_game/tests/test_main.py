"""
Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for InvalidMoveError and GameOverError
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X won)
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Complete a winning sequence for X
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by X, so attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Verify the state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bound moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move outside the board (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Verify the state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Try to make a move outside the board (row beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Verify the state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Try to make a move outside the board (column -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Verify the state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Try to make a move outside the board (column beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied_cell():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make first move successfully
    game.move(0, 0)
    
    # Verify the state reflects the move
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Next player should be O
    
    # Try to make a second move at the same position, should fail
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify the state remains unchanged
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS

    
def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win for X."""
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Execute the canonical sequence step-by-step
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4),  # X places at (0, 4) - completes line of 5, X wins
    ]
    
    # Verify that no win occurs before the 9th move
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move for testing intermediate state
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Execute the final move that results in a win
    game.move(0, 4)  # X wins with the 9th move
        
    # Verify the win condition was triggered
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset() properly restores the game to initial state."""
    game = CaroGame()
    
    # Perform some moves to create state
    moves = [
        (0, 0),  # X places at (0, 0)
        (1, 0),  # O places at (1, 0)
        (0, 1),  # X places at (0, 1)
        (1, 1),  # O places at (1, 1)
        (0, 2),  # X places at (0, 2)
        (1, 2),  # O places at (1, 2)
        (0, 3),  # X places at (0, 3)
        (1, 3),  # O places at (1, 3)
        (0, 4),  # X places at (0, 4) - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has reached terminal state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify reset restored pristine initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X