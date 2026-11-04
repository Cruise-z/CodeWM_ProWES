"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo constructs and runs correctly."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Now, try to make another move when game is over (should raise GameOverError)
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves."""
    game = CaroGame()
    
    # First move is valid
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Second move tries to occupy same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_win() -> None:
    """Test the exact canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Move 1: X places at (7, 3)
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 2: O places at (7, 4)  
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 3: X places at (7, 5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 4: O places at (7, 6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 5: X places at (7, 7)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 6: O places at (7, 0)
    game.move(7, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 7: X places at (7, 1)
    game.move(7, 1)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Move 8: O places at (7, 2)
    game.move(7, 2)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Move 9: X places at (7, 8) - wins!
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Check initial state restored
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert all(cell is None for row in game.board() for cell in row)
    
    
def test_final_print_line() -> None:
    """Test the final printed output line matches expectation."""
    final_game = run_demo()
    assert str(final_game.status()) == "X_WON"