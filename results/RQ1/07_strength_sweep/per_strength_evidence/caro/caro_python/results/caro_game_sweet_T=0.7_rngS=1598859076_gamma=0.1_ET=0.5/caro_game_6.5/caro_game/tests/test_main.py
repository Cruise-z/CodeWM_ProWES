"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify board state has winning line
    board_state = final_game.board()
    # Check that the winning line (horizontal) is correctly placed
    for col in range(3, 12):  # Columns 3 through 11
        assert board_state[7][col] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()  # This leaves the game in X_WON state
    
    # Attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # Move 1: X at (7, 3)
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    
    # Move 2: O at (7, 4) 
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    
    # Move 3: X at (7, 5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    
    # Move 4: O at (7, 6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    
    # Move 5: X at (7, 7)
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Move 6: O at (7, 8)
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS
    
    # Move 7: X at (7, 9)
    game.move(7, 9)
    assert game.status() == Status.IN_PROGRESS
    
    # Move 8: O at (7, 10)
    game.move(7, 10)
    assert game.status() == Status.IN_PROGRESS
    
    # Move 9: X at (7, 11) - This should win for X
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = run_demo()  # Gets game to terminal state
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is reset to first player (X)
    assert game.current_player() == Player.X
    
    # Check that board size is preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15