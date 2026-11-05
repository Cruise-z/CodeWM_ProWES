"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final state is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify that the last move was made by X
    assert game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that validation precedence is correctly implemented."""
    game = CaroGame()
    
    # Game is in progress, so should allow valid moves
    game.move(7, 7)
    
    # Game is in progress, but try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Out of bounds
    
    # Game is in progress, but try to move to occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied
    
    # Game is in progress, valid move should work
    game.move(7, 6)
    
    # Now finish the game by making it a draw
    for i in range(8, 15):
        if i != 7:  # Skip the occupied cell
            game.move(i, 7)
    
    # Game should now be in progress again
    assert game.status() == Status.IN_PROGRESS
    
    # Make one more move to trigger a draw
    game.move(0, 0)
    
    # Game should now be in draw state
    assert game.status() == Status.DRAW
    
    # Now cannot make another move - GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play through the first 8 moves without winning
    moves = [
        (7, 6),   # X
        (7, 7),   # O
        (7, 5),   # X
        (7, 8),   # O
        (7, 4),   # X
        (7, 9),   # O
        (7, 3),   # X
        (7, 10),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Check that no one has won yet
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move, which should result in X winning
    game.move(7, 2)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 7)
    game.move(7, 6)
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None