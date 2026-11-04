"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try moving out of bounds (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try moving out of bounds (beyond board edge)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make first move
    game.move(7, 0)
    
    # Try to make move on same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence that leads to horizontal win on ninth move
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins
    ]
    
    # Play first 8 moves, verify no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move, should result in win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play some moves
    game.move(7, 0)
    game.move(6, 0)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]