"""Automated tests verifying the Caro game runtime wiring and core behaviors.

This module contains protocol-level tests that:
- Verify runtime wiring by importing Main and running the canonical demo
- Check core game mechanics including validation precedence, win detection,
  reset behavior, and error handling
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final game state is a win for X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 8) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends in a win
    moves = [
        (7, 0),  # X first
        (7, 1),  # O second
        (7, 2),  # X third
        (7, 3),  # O fourth
        (7, 4),  # X fifth
        (7, 5),  # O sixth
        (7, 6),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_moves_during_game():
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test move on occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on occupied cell
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win():
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves without win
    moves = [
        (7, 0),  # X first
        (7, 1),  # O second
        (7, 2),  # X third
        (7, 3),  # O fourth
        (7, 4),  # X fifth
        (7, 5),  # O sixth
        (7, 6),  # X seventh
        (7, 7),  # O eighth
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify no win after 8 moves
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Play 9th move to win
    game.move(7, 8)  # X ninth - wins horizontally
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None