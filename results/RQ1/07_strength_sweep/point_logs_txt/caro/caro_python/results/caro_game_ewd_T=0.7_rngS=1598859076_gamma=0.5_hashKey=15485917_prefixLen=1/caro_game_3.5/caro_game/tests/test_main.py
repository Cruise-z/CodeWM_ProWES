"""Automated tests for the Caro game protocol and core behavior.

These tests verify the runtime wiring, validation precedence, canonical
nine-move horizontal win, reset behavior, and error paths as specified
in the protocol.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the demo runs correctly and produces expected final state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This creates a won game
    
    # Attempting to move when game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to move to the same position
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Sequence that leads to horizontal win on ninth move
    moves = [
        (7, 0),  # X
        (8, 0),  # O - block
        (7, 1),  # X
        (8, 1),  # O - block
        (7, 2),  # X
        (8, 2),  # O - block
        (7, 3),  # X
        (8, 3),  # O - block
        (7, 4),  # X - wins!
    ]
    
    # Play until 8th move, check no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # First 8 moves
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play 9th move, check win
    game.move(7, 4)  # This should trigger a win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame()
    
    # Play a few moves first
    game.move(7, 7)
    game.move(8, 8)
    
    # Save initial state
    original_board = game.board()
    original_history = game.history()
    original_status = game.status()
    original_winner = game.winner()
    original_player = game.current_player()
    
    # Now reset
    game.reset()
    
    # Check everything is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    assert game.board() != original_board  # Should have different state
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Ensure history is completely cleared
    assert len(game.history()) == 0