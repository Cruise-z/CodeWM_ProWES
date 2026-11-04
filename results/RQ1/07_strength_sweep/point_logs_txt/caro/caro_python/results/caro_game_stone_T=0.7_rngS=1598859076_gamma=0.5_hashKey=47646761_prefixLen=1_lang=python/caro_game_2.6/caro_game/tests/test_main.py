"""Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError for out-of-bounds and occupied cells)
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py runtime wiring works correctly."""
    # Import and run the canonical demo from Main.py
    final_game = run_demo()
    
    # Verify the final game state is as expected
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Next player should be O (but game is over)
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    # Check that the winning row has 5 X's in a horizontal line
    winning_row = board_state[7]
    x_count = sum(1 for cell in winning_row[6:11] if cell == Player.X)
    assert x_count == 5


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make a few moves to get into a game state
    game.move(7, 6)
    game.move(6, 6)
    
    # Win the game
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # This should result in a win for X
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError,
    # even if the move is otherwise valid
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Yet another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # And one more
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied_cell():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Occupy a cell
    game.move(7, 6)
    
    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only one move should have been recorded
    assert game.current_player() == Player.O  # Current player should be O


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical sequence that results in a horizontal win for X
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Verify no win after first eight moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # The ninth move should result in a win
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores game to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset worked
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]  # Empty board