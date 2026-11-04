"""Automated tests for the Caro game runtime and core functionality."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_gameover_before_others() -> None:
    """Test that GameOverError is raised before any other validation when game is over."""
    game = run_demo()  # This should result in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Out of bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Out of bounds move (beyond board size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Move on already occupied cell (should not change state)
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Test the exact sequence from Main.py
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 5), (6, 5), (7, 6), (6, 6), 
        (7, 7), (6, 7), (7, 8), (6, 8), 
        (7, 9)
    ]
    
    # Play first 8 moves - no win expected
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play 9th move - X should win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length and final move
    history = game.history()
    assert len(history) == 9
    assert history[-1] == Move(7, 9, Player.X)


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a game that has some history and state
    game = run_demo()  # Should end with X_WIN
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Check that reset brings back initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]