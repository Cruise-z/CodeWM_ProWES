"""Automated tests verifying the Caro game runtime and core rules.

This module contains pytest tests that validate the behavior of the Caro game
implementation, focusing on runtime wiring, validation precedence, canonical
nine-move horizontal win, reset behavior, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state shows X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the moves
    board = final_game.board()
    assert board[0][0] == Player.X  # First move
    assert board[0][1] == Player.X  # Third move
    assert board[0][2] == Player.X  # Fifth move
    assert board[0][3] == Player.X  # Seventh move
    assert board[0][4] == Player.X  # Ninth move (winning move)
    
    # Verify the history contains exactly nine moves
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation on completed games."""
    # Start a new game
    game = CaroGame(first_player=Player.X)
    
    # Play moves until we reach a win state
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - this completes the horizontal line of 5 and wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game has ended in a win
    assert game.status() == Status.X_WON
    
    # Try to play another move (should fail with GameOverError)
    with pytest.raises(GameOverError):
        game.move(0, 5)  # This should be invalid because game is over


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately."""
    # Start a new game
    game = CaroGame(first_player=Player.X)
    
    # Try to play outside the board boundaries (should fail)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds
    
    # Try to play on an occupied cell (should fail)
    game.move(0, 0)  # This should be valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should be invalid because cell is taken


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical sequence results in a win on the ninth move."""
    # Start a new game
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves
    first_eight_moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
    ]
    
    for row, col in first_eight_moves:
        game.move(row, col)
    
    # Verify no win before the ninth move
    assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move that wins
    game.move(0, 4)  # This should result in a win
    
    # Verify the win
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to a clean initial state."""
    # Start a new game
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the game state
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Verify the game state is restored to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board = game.board()
    assert all(cell is None for row in board for cell in row)
    
    # Verify we can now make moves again
    game.move(0, 0)  # This should work fine after reset
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS