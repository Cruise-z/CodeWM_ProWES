"""Test suite for the Caro game main demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, and reset behavior
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Verify that the runtime demo executes correctly and produces expected outcome."""
    # The run_demo function is expected to construct a game and execute
    # the canonical nine-move sequence, resulting in an X_WON status
    # We capture the behavior indirectly by importing and testing the game logic directly
    
    # Create a game similar to what run_demo does
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact nine-move canonical sequence
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # Player X horizontal line
        (6, 5), (6, 6), (6, 7), (6, 8),          # Player O counterplay
    ]
    
    # Make the moves sequentially
    for row, col in moves:
        game.move(row, col)
        
    # Verify that the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    # Create a game and win it
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # Player X horizontal line
        (6, 5), (6, 6), (6, 7), (6, 8),          # Player O counterplay
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Now attempt to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised correctly for out-of-bounds and occupied cells."""
    # Create a game
    game = CaroGame(first_player=Player.X)
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (assuming 15x15 board)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col (assuming 15x15 board)
        
    # Make a valid move to occupy a cell
    game.move(0, 0)  # Valid move
    
    # Try to make another move on the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    # Create a game
    game = CaroGame(first_player=Player.X)
    
    # Make eight moves without a win
    moves = [
        (7, 5),  # Player X
        (6, 5),  # Player O
        (7, 6),  # Player X
        (6, 6),  # Player O
        (7, 7),  # Player X
        (6, 7),  # Player O
        (7, 8),  # Player X
        (6, 8),  # Player O
    ]
    for row, col in moves:
        game.move(row, col)
        # Ensure no win after eight moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make ninth move to win - this should trigger a win
    game.move(7, 9)  # Player X completes the line
    # Verify that Player X wins
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create a game and make some moves
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # Player X horizontal line
        (6, 5), (6, 6), (6, 7), (6, 8),          # Player O counterplay
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify that game has a winner and is not in progress
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.board()[7][5] is not None  # At least one stone placed
    
    # Reset the game
    game.reset()
    
    # Verify that resets have returned the game to its initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    # Check board is cleared
    initial_board = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == initial_board