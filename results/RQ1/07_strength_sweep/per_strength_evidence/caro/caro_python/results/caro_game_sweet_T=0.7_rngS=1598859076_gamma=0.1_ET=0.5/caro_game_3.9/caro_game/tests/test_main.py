"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should end in X_WON
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell moves."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell move
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # These coordinates form a horizontal line of 5 X's starting at (7,3)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - This completes a horizontal line of 5 X's
    ]
    
    # Play first 8 moves, expecting no win
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move that should result in a win
    game.move(moves[-1][0], moves[-1][1])  # Last move to trigger win
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Reset the game
    original_game.reset()
    
    # Verify the board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(original_game.history()) == 0
    
    # Verify winner is None
    assert original_game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Verify current player is reset to first player
    assert original_game.current_player() == Player.X