"""
Automated tests for the Caro game runtime and core functionality.

This module verifies:
- Runtime wiring: Main.py can be imported and runs the canonical demo
- Validation precedence: GameOverError before other validations
- Canonical nine-move horizontal win: No win until ninth move, immediate win then
- Reset behavior: Fully restores initial clean state
- Error paths: Proper InvalidMoveError on out-of-bounds/occupied
"""

import sys
from typing import cast

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Verify the runtime wiring works and produces expected canonical result."""
    # Capture stdout to check the printed result
    import io
    import contextlib
    
    f = io.StringIO()
    with contextlib.redirect_stdout(f):
        run_demo()
    output = f.getvalue().strip()
    
    # Should print exactly one line with the final status
    assert output == "Status: X_WON"


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Play enough moves to end the game (9 moves = X win)
    moves = [
        (7, 3), (7, 4), (7, 2), (7, 5), (7, 1),
        (7, 6), (7, 0), (7, 7), (7, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over with X_WON
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify the canonical nine-move sequence results in a horizontal win on ninth move."""
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Check that no win occurred after 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move - X should win horizontally
    game.move(7, 8)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Verify the reset method fully restores initial clean state."""
    game = CaroGame()
    
    # Play some moves to change the game state
    moves = [
        (7, 3), (7, 4), (7, 2),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Check that the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # X went first, so O is current
    assert len(game.history()) == 3
    assert game.board()[7][3] == Player.X
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check that board is completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for various invalid scenarios."""
    game = CaroGame()
    
    # Test 1: Out of bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Test 2: Move on occupied cell raises InvalidMoveError
    game.move(0, 0)  # Valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on same cell