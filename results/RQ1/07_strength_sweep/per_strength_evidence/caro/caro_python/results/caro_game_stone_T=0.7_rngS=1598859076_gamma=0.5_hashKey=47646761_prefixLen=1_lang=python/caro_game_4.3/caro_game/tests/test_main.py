"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error path handling (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo correctly executes the canonical sequence and returns expected game state."""
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is still X (since game ended)
    assert final_game.current_player() == Player.X
    
    # Verify the winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation when game is over."""
    game = run_demo()  # This creates a game that ends with X win after 9 moves
    
    # Verify that trying to make another move raises GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move outside the board (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move outside the board (col 15 on 15x15 board)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(0, 0)
    
    # Try to make a move on the same position
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win for X on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Execute first 8 moves (should not result in a win)
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is still in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Execute the ninth move that creates a horizontal win
    game.move(0, 4)
    
    # Verify game ends with X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset properly restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves to make the game progress
    game.move(0, 0)
    game.move(1, 0)
    
    # Verify game has moved
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset restored clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]