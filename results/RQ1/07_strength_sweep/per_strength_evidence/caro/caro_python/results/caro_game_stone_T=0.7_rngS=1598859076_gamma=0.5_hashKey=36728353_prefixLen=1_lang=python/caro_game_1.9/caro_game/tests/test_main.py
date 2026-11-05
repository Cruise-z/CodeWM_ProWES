"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X
    assert len(game.history()) == 9
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This creates a won game
    
    # Attempting to make a move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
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
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first eight moves (no win)
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in a win for X
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is first player
    assert game.current_player() == Player.X