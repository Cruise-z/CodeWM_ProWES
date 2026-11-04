"""Automated tests for the Caro game implementation.

Verifies core behaviors including:
- Runtime wiring and execution
- Validation precedence (GameOverError before others)
- Canonical nine-move horizontal X win
- Reset behavior
- Error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that run_demo executes correctly and returns expected final state."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify the final state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to end the game
    moves_to_end = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    for r, c in moves_to_end:
        game.move(r, c)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to play another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should not have changed
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to play on occupied cell
    game.move(0, 0)  # This should work
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should fail as cell is already occupied
    
    # Verify state is unchanged
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # The exact sequence from Main.py
    canonical_moves = [
        (7, 3),  # X first move
        (7, 4),  # O second move
        (7, 2),  # X third move
        (7, 5),  # O fourth move
        (7, 1),  # X fifth move
        (7, 6),  # O sixth move
        (7, 0),  # X seventh move
        (7, 7),  # O eighth move
        (7, 8),  # X ninth move - creates horizontal line of 5
    ]
    
    # Play moves one by one and verify no win before the last
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All except the last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS

    # Play the last move that causes X win
    game.move(7, 8)
    
    # Verify X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify we're in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.winner() is None
    assert game.current_player() == Player.O  # Because X started and moved
    
    # Reset game
    game.reset()
    
    # Verify state is restored
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Back to first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Verify we can play again
    game.move(2, 2)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS