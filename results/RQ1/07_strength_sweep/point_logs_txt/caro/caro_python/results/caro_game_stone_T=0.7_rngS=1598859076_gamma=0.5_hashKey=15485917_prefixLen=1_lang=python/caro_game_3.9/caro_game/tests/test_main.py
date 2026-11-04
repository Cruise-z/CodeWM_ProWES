"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo constructs and executes correctly."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    
    # Then, make another valid move
    game.move(7, 8)
    
    # Now, the game should be won by X
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cells."""
    game = CaroGame()
    
    # Make a valid move
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exactly the nine moves from the demo
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X
    game.move(7, 9)  # O
    game.move(7, 10)  # X
    game.move(7, 5)  # O
    game.move(7, 4)  # X
    game.move(7, 3)  # O
    game.move(7, 2)  # X - Should win here
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform some moves
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    
    # Check current state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Check that reset worked
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Ensure the board is now empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None