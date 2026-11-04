"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Complete the canonical sequence to win
    CANONICAL_MOVES = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - should win here
    ]
    
    for row, col in CANONICAL_MOVES:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should remain unchanged after the GameOverError
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to make a move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to make a move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Make a valid move to occupy a cell
    game.move(7, 7)
    
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # History should only contain the one valid move
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # The sequence should not produce a win until the ninth move
    CANONICAL_MOVES = [
        (7, 6),  # X - move 1
        (7, 7),  # O - move 2
        (7, 5),  # X - move 3
        (7, 8),  # O - move 4
        (7, 4),  # X - move 5
        (7, 9),  # O - move 6
        (7, 3),  # X - move 7
        (7, 10), # O - move 8
        (7, 2),  # X - move 9 (should win)
    ]
    
    # Make first 8 moves
    for i, (row, col) in enumerate(CANONICAL_MOVES[:-1]):  # All except last
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the ninth move that should result in a win
    game.move(7, 2)
    
    # Verify the win condition is met
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform some moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Verify the game is not in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Make sure we can make moves again after reset
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS