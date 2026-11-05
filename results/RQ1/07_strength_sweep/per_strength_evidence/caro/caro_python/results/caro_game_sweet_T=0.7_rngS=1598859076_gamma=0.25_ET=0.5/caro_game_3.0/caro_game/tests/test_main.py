"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify the game state is correct after the demo
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that validation precedence is correctly handled."""
    game = CaroGame()
    
    # First, make some valid moves
    game.move(7, 3)
    game.move(7, 4)
    
    # Attempting a move when game is over should raise GameOverError
    # This test verifies that GameOverError is raised before other validations
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game to test InvalidMoveError conditions
    game.reset()
    
    # Try to make an invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make another invalid move (occupied cell)
    game.move(7, 3)
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Make first eight moves without winning
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Check that game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that should result in a win
    game.move(7, 11)
    
    # Check that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    game = CaroGame()
    
    # Make several moves
    game.move(7, 3)
    game.move(7, 4)
    
    # Reset the game
    game.reset()
    
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that the game status is reset
    assert game.status() == Status.IN_PROGRESS
    
    # Check that the current player is reset to first player
    assert game.current_player() == Player.X
    
    # Check that the winner is reset
    assert game.winner() is None