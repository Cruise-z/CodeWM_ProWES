"""Automated tests for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py's run_demo executes correctly and returns expected game state."""
    # Import and run the canonical demo from Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is still X (since game ended)
    assert final_game.current_player() == Player.X
    
    # Verify the winner is X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test validation precedence: GameOverError before any other checks."""
    game = CaroGame()
    
    # Play some moves to get into a won game
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make an out-of-bounds move (col -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try to make an out-of-bounds move (row beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to make an out-of-bounds move (col beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied_cell():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make a valid move to occupy a cell
    game.move(7, 6)
    
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence exactly."""
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Verify no win after first eight moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Final move should result in a win for X
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play some moves to change state
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify we have a completed game
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify reset restored clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    
    # Verify the board is empty and ready for new play
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None