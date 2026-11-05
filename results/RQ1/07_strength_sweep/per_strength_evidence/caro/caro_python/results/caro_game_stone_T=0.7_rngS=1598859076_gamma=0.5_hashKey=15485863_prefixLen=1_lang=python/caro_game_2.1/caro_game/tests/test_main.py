"""Automated tests for the Caro game runtime and core logic."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # Creates a won game
    
    # Should raise GameOverError before checking bounds or emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move again


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Positions: (row, col) for moves 1-9
    moves = [
        (7, 5), (8, 5), (7, 6), (8, 6), (7, 7),
        (8, 7), (7, 8), (8, 8), (7, 9)
    ]
    
    # Play first 8 moves - no winner yet
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Play 9th move - should result in X win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the exact moves made
    expected_history: List[Move] = [
        Move(7, 5, Player.X),
        Move(8, 5, Player.O),
        Move(7, 6, Player.X),
        Move(8, 6, Player.O),
        Move(7, 7, Player.X),
        Move(8, 7, Player.O),
        Move(7, 8, Player.X),
        Move(8, 8, Player.O),
        Move(7, 9, Player.X),
    ]
    actual_history = game.history()
    assert len(actual_history) == len(expected_history)
    for actual, expected in zip(actual_history, expected_history):
        assert actual.row == expected.row
        assert actual.col == expected.col
        assert actual.player == expected.player


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = run_demo()  # Start with won game
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that game state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    
    # Test that we can make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1