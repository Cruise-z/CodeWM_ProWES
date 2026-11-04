"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the board shows the expected pattern
    board = game.board()
    assert board[7][0] == Player.X
    assert board[7][1] == Player.X
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First make some moves to progress the game
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    
    # Complete the winning sequence to make X win
    game.move(7, 4)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Verify the game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2),
        (6, 2), (7, 3), (6, 3), (7, 4)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that no win occurs before the ninth move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # Ninth move should result in a win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.O)
    
    # Make several moves to change the game state
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset behavior
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify that we can make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1