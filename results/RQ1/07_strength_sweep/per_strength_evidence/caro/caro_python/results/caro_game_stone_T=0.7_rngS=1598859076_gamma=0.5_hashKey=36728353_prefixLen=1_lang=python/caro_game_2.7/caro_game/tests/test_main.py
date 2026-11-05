"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation when game is finished."""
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
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame()
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same spot
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Should be O's turn


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Moves 1-8: No win
    moves = [
        (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6),
        (7, 7), (6, 7)
    ]
    for row, col in moves:
        game.move(row, col)
        # Verify no win before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move: Win for X
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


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
    
    # Verify game state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored