"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo constructs and runs correctly."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # Should be O's turn if game had ended
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    
    # First, make a valid move to progress the game
    game.move(7, 7)
    
    # Now, make another move
    game.move(7, 8)
    
    # This should trigger a GameOverError because the game is now won
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell."""
    game = CaroGame()
    
    # First move
    game.move(7, 7)
    
    # Try to move to the same spot
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_win_sequence() -> None:
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play through 8 moves without winning
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    
    # Ninth move - this wins for X
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a couple of moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # Win
    assert game.status() == Status.X_WON
    
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert all(
        cell is None 
        for row in game.board() 
        for cell in row
    )