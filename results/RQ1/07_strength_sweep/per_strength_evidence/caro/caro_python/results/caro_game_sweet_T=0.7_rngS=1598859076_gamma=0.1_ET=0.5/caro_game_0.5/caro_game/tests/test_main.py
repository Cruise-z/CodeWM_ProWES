"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = game.board()
    assert board_state[7][10] == Player.X  # X wins at (7, 10)


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X winning
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game should remain in X_WON status
    assert game.status() == Status.X_WON
    
    # History should not have changed
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for invalid moves."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to same cell
    
    # Game should remain in IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # History should have one move
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence that results in a horizontal win."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the demo
    moves = [
        (7, 6), (8, 6),  # O places at (8,6) to block
        (7, 7), (8, 7),  # O places at (8,7) to block  
        (7, 8), (8, 8),  # O places at (8,8) to block
        (7, 9), (8, 9),  # O places at (8,9) to block
        (7, 10),         # X wins here (horizontal line: 7,6 to 7,10)
    ]
    
    # Execute each move and verify no win until the last one
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Last move should result in a win
    game.move(7, 10)
    assert game.status() == Status.X_WON
    
    # Verify the winning move was recorded
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 10
    assert game.history()[-1].player == Player.X
    
    # Verify the winner is correctly set
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset properly restores the game to its initial state."""
    original_game = CaroGame(first_player=Player.X)
    
    # Play some moves
    original_game.move(7, 7)
    original_game.move(8, 8)
    
    # Save initial state
    initial_board = original_game.board()
    initial_history = original_game.history()
    initial_status = original_game.status()
    initial_winner = original_game.winner()
    initial_player = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # Verify board is empty
    reset_board = original_game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(original_game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert original_game.winner() is None
    
    # Verify current player is restored to first player
    assert original_game.current_player() == Player.X
    
    # Verify that resetting again works the same way
    original_game.reset()
    reset_board = original_game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    assert len(original_game.history()) == 0
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X