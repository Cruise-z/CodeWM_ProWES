"""Automated tests for the Caro game implementation, focusing on runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Verify that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify all moves were made by Player.X
    for move in game.history():
        assert move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in a won game
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Make a valid move first
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves (no win yet)
    for col in range(8):
        game.move(7, col)
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        # Verify current player hasn't changed yet (should still be X)
        assert game.current_player() == Player.X
    
    # Make the 9th move which should cause X to win
    game.move(7, 8)
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify the history has 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is back to first player (X)
    assert game.current_player() == Player.X