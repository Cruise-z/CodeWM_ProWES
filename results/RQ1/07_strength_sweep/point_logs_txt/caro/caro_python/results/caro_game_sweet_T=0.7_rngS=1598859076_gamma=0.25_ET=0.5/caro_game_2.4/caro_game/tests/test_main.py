"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make a move to start the game
    game.move(7, 0)
    
    # Win the game
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)  # X wins
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Game state should be unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 5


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
    
    # Make a valid move to start
    game.move(7, 0)
    
    # Test occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
    
    # Game state should be unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make the first 8 moves without winning
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Make the ninth move to win
    game.move(7, 4)  # X wins
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves to change the game state
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]
    
    # Make a new move to verify the game continues normally
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1