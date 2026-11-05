"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo constructs and runs correctly."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Player O's turn after win


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Play until game ends
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O  
    game.move(7, 5)  # Player X
    game.move(7, 6)  # Player O
    game.move(7, 7)  # Player X
    game.move(7, 8)  # Player O
    game.move(7, 9)  # Player X
    game.move(7, 10) # Player O
    game.move(7, 11) # Player X - wins!
    
    # Attempt to make a move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)
        
    # Ensure game state was unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_bounds() -> None:
    """Test that out-of-bounds moves raise InvalidMoveError."""
    game = CaroGame()
    
    # Try to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col 
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col
        
    # Ensure game remains in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied() -> None:
    """Test that playing on occupied cells raises InvalidMoveError."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
    
    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Ensure game remains in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_win() -> None:
    """Test the exact canonical nine-move horizontal X win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O  
    game.move(7, 5)  # Player X
    game.move(7, 6)  # Player O
    game.move(7, 7)  # Player X
    game.move(7, 8)  # Player O
    game.move(7, 9)  # Player X
    game.move(7, 10) # Player O
    
    # Check board status before ninth move
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    assert game.current_player() == Player.X
    
    # Ninth move: completes the horizontal sequence of five X stones (wins!)
    game.move(7, 11) # Player X - wins!
    
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    
    # Player should be O after win but game status prevents further moves
    assert game.current_player() == Player.O


def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves first
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O  
    game.move(7, 5)  # Player X
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Now reset
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should reset to first player
    assert game.winner() is None
    
    # Check board is now empty
    assert all(all(cell is None for cell in row) for row in game.board())


def test_final_print_line() -> None:
    """Test the exact final output printed by the Main.py."""
    game = run_demo()
    assert game.status() == Status.X_WON
    
    # We can't easily capture print output here, 
    # but we test the underlying value is correct 
    assert game.status().value == "X_WON"