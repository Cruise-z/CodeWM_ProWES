"""Automated tests verifying the Caro game implementation against protocol requirements.

This module contains pytest tests that validate:
- Runtime wiring through Main.run_demo()
- Core game logic: validation precedence, canonical win, reset behavior
- Error handling for invalid and game-over moves
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    # Execute the demo sequence
    final_game = run_demo()
    
    # Verify the game state after nine moves
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()
    
    # Try to make a move after game is finished - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # The game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test move on occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell
    
    # Verify game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute moves 1-8 (no win yet)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After all moves except last, game should be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Check that history contains exactly 8 moves
    assert len(game.history()) == 8
    
    # Play the 9th move (winning move for X)
    game.move(7, 8)  # X wins horizontally
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the win move was recorded correctly
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    # Start with a demo game
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # Check board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check game state is restored
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X
    assert len(original_game.history()) == 0