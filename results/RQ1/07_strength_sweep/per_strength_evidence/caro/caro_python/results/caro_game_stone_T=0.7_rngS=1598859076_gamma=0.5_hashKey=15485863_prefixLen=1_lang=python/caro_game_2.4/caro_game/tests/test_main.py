"""Automated tests for the Caro game runtime and core rules."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # Creates a won game
    
    # Should raise GameOverError before checking bounds or emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail as cell is now occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first eight moves (no win)
    moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Should still be in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move - X wins horizontally
    game.move(7, 0)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length
    assert len(game.history()) == 9
    
    # Check the last move in history
    last_move = game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == 7
    assert last_move.col == 0
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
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
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player (X)
    assert game.current_player() == Player.X
    
    # The game should be playable again
    game.move(7, 7)  # Should succeed
    assert game.status() == Status.IN_PROGRESS