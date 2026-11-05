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


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that Main.run_demo() returns a game with X_WON status after nine moves."""
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is O (since X just won)
    assert final_game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # First make a legal move
    game.move(7, 7)
    
    # Win the game with a horizontal line
    game.move(7, 6)
    game.move(7, 8)
    game.move(7, 5)
    game.move(7, 9)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError (not InvalidMoveError)
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that moves outside the board raise InvalidMoveError."""
    game = CaroGame()
    
    # Try moving out of bounds (negative coordinate)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try moving out of bounds (beyond max coordinate)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_invalid_move_occupied_cell() -> None:
    """Test that moves on occupied cells raise InvalidMoveError."""
    game = CaroGame()
    
    # Occupy a cell with X
    game.move(7, 7)
    
    # Trying to occupy the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify game state remains unchanged
    assert game.board()[7][7] == Player.X
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves to change state
    game.move(7, 7)
    game.move(7, 6)
    
    # Verify game has moved from initial state
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset restored original state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None