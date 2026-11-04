"""Automated tests for the Caro game implementation, focusing on runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Verify that the runtime demo executes correctly and produces expected results."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Ensure GameOverError is raised before any other validations when game is over."""
    game = CaroGame()
    
    # Play moves to reach a win
    moves = [(7, 5), (7, 4), (7, 6), (7, 3), (7, 7), (7, 2), (7, 8), (7, 1), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Verify InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to move to same occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first eight moves without win
    moves = [(7, 5), (7, 4), (7, 6), (7, 3), (7, 7), (7, 2), (7, 8), (7, 1)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in win
    game.move(7, 9)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Verify that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves to change game state
    moves = [(7, 5), (7, 4), (7, 6), (7, 3), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state is reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None