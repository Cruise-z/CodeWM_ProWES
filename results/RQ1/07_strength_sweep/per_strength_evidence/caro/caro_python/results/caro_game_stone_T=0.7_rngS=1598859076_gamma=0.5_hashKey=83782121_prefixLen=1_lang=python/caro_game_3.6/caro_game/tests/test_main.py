"""
Automated tests for the Caro game implementation.

This file contains protocol-level tests that verify:
1. Runtime wiring: Main.py imports and runs correctly
2. Core behaviors: validation precedence, canonical nine-move horizontal win,
   reset behavior, and error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.py imports correctly and runs the canonical demo."""
    # Import and run the demo as done in Main.py
    final_game = run_demo()
    
    # Verify final state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to win the game
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)  # X wins
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move on an occupied cell
    game.move(7, 0)
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence results in a horizontal win on the ninth move."""
    # The canonical sequence for horizontal win
    moves = [
        (7, 0),  # X's first move
        (7, 1),  # O's first move
        (7, 2),  # X's second move
        (7, 3),  # O's second move
        (7, 4),  # X's third move
        (7, 5),  # O's third move
        (7, 6),  # X's fourth move
        (7, 7),  # O's fourth move
        (7, 8),  # X's fifth move - should create a win
    ]
    
    game = CaroGame(first_player=Player.X)
    
    # Check states before each move
    for i, (row, col) in enumerate(moves):
        # Check game is still in progress except on last move
        if i < 8:  # Not yet the winning move
            assert game.status() == Status.IN_PROGRESS
        else:  # The ninth move should result in a win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
        
        # Perform the move
        game.move(row, col)
        
    # Final verification
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the board to initial clean state."""
    # Start with the canonical sequence
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 0),  # X's first move
        (7, 1),  # O's first move
        (7, 2),  # X's second move
        (7, 3),  # O's second move
        (7, 4),  # X's third move
        (7, 5),  # O's third move
        (7, 6),  # X's fourth move
        (7, 7),  # O's fourth move
        (7, 8),  # X's fifth move - should create a win
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Now verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify reset conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None