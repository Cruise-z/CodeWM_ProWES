"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the winner is Player.X
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board has the expected moves
    board = game.board()
    
    # Verify the final winning move is at (7, 10) by Player.X
    assert board[7][10] == Player.X


def test_validation_precedence():
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame()
    
    # Make a few moves to get going
    game.move(7, 6)
    game.move(7, 5)
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Complete the win
    game.move(7, 7)
    game.move(7, 4)
    game.move(7, 8)
    
    # Game is now won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 6)
    
    # Trying to occupy it again should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Execute the exact moves from the canonical sequence
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins here
    ]
    
    # Track status before each move
    expected_statuses = [
        Status.IN_PROGRESS,  # After move 1 (X)
        Status.IN_PROGRESS,  # After move 2 (O)
        Status.IN_PROGRESS,  # After move 3 (X)
        Status.IN_PROGRESS,  # After move 4 (O)
        Status.IN_PROGRESS,  # After move 5 (X)
        Status.IN_PROGRESS,  # After move 6 (O)
        Status.IN_PROGRESS,  # After move 7 (X)
        Status.IN_PROGRESS,  # After move 8 (O)
        Status.X_WON,        # After move 9 (X) - win
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == expected_statuses[i]
    
    # Final check
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 6)
    game.move(7, 5)
    
    # Verify game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify the reset state matches the initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify the board is completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None