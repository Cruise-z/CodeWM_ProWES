"""
Automated tests for the Caro game implementation.

This module tests the core functionality of the Caro game including:
- Runtime wiring and canonical nine-move sequence
- Validation precedence (GameOverError before other validations)
- InvalidMoveError for out-of-bounds and occupied cells
- Canonical nine-move horizontal win
- Reset behavior restoring clean initial state
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the demo runs correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Play the canonical nine-move sequence to win
    moves = [(7, 7), (7, 8), (7, 9), (7, 10), (7, 11), (7, 6), (7, 5), (7, 4), (7, 3)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make a valid move
    game.move(7, 7)
    
    # Try to make another move on the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Sequence that leads to horizontal win for X
    moves = [
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10),
        (7, 11),
        (7, 6),
        (7, 5),
        (7, 4),
        (7, 3),
    ]
    
    # Check game state progression before win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        # Verify no win yet, still in progress
        assert game.status() == Status.IN_PROGRESS
        # Verify moves were recorded correctly
        assert len(game.history()) == i + 1
        # Verify the current player hasn't changed (should still be X)
        assert game.current_player() == Player.X
    
    # Now play the final move which should cause X win
    game.move(7, 3)
    
    # Verify win condition is met
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify final history reflects all moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset method properly restores initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 7)
    game.move(7, 8)
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # X went first, so O's turn
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state has returned to initial
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is clean (all None)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None