"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game is in a terminal state
    assert game.status() != Status.IN_PROGRESS
    
    # Verify that X is the winner
    assert game.winner() == Player.X
    
    # Verify that the history has exactly 9 moves
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = run_demo()
    
    # Game should be in X_WON status now
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(game.board()[0].__len__(), 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, game.board()[0].__len__())
    
    # Test occupied cell move
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame()
    
    # Make the first 8 moves (no win yet)
    moves = [
        (7, 2),  # X
        (7, 3),  # O
        (7, 1),  # X
        (7, 4),  # O
        (7, 0),  # X
        (7, 5),  # O
        (7, 6),  # X
        (6, 0),  # O
    ]
    
    # Make first 8 moves
    for row, col in moves:
        game.move(row, col)
    
    # Check that game is still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move that should result in a win
    game.move(7, 7)  # X - should complete a line of 5
    
    # Check that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that the history has exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create a game and make some moves
    game = CaroGame()
    
    # Make several moves to change the game state
    game.move(0, 0)
    game.move(0, 1)
    game.move(0, 2)
    
    # Verify that the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Check that the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None