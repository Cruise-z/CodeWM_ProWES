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


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    # Make moves to end the game (e.g., a win for X)
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)  # This should make X win
    
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Ensure the state has not changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 5


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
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
        
    # Ensure the state has not changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during an IN_PROGRESS game."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Ensure the state has not changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical moves
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O
    game.move(7, 5)  # Player X
    game.move(7, 6)  # Player O
    game.move(7, 7)  # Player X
    game.move(7, 8)  # Player O
    game.move(7, 9)  # Player X
    game.move(7, 10) # Player O
    game.move(7, 11) # Player X - Should win
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores a clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a few moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Now reset
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Ensure the underlying board is reset
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None