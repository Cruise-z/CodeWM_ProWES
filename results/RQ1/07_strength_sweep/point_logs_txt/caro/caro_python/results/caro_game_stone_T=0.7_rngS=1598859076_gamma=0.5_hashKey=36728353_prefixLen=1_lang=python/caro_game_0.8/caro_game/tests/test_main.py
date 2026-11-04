"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board shows the winning configuration
    board_state = final_game.board()
    # Check that the winning row (row 7) has 9 X's in positions 0-8
    for col in range(9):
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, win the game
    for col in range(5):
        game.move(0, col)
    assert game.status() == Status.X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors() -> None:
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
    
    # Test occupied cell move
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute first 8 moves (horizontal for X)
    for col in range(8):
        game.move(7, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in win
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board reflects the win
    board = game.board()
    for col in range(9):
        assert board[7][col] == Player.X


def test_reset_behavior() -> None:
    """Test that reset method restores clean initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play some moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board = game.board()
    for row in range(15):
        for col in range(15):
            assert board[row][col] is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game state is back to initial
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify that we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS