"""Automated tests for the Caro game runtime and core functionality.

This module verifies that the canonical runtime demo behaves correctly,
and that core game rules and validation precedence are properly enforced.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo constructs and executes correctly."""
    game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is O (since X went first and made 5 moves)
    assert game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to move when game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should be unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make a valid move
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Game state should be unchanged (still X's turn)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.X


def test_canonical_nine_move_win() -> None:
    """Test the specific canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence that leads to X winning on the 9th move
    moves = [
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X
        (6, 8),  # O
        (7, 9),  # X
        (6, 9),  # O
        (7, 10)  # X - Should win here
    ]
    
    # Play through all 9 moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check intermediate states
        if i < 8:  # Before last move
            assert game.status() == Status.IN_PROGRESS
        else:  # After last move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final history should have 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial clean state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make several moves
    game.move(7, 7)
    game.move(6, 6)
    game.move(7, 8)
    
    # Reset the game
    game.reset()
    
    # Game state should be restored
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None