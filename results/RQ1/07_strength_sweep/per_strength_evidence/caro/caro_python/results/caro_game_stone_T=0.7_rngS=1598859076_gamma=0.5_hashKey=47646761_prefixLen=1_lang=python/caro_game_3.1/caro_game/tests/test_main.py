"""Automated tests for the Caro game main module and core functionalities."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo correctly executes the canonical sequence and returns a terminal game."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player was X (since X started and won)
    assert game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make a few moves to get into progress
    game.move(7, 6)
    game.move(6, 6)
    
    # Win the game
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # This should cause X to win
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try making a move out of bounds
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
    
    # Occupy a cell
    game.move(7, 6)
    
    # Try moving to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Sequence to get a horizontal win for X
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Execute first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Execute the ninth and final move
    game.move(*moves[-1])
    
    # Verify game ended with X win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial state."""
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 6)
    game.move(6, 6)
    
    # Win the game
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # X wins
    
    # Reset the game
    game.reset()
    
    # Verify board is cleared
    board_matrix = game.board()
    for row in board_matrix:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is cleared
    assert game.winner() is None
    
    # Verify current player is reset to first player (Player.X)
    assert game.current_player() == Player.X
    
    # Verify the board size is still 15x15
    assert len(board_matrix) == 15
    assert len(board_matrix[0]) == 15