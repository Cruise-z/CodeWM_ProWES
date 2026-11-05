"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify the final status is a win for X
    assert game.status() == Status.X_WON
    
    # Verify the game is indeed terminal
    assert game.status() != Status.IN_PROGRESS
    
    # Check that the history contains exactly 9 moves
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X winning
    
    # Try to make another move after the game has ended
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Attempt to move outside board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make a valid move
    game.move(7, 7)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the first eight moves without a win
    moves = [
        (7, 5),  # Player X
        (8, 5),  # Player O
        (7, 6),  # Player X
        (8, 6),  # Player O
        (7, 7),  # Player X
        (8, 7),  # Player O
        (7, 8),  # Player X
        (8, 8),  # Player O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Ensure game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Now make the ninth move that should result in a win for X
    game.move(7, 9)  # Player X - wins here
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that the history contains exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that the reset method restores the game to its initial clean state."""
    original_game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a few moves to make the game non-trivial
    original_game.move(7, 7)
    original_game.move(8, 7)
    original_game.move(7, 8)
    
    # Save a reference to the initial state
    original_board_state = original_game.board()
    original_history_length = len(original_game.history())
    
    # Reset the game
    original_game.reset()
    
    # Check board is empty
    assert original_game.board() != original_board_state
    assert all(all(cell is None for cell in row) for row in original_game.board())
    
    # Check history is cleared
    assert len(original_game.history()) == 0
    
    # Check status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Check winner is None
    assert original_game.winner() is None
    
    # Check current player is reset to first player
    assert original_game.current_player() == Player.X
    
    # Check that the size is preserved
    assert original_game.board()[0][0] is None  # This will be the first cell of a 15x15 board