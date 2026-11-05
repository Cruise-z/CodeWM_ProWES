"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo function
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the expected configuration
    board = final_game.board()
    assert board[7][1] == Player.X  # The winning move
    assert board[7][2] == Player.X
    assert board[7][3] == Player.X
    assert board[7][4] == Player.X
    assert board[7][5] == Player.X
    
    # Verify that the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move in history is the winning move
    assert history[-1].row == 7
    assert history[-1].col == 1
    assert history[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end in X_WON
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even though the board is full, we should not be able to move
    assert game.status() == Status.X_WON


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Perform the first 8 moves without winning
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 4),  # X move 2
        (7, 7),  # O move 2
        (7, 3),  # X move 3
        (7, 8),  # O move 3
        (7, 2),  # X move 4
        (7, 9),  # O move 4
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move except the 8th, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move that results in a win
    game.move(7, 1)  # X wins by completing row 7 with 5 X's
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    original_game = CaroGame()
    
    # Perform some moves to change the state
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Store original state info
    original_board = original_game.board()
    original_history = original_game.history()
    original_status = original_game.status()
    original_current_player = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # After reset, game should be back to initial state
    reset_board = original_game.board()
    reset_history = original_game.history()
    reset_status = original_game.status()
    reset_current_player = original_game.current_player()
    
    # Board should be empty
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(reset_history) == 0
    
    # Status should be IN_PROGRESS
    assert reset_status == Status.IN_PROGRESS
    
    # Current player should be first player (X by default)
    assert reset_current_player == Player.X
    
    # Game should not have a winner
    assert original_game.winner() is None