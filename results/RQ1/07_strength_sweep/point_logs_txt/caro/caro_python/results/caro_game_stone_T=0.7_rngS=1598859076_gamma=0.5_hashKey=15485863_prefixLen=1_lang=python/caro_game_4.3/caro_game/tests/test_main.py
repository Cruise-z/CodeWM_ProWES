"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # Creates a won game
    
    # Should raise GameOverError before checking bounds or occupancy
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Out of bounds moves should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    
    # Try to play on the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves without winning
    for i, (row, col) in enumerate([
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
    ]):
        game.move(row, col)
        # Should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Ninth move should result in X win
    game.move(7, 11)  # X - Wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Should now be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None