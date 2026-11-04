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
    """Test GameOverError is raised before any other validation when game is over."""
    game = run_demo()  # Creates a won game
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame()
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test InvalidMoveError is raised for occupied cell moves on an IN_PROGRESS game."""
    game = CaroGame()
    # Make a valid move
    game.move(7, 7)
    # Try to move to occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Test that no win occurs before the ninth move
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9), (7, 10),
        (6, 6), (6, 7), (6, 8),
    ]
    for row, col in moves:
        game.move(row, col)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Ninth move triggers win
    game.move(7, 5)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Create and play a game
    game = CaroGame(first_player=Player.X)
    game.move(7, 7)
    game.move(6, 6)
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None