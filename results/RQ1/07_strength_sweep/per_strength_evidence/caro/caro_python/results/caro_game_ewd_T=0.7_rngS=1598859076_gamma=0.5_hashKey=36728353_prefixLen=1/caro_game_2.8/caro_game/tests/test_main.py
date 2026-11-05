"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other checks when game is not IN_PROGRESS."""
    game = CaroGame()
    # First make a move to end the game
    game.move(0, 0)
    game.move(1, 0)
    game.move(0, 1)
    game.move(1, 1)
    game.move(0, 2)
    # Now game is won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 3)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game without changing state."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify game state unchanged (still IN_PROGRESS)
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves (no win)
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should create a horizontal win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores clean initial state: empty board, cleared history/winner, status IN_PROGRESS, first player restored."""
    game = CaroGame(first_player=Player.O)
    
    # Make several moves to change state
    game.move(0, 0)
    game.move(1, 0)
    game.move(0, 1)
    game.move(1, 1)
    game.move(0, 2)
    
    # Reset game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.O
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None