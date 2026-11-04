"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo function
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    # Check that exactly 9 moves were made
    assert len(final_game.history()) == 9


def test_validation_precedenceGameOverError() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should end with X_WIN
    
    # Try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedenceInvalidMoveError_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedenceInvalidMoveError_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win for X."""
    # Start fresh game
    game = CaroGame()
    
    # The sequence from the original implementation
    moves = [
        (7, 0),  # X's 1st move
        (7, 5),  # O's 1st move
        (7, 1),  # X's 2nd move
        (7, 6),  # O's 2nd move
        (7, 2),  # X's 3rd move
        (7, 7),  # O's 3rd move
        (7, 3),  # X's 4th move
        (7, 8),  # O's 4th move
        (7, 4),  # X's 5th move (this triggers win)
    ]
    
    # Apply moves and verify state progression
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check status before 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # 9th move: X wins
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to initial state."""
    # Start with demo
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # Verify clean state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    
    # Check board is empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check current player is first player
    assert original_game.current_player() == Player.X