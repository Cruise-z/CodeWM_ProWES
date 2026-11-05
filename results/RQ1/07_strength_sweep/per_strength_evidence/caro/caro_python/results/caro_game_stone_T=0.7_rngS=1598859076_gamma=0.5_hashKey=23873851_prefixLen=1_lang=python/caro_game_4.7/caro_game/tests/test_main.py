"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes successfully and returns expected state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # After win, it should be O's turn (but game is over)


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on completed games."""
    game = run_demo()
    assert game.status() == Status.X_WON

    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Play a valid move to get to IN_PROGRESS state
    game.move(7, 7)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical sequence results in a win on the 9th move only."""
    game = CaroGame(first_player=Player.X)
    
    # Play 8 moves - no win
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3)] 
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS

    # 9th move should result in a win
    game.move(7, 4)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game state exactly to its initial conditions."""
    game = run_demo()
    assert game.status() == Status.X_WON

    # Reset the game
    game.reset()

    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player

    # Board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None