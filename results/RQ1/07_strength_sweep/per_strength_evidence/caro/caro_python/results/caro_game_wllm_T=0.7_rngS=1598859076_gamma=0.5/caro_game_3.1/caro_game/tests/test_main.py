"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when the game is over."""
    game = run_demo()  # This should end with X winning
    
    # Trying to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell moves during IN_PROGRESS games."""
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
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to move to the same occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # These moves are chosen to create a horizontal win for X on the 9th move
    # Positions: (row, col) pairs
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - This move completes a horizontal line of 5
    ]
    
    # Play the first 8 moves, checking that no win occurs
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move, which should result in X winning
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored."""
    # Start with a completed game
    game = run_demo()
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is the first player
    assert game.current_player() == Player.X