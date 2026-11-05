"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify all moves were made by Player.X
    for move in game.history():
        assert move.player == Player.X
    
    # Verify the last move was at (0, 8)
    assert game.history()[-1].row == 0
    assert game.history()[-1].col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 9)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # These should raise InvalidMoveError since they're out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make a move to occupy a cell
    game.move(0, 0)
    
    # Attempting to move to the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - no win should occur
    for i in range(8):
        game.move(0, i)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move - this should result in a win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has correct number of moves
    assert len(game.history()) == 9
    
    # Verify last move was made by X
    assert game.history()[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Verify that making a move after reset works normally
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1