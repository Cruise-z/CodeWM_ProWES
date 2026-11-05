"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine
through protocol-level tests that focus on runtime wiring,
canonical nine-move horizontal win, validation precedence,
reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify the game state is as expected after the demo
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    # The demo should have exactly 9 moves in history
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and finish it
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError before any other validation
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (too large index)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(0, 0)  # Make a valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create game and execute the exact moves from the demo
    game = CaroGame(first_player=Player.X)
    
    # Sequential moves that lead to a win
    moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2),
        (6, 2), (7, 3), (6, 3), (7, 4)
    ]
    
    # Play first 8 moves - should not result in a win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # History should contain exactly i+1 moves
        assert len(game.history()) == i + 1
    
    # Play 9th move - should result in a win for X
    game.move(7, 4)
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create a game and make some moves
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to change the state
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify non-initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None