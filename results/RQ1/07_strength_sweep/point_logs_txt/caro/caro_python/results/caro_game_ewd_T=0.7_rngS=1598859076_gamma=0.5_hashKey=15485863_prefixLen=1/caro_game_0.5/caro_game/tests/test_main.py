"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game,
including runtime wiring, validation precedence, canonical nine-move
horizontal win, and reset behavior.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Complete the game with a win
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 5)
    game.move(7, 8)
    game.move(7, 4)
    game.move(7, 9)
    game.move(7, 3)
    game.move(7, 10)
    game.move(7, 2)  # X wins
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win for X."""
    game = CaroGame(first_player=Player.X)
    
    # The canonical moves that lead to a horizontal win for X on the ninth move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins here
    ]
    
    # Play all moves except the last one
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Verify no win before the ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Play the winning move
    game.move(*moves[-1])
    
    # Verify X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history contains all moves
    history = game.history()
    assert len(history) == 9
    for i, (row, col) in enumerate(moves):
        assert history[i].row == row
        assert history[i].col == col
        assert history[i].player == (Player.X if i % 2 == 0 else Player.O)


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 5)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None