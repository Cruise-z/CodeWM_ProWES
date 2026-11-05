"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected canonical win."""
    game: Final[CaroGame] = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence_gameover_before_other_checks() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    game: Final[CaroGame] = run_demo()
    # Game should be over with X win
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    # Valid initial moves
    game.move(7, 7)
    game.move(7, 6)
    
    # Out of bounds move (too high)
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)
    
    # Out of bounds move (too low)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)
    
    # Out of bounds move (too far right)
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)
    
    # Out of bounds move (too far left)
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)
    
    # Board state unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    # Make first move
    game.move(7, 7)
    # Make second move
    game.move(7, 6)
    
    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Board state unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move sequence results in X win only on ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Sequence of moves leading to horizontal win on ninth
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # X first
        (7, 6),  # O second
        (7, 8),  # X third
        (7, 5),  # O fourth
        (7, 9),  # X fifth
        (7, 4),  # O sixth
        (7, 10), # X seventh
        (7, 3),  # O eighth
        (7, 11), # X ninth - wins horizontally
    ]
    
    # Make first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Should not have won yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Make 9th move - this should result in X win
    game.move(*moves[8])
    
    # Now game should be over with X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset brings the game back to pristine state."""
    game: Final[CaroGame] = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X