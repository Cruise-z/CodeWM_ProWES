"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation when game is over."""
    game = CaroGame()
    
    # Make moves to win
    for i in range(5):
        game.move(0, i)
    
    # Now game should be won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell move
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Same position is now occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # Play first 8 moves (should not result in win)
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify non-empty state
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Changed from X
    
    # Reset
    game.reset()
    
    # Verify clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]