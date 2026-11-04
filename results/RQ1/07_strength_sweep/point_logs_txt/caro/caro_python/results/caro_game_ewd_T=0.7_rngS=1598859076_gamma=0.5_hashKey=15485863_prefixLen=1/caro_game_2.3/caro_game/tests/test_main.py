"""Automated tests verifying the Caro game runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON status
    
    # Attempting to move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Should fail as cell is now occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in horizontal win on ninth move."""
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 0),  # X plays at (7, 0)
        (6, 0),  # O plays at (6, 0)
        (7, 1),  # X plays at (7, 1)
        (6, 1),  # O plays at (6, 1)
        (7, 2),  # X plays at (7, 2)
        (6, 2),  # O plays at (6, 2)
        (7, 3),  # X plays at (7, 3)
        (6, 3),  # O plays at (6, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Ensure game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move that creates horizontal win for X
    game.move(7, 4)  # X plays at (7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores game to pristine initial state."""
    game = run_demo()  # Start with a completed game
    
    # Verify game is in terminal state
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None