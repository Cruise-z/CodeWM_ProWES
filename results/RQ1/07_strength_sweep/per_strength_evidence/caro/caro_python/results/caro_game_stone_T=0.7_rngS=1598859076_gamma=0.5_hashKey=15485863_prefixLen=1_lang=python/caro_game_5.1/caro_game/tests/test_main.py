"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected X win after nine moves."""
    final_game: Final[CaroGame] = run_demo()
    
    # Assert that the final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Assert that the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Assert that the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Assert that the current player is still Player.X (should not have changed due to win)
    assert final_game.current_player() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before any other validation checks when game is over."""
    game: Final[CaroGame] = run_demo()  # This should result in X_WIN
    
    # Now try making another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make a valid move to get into a playing state
    game.move(7, 7)
    
    # Test move on already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win only on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # These are the first eight moves leading to the setup
    setup_moves: Final[list[tuple[int, int]]] = [
        (7, 0), (7, 5),
        (7, 1), (7, 6),
        (7, 2), (7, 7),
        (7, 3), (7, 8)
    ]
    
    for i, (row, col) in enumerate(setup_moves):
        game.move(row, col)
        # Assert that we still haven't won yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # The ninth move that causes the win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior_restores_clean_state() -> None:
    """Test that reset behavior correctly restores the initial clean state of the game."""
    game: Final[CaroGame] = run_demo()  # Start with a completed game
    
    # Reset the game
    game.reset()
    
    # Assert that the board is now empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None

    # Assert that history is cleared
    assert game.history() == []
    
    # Assert that there is no winner
    assert game.winner() is None
    
    # Assert that status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Assert that first player is still the starting player (Player.X)
    assert game.current_player() == Player.X