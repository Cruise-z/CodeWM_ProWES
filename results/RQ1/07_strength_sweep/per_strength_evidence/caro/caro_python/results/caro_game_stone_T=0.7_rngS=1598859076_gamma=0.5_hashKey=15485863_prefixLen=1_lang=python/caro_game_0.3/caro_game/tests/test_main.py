"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    # Make moves to end the game
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test occupied cell move
    game.move(7, 6)
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
    
    # Ensure game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves without a win
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each of the first eight moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should result in a win for X
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)
    
    # Reset the game
    game.reset()
    
    # Verify state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None