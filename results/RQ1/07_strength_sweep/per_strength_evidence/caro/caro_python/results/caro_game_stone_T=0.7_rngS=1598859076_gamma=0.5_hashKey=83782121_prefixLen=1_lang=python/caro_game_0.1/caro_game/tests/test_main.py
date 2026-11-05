"""Automated tests for the Caro game implementation.

This module verifies the core behaviors of the Caro game:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is not empty (some cells should be filled)
    board_state = final_game.board()
    assert any(None not in row for row in board_state)


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    moves = [(7, 0), (7, 5), (7, 1), (7, 6), (7, 2), (7, 7), (7, 3), (7, 8), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even invalid moves after game over should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(100, 100)  # Out of bounds


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Test each move in the sequence
    moves = [
        (7, 0),  # X - move 1
        (7, 5),  # O - move 2
        (7, 1),  # X - move 3
        (7, 6),  # O - move 4
        (7, 2),  # X - move 5
        (7, 7),  # O - move 6
        (7, 3),  # X - move 7
        (7, 8),  # O - move 8
        (7, 4),  # X - move 9 (win)
    ]
    
    # Play until 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the winning move
    game.move(moves[-1][0], moves[-1][1])  # Last move should win
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for various invalid moves."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell moves
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same cell


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    moves = [(7, 0), (7, 5), (7, 1), (7, 6), (7, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn now
    assert len(game.history()) == 5
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board