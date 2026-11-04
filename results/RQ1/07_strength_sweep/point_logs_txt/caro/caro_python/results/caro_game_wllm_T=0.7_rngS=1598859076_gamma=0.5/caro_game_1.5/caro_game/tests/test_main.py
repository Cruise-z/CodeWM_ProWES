"""Automated tests for the Caro game implementation, focusing on runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Verify that the runtime demo executes correctly and produces expected results."""
    game = run_demo()
    assert game.status() == Status.X_WON
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    # Verify the final player was X (who made the winning move)
    assert game.current_player() == Player.O  # O's turn would be next, but game ended


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X winning
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to move to same occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # These are the exact moves from the canonical sequence that result in a win
    moves = [
        (7, 0),  # X plays at (7, 0)
        (6, 0),  # O plays at (6, 0)
        (7, 1),  # X plays at (7, 1)
        (6, 1),  # O plays at (6, 1)
        (7, 2),  # X plays at (7, 2)
        (6, 2),  # O plays at (6, 2)
        (7, 3),  # X plays at (7, 3)
        (6, 3),  # O plays at (6, 3)
        (7, 4),  # X plays at (7, 4) - this completes a line of 5 and wins
    ]
    
    # Play first 8 moves, should not result in win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in a win
    game.move(*moves[-1])  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a full game
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # After reset, state should be clean
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Current player should be the first player
    assert game.current_player() == Player.X