"""Automated tests for the Caro game main module and core functionality."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game: Final[CaroGame] = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game: Final[CaroGame] = run_demo()  # Creates a won game
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # O was the last player


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail - already occupied
    
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in X win on ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Sequence of moves leading to horizontal win for X
    moves: list[tuple[int, int]] = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 12), # O
        (7, 13), # X - wins horizontally
    ]
    
    # Play first 8 moves, verify no win
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Verify game continues
        assert game.status() == Status.IN_PROGRESS
        # Verify correct player turn
        if i % 2 == 0:  # X's turn
            assert game.current_player() == Player.O
        else:  # O's turn
            assert game.current_player() == Player.X
    
    # Play final move, verify win
    game.move(*moves[8])
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    game: Final[CaroGame] = run_demo()  # Create a won game
    game.reset()  # Reset should clear board and history
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored