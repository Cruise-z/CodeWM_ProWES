"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the demo runs correctly and returns a terminal game with X win."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame()
    # Complete the game with a win
    moves = [(0, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 1)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first 8 moves (no win)
    moves = [(0, i) for i in range(8)]
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS  # Should not win before 9th move
    
    # Play 9th move to win
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    moves = [(0, i) for i in range(3)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]