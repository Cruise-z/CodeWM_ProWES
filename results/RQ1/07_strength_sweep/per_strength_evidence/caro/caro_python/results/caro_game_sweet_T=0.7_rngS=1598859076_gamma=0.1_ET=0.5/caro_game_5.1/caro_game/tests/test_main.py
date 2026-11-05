"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was by Player X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Construct a fresh game for this test
    game = CaroGame(first_player=Player.X)
    
    # These moves should lead to a horizontal win for X on the 9th move
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins horizontally
    ]
    
    # Execute moves 1-8: should not result in a win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Ensure game is still in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Last move should result in a win
    game.move(*moves[-1])  # Move 9
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Make some moves to change the game state
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Store initial state properties
    initial_board = original_game.board()
    initial_history = original_game.history()
    initial_status = original_game.status()
    initial_current_player = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # Check that board is reset to empty
    reset_board = original_game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert original_game.history() == []
    
    # Check that status is reset to IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Check that winner is reset to None
    assert original_game.winner() is None
    
    # Check that current player is reset to first player
    assert original_game.current_player() == Player.X
    
    # Check that board state has correct size
    assert len(reset_board) == 15
    assert len(reset_board[0]) == 15