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
    """Test that InvalidMoveError is raised for occupied cell moves."""
    game = CaroGame()
    
    # Occupy the cell
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_win() -> None:
    """Test the exact canonical nine-move sequence leading to a win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute sequence from the task specification
    game.move(7, 3)  # X
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 4)  # O
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 5)  # X
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 6)  # O
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 9)  # X
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 10)  # O
    assert game.status() == Status.IN_PROGRESS
    
    game.move(7, 11)  # X - this move wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 11
    assert history[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test the behavior of the reset functionality."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a few moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    
    # Check initial game state
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    game.reset()
    
    # Check post-reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Ensure the next move is from the first player again
    game.move(7, 7)
    assert game.current_player() == Player.O