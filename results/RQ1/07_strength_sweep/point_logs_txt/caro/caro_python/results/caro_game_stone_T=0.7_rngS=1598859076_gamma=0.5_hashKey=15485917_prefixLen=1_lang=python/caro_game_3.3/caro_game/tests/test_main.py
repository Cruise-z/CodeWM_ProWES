"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    # Verify last move was X at (7, 11)
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X winning
    
    # Attempting to move after game ends should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to occupy same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should still be in progress after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should create horizontal win for X
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Save initial state
    original_board = game.board()
    original_history = game.history()
    original_player = game.current_player()
    original_status = game.status()
    original_winner = game.winner()
    
    # Reset the game
    game.reset()
    
    # Check board is reset to empty
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Check history is cleared
    assert len(game.history()) == 0
    
    # Check status is reset
    assert game.status() == Status.IN_PROGRESS
    
    # Check winner is reset
    assert game.winner() is None
    
    # Check current player is reset to first player
    assert game.current_player() == Player.X
    
    # Check board dimensions are preserved
    assert len(reset_board) == 15
    assert len(reset_board[0]) == 15