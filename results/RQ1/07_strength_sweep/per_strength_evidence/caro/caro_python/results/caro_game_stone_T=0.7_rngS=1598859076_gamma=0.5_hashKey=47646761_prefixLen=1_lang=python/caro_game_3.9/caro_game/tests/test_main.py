"""
Automated tests for the Caro game implementation.

These tests verify the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the CaroGame.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = run_demo()  # This should result in X_WON
    
    # Game is now over, trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try making a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make a valid move first
    game.move(7, 7)
    
    # Trying to make a move on the same spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence for a horizontal win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence of moves that results in a horizontal win for X on the 9th move
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - Should win here
    ]
    
    # Execute the first 8 moves, verify no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Execute the 9th move, this should result in a win
    game.move(moves[-1][0], moves[-1][1])
    
    # Verify the win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset() restores game to initial clean state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform some moves to change game state
    game.move(7, 6)
    game.move(7, 5)
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is back to first player
    assert game.current_player() == Player.X