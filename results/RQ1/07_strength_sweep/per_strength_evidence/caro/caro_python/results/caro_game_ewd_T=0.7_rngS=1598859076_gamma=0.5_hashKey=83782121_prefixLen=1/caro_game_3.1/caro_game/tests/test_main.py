"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the correct pattern
    board = final_game.board()
    # Check that X has won with 5 in a row horizontally at row 7
    for col in range(5):
        assert board[7][col] == Player.X
    # Check that O has stones at positions (6, 0) through (6, 4)
    for col in range(5):
        assert board[6][col] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game that will end in a win
    game = run_demo()
    
    # Try to make a move after game has ended
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_moves_during_progress():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    # Start a new game
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence creates a win on the ninth move."""
    # Start a new game
    game = CaroGame()
    
    # Track game state through each move
    moves = [
        (7, 0),  # X - 1st move
        (6, 0),  # O - 2nd move
        (7, 1),  # X - 3rd move
        (6, 1),  # O - 4th move
        (7, 2),  # X - 5th move
        (6, 2),  # O - 6th move
        (7, 3),  # X - 7th move
        (6, 3),  # O - 8th move
        (7, 4),  # X - 9th move (should win)
    ]
    
    # Verify no win before 9th move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        # Check move was recorded
        assert len(game.history()) == i + 1
        
    # The 9th move should create a win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Play some moves to get into progress state
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify non-empty board and history
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify board is empty (check one cell)
    board = game.board()
    assert board[0][0] is None
    
    # Verify we can play moves again
    game.move(3, 3)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS