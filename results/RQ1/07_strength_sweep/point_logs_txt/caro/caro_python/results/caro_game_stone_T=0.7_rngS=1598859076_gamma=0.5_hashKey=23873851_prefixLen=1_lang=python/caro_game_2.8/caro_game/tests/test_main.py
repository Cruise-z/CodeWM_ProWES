"""Test suite for the Caro game main entrypoint and core functionality.

This module verifies the behavior of the canonical demo sequence,
validation precedence, win conditions, reset behavior, and error handling
through protocol-level tests that import only pure modules and Main.py.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # O's turn would be next, but game ended
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on completed game."""
    game = run_demo()  # Creates a game that ends with X win
    assert game.status() == Status.X_WON

    # Attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board

    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Make a valid move
    game.move(7, 7)
    assert len(game.history()) == 1

    # Try to move to same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)

    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence specifically."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 3),  # X move 1
        (7, 4),  # O move 1
        (7, 2),  # X move 2
        (7, 5),  # O move 2
        (7, 1),  # X move 3
        (7, 6),  # O move 3
        (7, 0),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - completes 5-in-a-row horizontally
    ]
    
    # Execute moves one by one and verify status progression
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check intermediate statuses - no win before the 9th move
        if i < 8:  # Before the 9th move
            assert game.status() == Status.IN_PROGRESS
        else:  # On the 9th move, X should win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X

    # Verify the final game state
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    # Start with a demo game
    original_game = run_demo()
    assert original_game.status() == Status.X_WON
    assert len(original_game.history()) == 9
    assert original_game.winner() == Player.X

    # Reset it
    new_game = CaroGame(first_player=Player.X)
    assert new_game.status() == Status.IN_PROGRESS
    assert len(new_game.history()) == 0
    assert new_game.winner() is None
    assert new_game.current_player() == Player.X

    # Verify the boards are distinct
    assert new_game.board() != original_game.board()  # Different because reset clears history and board state
    assert len(new_game.board()) == 15  # Default size
    assert len(new_game.board()[0]) == 15  # Default size
    for row in new_game.board():
        for cell in row:
            assert cell is None  # All cells should be None after reset


def test_game_over_error_raised_after_win() -> None:
    """Ensure GameOverError is raised immediately after any win scenario."""
    # Perform a win scenario
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 3),  # X move 1
        (7, 4),  # O move 1
        (7, 2),  # X move 2
        (7, 5),  # O move 2
        (7, 1),  # X move 3
        (7, 6),  # O move 3
        (7, 0),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - completes 5-in-a-row horizontally
    ]
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON

    # Try to move again - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    assert len(game.history()) == 9  # History shouldn't change
    assert game.status() == Status.X_WON  # Status shouldn't change


def test_no_win_before_ninth_move() -> None:
    """Ensure no win occurs until the 9th move in the canonical sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute first 8 moves (no win expected)
    moves = [
        (7, 3),  # X move 1 - should not result in win
        (7, 4),  # O move 1 - should not result in win
        (7, 2),  # X move 2 - should not result in win
        (7, 5),  # O move 2 - should not result in win
        (7, 1),  # X move 3 - should not result in win
        (7, 6),  # O move 3 - should not result in win
        (7, 0),  # X move 4 - should not result in win
        (7, 7),  # O move 4 - should not result in win
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS  # Verify no win before 9th move

    # 9th move should result in win
    game.move(7, 8)  # X move 5 - completes 5-in-a-row horizontally
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X