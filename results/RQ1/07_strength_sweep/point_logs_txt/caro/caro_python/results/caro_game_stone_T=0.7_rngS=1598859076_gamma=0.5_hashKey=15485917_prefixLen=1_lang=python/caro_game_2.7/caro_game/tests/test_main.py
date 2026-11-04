"""Automated tests for the Caro game runtime and core functionality.

This module verifies the correctness of the canonical nine-move demo,
validation precedence, win detection, reset behavior, and error handling
using pytest.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and ends in X_WON."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(game.history()) == 9
    # Check that the last move was indeed a win for X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to move when game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should be unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try moving out of bounds (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try moving out of bounds (beyond max)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try moving out of bounds (negative column)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try moving out of bounds (beyond max column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make a valid move
    game.move(7, 0)
    
    # Try to move to the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
        
    # Game state should be unchanged except for one move in history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence that leads to a horizontal win for X on the 9th move
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins!
    ]
    
    # Play first 8 moves, check no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Check moves are properly recorded
        assert len(game.history()) == i + 1
        assert game.history()[i].row == row
        assert game.history()[i].col == col
        assert game.history()[i].player == (Player.X if i % 2 == 0 else Player.O)
    
    # Play the 9th move, should win for X
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Winning move should be in history
    winning_move = game.history()[8]
    assert winning_move.row == 7
    assert winning_move.col == 4
    assert winning_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Check that game is reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check we can make a new move
    game.move(7, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS