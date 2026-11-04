"""Automated tests verifying the runtime wiring and core behaviors of the Caro game.

This file tests the canonical nine-move sequence, validation precedence,
reset behavior, and error paths as specified in the design.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move horizontal win
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify that the last move was indeed made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    
    # Verify that the final board state reflects the win
    board_state = final_game.board()
    # The winning sequence was horizontal at row 7, cols 0-8
    for i in range(9):
        assert board_state[7][i] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON status
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board limits)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test moving on an occupied cell
    game.move(7, 7)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move horizontal win scenario from the design."""
    game = CaroGame()
    
    # Play first 8 moves (no win)
    for i in range(8):
        game.move(7, i)
        # All should be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move - this should result in a win for X
    game.move(7, 8)  # Final move that creates 5 in a row
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X