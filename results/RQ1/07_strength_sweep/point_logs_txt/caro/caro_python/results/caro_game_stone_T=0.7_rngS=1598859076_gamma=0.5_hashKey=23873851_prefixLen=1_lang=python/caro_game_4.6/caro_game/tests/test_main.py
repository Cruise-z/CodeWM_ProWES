"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Complete the game with a win
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4), (7, 9), (7, 3), (7, 10), (7, 2)]
    for row, col in moves:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    
    # Try to make another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to move to occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Verify the starting state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0

    # Execute moves one by one, checking for win state
    moves: List[tuple[int, int]] = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - This should result in a win for X
    ]
        
    # Play until 8th move, should not have a winner yet
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last one
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        
    # Play 9th move
    game.move(7, 2)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.X  # Not toggled because game ended


def test_reset_behavior() -> None:
    """Test reset restores the game to pristine initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 6), (7, 7), (7, 5), (7, 8), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.board()[7][6] == Player.X
    assert game.board()[7][7] == Player.O

    # Reset the game
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Back to first player
    assert game.board()[7][6] is None  # Board should be empty
    assert game.board()[7][7] is None  # Board should be empty