"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo constructs and runs correctly."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # End the game with a win
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    game.move(8, 4)
    game.move(7, 5)
    game.move(8, 5)
    game.move(7, 6)
    game.move(8, 6)
    game.move(7, 7)  # This move should win for X
    
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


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
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    
    # Try to move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal X win scenario."""
    game = CaroGame()
    
    # Play the first 8 moves without a win
    moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6)
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == len(moves)  # History should grow with moves
        
    # Ninth move wins for X
    game.move(7, 7)
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    game.move(8, 4)
    game.move(7, 5)
    game.move(8, 5)
    game.move(7, 6)
    game.move(8, 6)
    game.move(7, 7)
    
    # Should have a winner and some history
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Check initial state is restored
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Check board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None