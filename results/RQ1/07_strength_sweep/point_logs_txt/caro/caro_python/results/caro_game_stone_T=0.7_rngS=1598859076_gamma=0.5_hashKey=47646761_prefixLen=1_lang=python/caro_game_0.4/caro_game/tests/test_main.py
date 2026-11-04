"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime wiring works correctly."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is not empty
    board_state = final_game.board()
    assert any(any(cell is not None for cell in row) for row in board_state)


def test_validation_precedence():
    """Test that validation precedence is correct."""
    game = CaroGame()
    
    # First, make some valid moves to get into progress
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    
    # Now try to make another move, which should succeed
    game.move(7, 9)  # This should win
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)
    
    # Try to make an invalid move out of bounds
    game2 = CaroGame()
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 5)
    
    # Try to make an invalid move on occupied cell
    game3 = CaroGame()
    game3.move(7, 5)
    with pytest.raises(InvalidMoveError):
        game3.move(7, 5)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make the first 8 moves without winning
    moves = [
        (7, 5), (6, 5),  # X, O
        (7, 6), (6, 6),  # X, O
        (7, 7), (6, 7),  # X, O
        (7, 8), (6, 8),  # X, O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move except the last, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move that should result in a win
    game.move(7, 9)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to initial state."""
    game = CaroGame()
    
    # Make a few moves
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    
    # Get the initial state
    initial_board = game.board()
    initial_status = game.status()
    initial_winner = game.winner()
    initial_history = game.history()
    initial_current_player = game.current_player()
    
    # Reset the game
    game.reset()
    
    # Check that the board is empty
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is restored to first player
    assert game.current_player() == Player.X
    
    # Check that the board size is preserved
    assert len(reset_board) == 15
    assert len(reset_board[0]) == 15