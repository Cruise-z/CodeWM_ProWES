"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to achieve a win for X
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    
    # At this point, X should have won
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to X win on the ninth move
    moves = [
        (7, 3),  # X's first move
        (7, 4),  # O's first move
        (7, 5),  # X's second move
        (7, 6),  # O's second move
        (7, 7),  # X's third move
        (7, 8),  # O's third move
        (7, 9),  # X's fourth move
        (7, 10), # O's fourth move
        (7, 11), # X's fifth move (winning move)
    ]
    
    # Check that no win occurs before the ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in a win
    game.move(7, 11)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 7)
    game.move(8, 8)
    
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]