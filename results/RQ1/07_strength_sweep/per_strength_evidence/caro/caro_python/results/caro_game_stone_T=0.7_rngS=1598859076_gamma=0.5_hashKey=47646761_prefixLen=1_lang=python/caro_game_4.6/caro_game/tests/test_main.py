"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() works correctly and produces expected results."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the winner is Player.X
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play some moves to reach the end state
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - wins
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try moving out of bounds (row=-1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try moving out of bounds (row=15, default size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try moving out of bounds (col=-1)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try moving out of bounds (col=15, default size)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied_cell():
    """Test that InvalidMoveError is raised for moves that occupy a non-empty cell."""
    game = CaroGame()
    
    # Occupy a cell first
    game.move(0, 0)
    
    # Trying to occupy the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win only on the ninth move."""
    game = CaroGame()
    
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins!
    ]
    
    # Simulate first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # On 9th move, X should win
    game.move(0, 4)
    
    # Final check
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset() properly restores initial game conditions."""
    game = CaroGame()
    
    # Perform several moves
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    
    # Verify current game state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset results in pristine initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None