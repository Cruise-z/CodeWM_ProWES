"""Automated tests for the Caro game implementation.

Verifies core behaviors including:
- Runtime wiring via Main.run_demo()
- Validation precedence (GameOverError before others)
- Canonical nine-move horizontal win
- Reset behavior
- Error paths
"""

import pytest

from caro import (
    CaroGame,
    GameOverError,
    InvalidMoveError,
    Move,
    Player,
    Status,
)
from caro.errors import GameOverError as InternalGameOverError
from caro.types import Player as InternalPlayer, Status as InternalStatus
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test runtime wiring: import and run demo, verify final state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins on 9th move
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Try to play again - should raise GameOverError
    with pytest.raises(InternalGameOverError):
        game.move(0, 0)
    
    # Verify state unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError for out-of-bounds move while game in progress."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test InvalidMoveError for occupied cell while game in progress."""
    game = CaroGame(first_player=Player.X)
    
    # Play a move
    game.move(7, 0)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins on 9th move
    ]
    
    # Play first 8 moves - no win expected
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # Skip last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Play 9th move - should result in X win
    game.move(7, 4)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores clean game state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
    ]
    for row, col in canonical_moves:
        game.move(row, col)
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O
    
    # Perform reset
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert game.board() == [
        [None for _ in range(15)] for _ in range(15)
    ]


def test_game_history_records_all_moves() -> None:
    """Test that history records every valid move correctly."""
    game = CaroGame(first_player=Player.X)
    
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
    ]
    expected_history = [
        Move(7, 0, Player.X),
        Move(6, 0, Player.O),
        Move(7, 1, Player.X),
        Move(6, 1, Player.O),
        Move(7, 2, Player.X),
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
    
    recorded_moves = game.history()
    assert len(recorded_moves) == len(expected_history)
    
    for recorded, expected in zip(recorded_moves, expected_history):
        assert recorded.row == expected.row
        assert recorded.col == expected.col
        assert recorded.player == expected.player