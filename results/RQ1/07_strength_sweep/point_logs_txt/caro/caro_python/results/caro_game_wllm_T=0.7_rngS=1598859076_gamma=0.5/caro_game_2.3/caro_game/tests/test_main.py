"""Automated tests for the Caro game runtime and core behaviors."""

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
    
    # Verify the final player is X (the winner)
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    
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
    game.move(7, 6)  # Make a valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to move to the same occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame(size=15, first_player=Player.X)
    
    # These moves should result in a horizontal win for X on the 9th move
    # The pattern forms a line: (7,6) through (7,10) horizontally
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # Make first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col)
        # Game should still be in progress after first 8 moves
        assert game.status() == Status.IN_PROGRESS
        # Player should have alternated correctly
        if i % 2 == 0:  # X's turn
            assert game.current_player() == Player.O
        else:  # O's turn
            assert game.current_player() == Player.X
    
    # Make the 9th move which should result in a win
    game.move(*moves[-1])  # Last move
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    # Winner should be X
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    # Start a fresh game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves to change the game state
    game.move(7, 6)
    game.move(6, 6)
    
    # Verify the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # After reset, the game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # The board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None