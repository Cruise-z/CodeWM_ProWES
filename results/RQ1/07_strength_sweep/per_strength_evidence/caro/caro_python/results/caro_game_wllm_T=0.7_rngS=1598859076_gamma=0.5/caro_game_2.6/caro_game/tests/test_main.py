"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the winner is Player.X
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to reach a win condition (horizontal X win)
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - wins
    
    # Verify the game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Make sure game state didn't change after GameOverError
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # 15 is out of bounds for 15x15 board
    
    # Test occupied cell
    game.move(0, 0)  # X plays first
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied
    
    # Verify that the game state didn't change after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should still be O's turn
    assert len(game.history()) == 1  # Only one move made


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence leads to X winning on the ninth move."""
    # Setup the game
    game = CaroGame()
    
    # Execute the canonical sequence
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins!
    ]
    
    # Make each move
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify that no win occurs until the ninth move
        if i < 8:  # Not the ninth move
            assert game.status() == Status.IN_PROGRESS
        else:  # Ninth move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    # Setup the game
    game = CaroGame(first_player=Player.O)
    
    # Make some moves that don't result in a win
    game.move(0, 0)  # O
    game.move(0, 1)  # X
    game.move(0, 2)  # O
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.board()[0][0] == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board()[0][0] is None  # Board should be empty
    
    # Verify that we can make a new move after reset
    game.move(0, 0)  # O (should still be O's turn)
    assert game.current_player() == Player.X  # Next player
    assert game.status() == Status.IN_PROGRESS