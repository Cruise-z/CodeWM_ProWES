"""Automated tests for the Caro game main module and core functionality."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game: Final[CaroGame] = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make moves to end the game
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # This should result in X winning
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds
    
    # Test move on occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail because cell is now occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in an X win on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define canonical moves that lead to horizontal win for X
    moves: Final[list[tuple[int, int]]] = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    # Play first 8 moves - none should result in a win
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Should remain in progress after each move
        assert game.status() == Status.IN_PROGRESS
        # Current player should be alternating between X and O
        if i % 2 == 0:
            assert game.current_player() == Player.O  # After X's move
        else:
            assert game.current_player() == Player.X  # After O's move
        
        # History should contain correct number of moves
        assert len(game.history()) == i + 1
    
    # Play final move
    game.move(7, 4)  # Should cause X win
    
    # Final game state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.X  # Not toggled because game ended


def test_reset_behavior() -> None:
    """Test that reset properly restores the game to initial state."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # Results in X win
    
    # Reset the game
    game.reset()
    
    # Post-reset validation
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should reset to first player
    assert game.history() == []
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]