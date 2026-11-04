"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify the current player is still Player.X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Attempt to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(0, 0)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the demo
    moves = [
        (0, 0),  # X first
        (1, 0),  # O second
        (0, 1),  # X third
        (1, 1),  # O fourth
        (0, 2),  # X fifth
        (1, 2),  # O sixth
        (0, 3),  # X seventh
        (1, 3),  # O eighth
        (0, 4),  # X ninth - completes horizontal line of 5
    ]
    
    # Play first 8 moves, should not result in win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Winner should be None
        assert game.winner() is None
    
    # Make the ninth move
    game.move(0, 4)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the state
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Record the initial state
    initial_board = original_game.board()
    initial_history = original_game.history()
    initial_status = original_game.status()
    initial_winner = original_game.winner()
    initial_current_player = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # Check that board is empty
    reset_board = original_game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert original_game.history() == []
    
    # Check that status is reset to IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Check that winner is reset to None
    assert original_game.winner() is None
    
    # Check that current player is reset to first player
    assert original_game.current_player() == Player.X
    
    # Verify that the reset game behaves like a new game
    assert original_game.board() != initial_board
    assert original_game.history() != initial_history
    assert original_game.status() != initial_status
    assert original_game.winner() != initial_winner
    assert original_game.current_player() != initial_current_player