"""
Automated tests for the Caro game main module and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() correctly executes the canonical sequence and returns a terminal game."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X
    
    # Verify the board has the expected pattern (with 9 moves)
    board_state = game.board()
    expected_moves = [
        (7, 6), (7, 5), (7, 7), (7, 4),
        (7, 8), (7, 3), (7, 9), (7, 2), (7, 10)
    ]
    
    for i, (row, col) in enumerate(expected_moves):
        assert board_state[row][col] == game.history()[i].player


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation when the game is over."""
    game = run_demo()  # This should result in a won game
    
    # Game is now over, so attempting any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move outside the board (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move outside the board (col -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try to make a move outside the board (row beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to make a move outside the board (col beyond size)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make a valid move first
    game.move(7, 7)
    
    # Try to make another move in the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence produces a horizontal win only on the ninth move."""
    game = CaroGame()
    
    # Sequence of moves that does NOT produce a win until the 9th move
    moves = [
        (7, 6),  # X: Row 7, Col 6
        (7, 5),  # O: Row 7, Col 5
        (7, 7),  # X: Row 7, Col 7
        (7, 4),  # O: Row 7, Col 4
        (7, 8),  # X: Row 7, Col 8
        (7, 3),  # O: Row 7, Col 3
        (7, 9),  # X: Row 7, Col 9
        (7, 2),  # O: Row 7, Col 2
    ]
    
    # Apply first 8 moves, checking status is still IN_PROGRESS
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Apply the 9th move that creates a horizontal win for X
    game.move(7, 10)  # X: Row 7, Col 10
    
    # Verify the win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset method properly restores initial state."""
    game = run_demo()  # Start with a completed game
    
    # Store original state details
    original_size = game.board()[0][0] is None  # Placeholder, just checking non-empty grid shape
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is cleared
    assert game.winner() is None
    
    # Verify current player is reset to first player
    assert game.current_player() == Player.X