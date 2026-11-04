"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other checks when game is over."""
    game = run_demo()  # Creates a won game
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_bounds() -> None:
    """Test InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds


def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame()
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Moves 1-8: No win
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9: Win for X
    game.move(7, 10)  # X - completes horizontal line of 5
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = run_demo()  # Start with a won game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is first player
    assert game.current_player() == Player.X