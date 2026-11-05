"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to end the game (X wins)
    # Sequence to create horizontal win for X: (0,0) through (0,4)
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Even invalid moves (like out of bounds) should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # History should not have changed
    assert len(game.history()) == 9


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # The sequence: (0,0) to (0,8) with alternating players
    # This should create a win for X on the 9th move (0,4)
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)]
    
    # Play first 8 moves - no win expected
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play 9th move - win expected for X
    game.move(0, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history contains all 9 moves
    assert len(game.history()) == 9
    assert game.history()[-1].player == Player.X
    assert game.history()[-1].row == 0
    assert game.history()[-1].col == 4


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make a few moves
    game.move(0, 0)
    game.move(1, 0)
    
    # Verify game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on occupied cell
    
    # Verify game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.board()[0][0] == Player.X