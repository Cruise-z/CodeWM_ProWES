"""Automated tests for the Caro game runtime and core rules."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make a move
    game.move(7, 7)
    
    # Try to make another move at the same position
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that exactly nine moves in a horizontal line results in a win on the ninth move."""
    game = CaroGame()
    
    # Make eight moves without winning
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7)]
    
    for row, col in moves:
        game.move(row, col)
        # Ensure game is still in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that causes a win
    game.move(7, 8)
    
    # Check that X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has correct number of moves
    hist = game.history()
    assert len(hist) == 9
    
    # Check that last move was made by X
    assert hist[-1].player == Player.X
    assert hist[-1].row == 7
    assert hist[-1].col == 8


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.O)
    
    # Make some moves to change the state
    moves = [(7, 0), (7, 1), (7, 2), (7, 3)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is back to first player
    assert game.current_player() == Player.O