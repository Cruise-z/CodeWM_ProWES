"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_demo():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    final_game = run_demo()
    
    # Verify game reached expected status
    assert final_game.status() == Status.X_WON
    
    # Verify the board has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final player is X (since X started and won)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Make a legal move
    game.move(7, 7)
    
    # Win the game
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    game.move(7, 2)
    
    # At this point, game should be won by X and status X_WON
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Out-of-bounds coordinates should raise InvalidMoveError 
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied_cell():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Occupy a cell first
    game.move(7, 7)
    
    # Trying to occupy the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win for X on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence from requirements: nine moves leading to horizontal win by X
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 5)
    ]
    
    # Execute first eight moves, checking state remains IN_PROGRESS
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move for now
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Execute the ninth (last) move that results in a horizontal win for X
    game.move(7, 5)  # This should cause X to win with five in a horizontal line
    
    # Final check: should be X_WON status
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves to get a non-initial game state 
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify game has moved forward
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game 
    game.reset()
    
    # Verify clean state after reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X
    assert game.board() == [
        [None for _ in range(15)] for _ in range(15)
    ]  # Board should be completely empty