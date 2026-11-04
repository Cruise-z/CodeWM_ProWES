"""Test cases for the Caro game main demo and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify all moves in the history match the expected sequence
    expected_moves = [
        Move(7, 0, Player.X), Move(8, 0, Player.O), Move(7, 1, Player.X),
        Move(8, 1, Player.O), Move(7, 2, Player.X), Move(8, 2, Player.O),
        Move(7, 3, Player.X), Move(8, 3, Player.O), Move(7, 4, Player.X)
    ]
    assert game.history() == expected_moves


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WIN
    
    # Attempting a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a fresh game
    game_new = CaroGame()
    
    # Make one invalid move to test validation order
    with pytest.raises(InvalidMoveError):
        game_new.move(-1, 0)  # Out of bounds


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical moves create horizontal win only on the ninth move."""
    game = CaroGame()
    
    # Make first 8 moves without a win
    for i, (row, col) in enumerate([
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3)
    ]):
        game.move(row, col)
        # Should still be in progress after first 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that causes a win
    game.move(7, 4)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset brings the game back to initial clean state."""
    game = run_demo()  # Run the canonical demo
    
    # Reset the game
    game.reset()
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Current player should be restored to first player (X)
    assert game.current_player() == Player.X
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None