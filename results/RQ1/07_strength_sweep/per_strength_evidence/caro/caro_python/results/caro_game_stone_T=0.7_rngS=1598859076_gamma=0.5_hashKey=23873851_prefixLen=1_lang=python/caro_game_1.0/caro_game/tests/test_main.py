"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level tests that focus on runtime wiring, core rules, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows a horizontal win for X
    board_state = final_game.board()
    # Check that the winning line is properly set
    for col in range(3, 12):  # Columns 3 through 11 (inclusive)
        assert board_state[7][col] == Player.X
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was made by X
    assert history[-1].player == Player.X
    assert history[-1].row == 7
    assert history[-1].col == 11


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game should be won by X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should not have changed
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell move (on an in-progress game)
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves that leads to a win on the 9th move
    moves = [
        (7, 3),  # X - 1st move
        (7, 4),  # O - 2nd move
        (7, 5),  # X - 3rd move
        (7, 6),  # O - 4th move
        (7, 7),  # X - 5th move
        (7, 8),  # O - 6th move
        (7, 9),  # X - 7th move
        (7, 10), # O - 8th move
        (7, 11), # X - 9th move (wins)
    ]
    
    # Make first 8 moves - should not result in a win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the 9th move - should result in a win for X
    game.move(7, 11)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be back to first player
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # The game should accept new moves again
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS