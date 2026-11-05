"""Automated tests for the Caro game main module and core functionality.

This test file verifies the runtime wiring, canonical nine-move horizontal win,
validation precedence, reset behavior, and error paths as specified in the design.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the board state reflects the moves
    board_state = final_game.board()
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.X
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X
    
    # Verify no moves were made after the game ended
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    # Create a game and finish it
    game = CaroGame()
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - win for X
    ]
    
    # Make all moves to end game
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
        
    # Verify state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Test occupied cell
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame()
    
    # Make first 8 moves (no win)
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    
    # Check that game is still in progress before making moves
    assert game.status() == Status.IN_PROGRESS
    
    # Make moves one by one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move except last, game should still be in progress
        if i < len(moves) - 1:
            assert game.status() == Status.IN_PROGRESS
    
    # Check board state to make sure cells are filled
    board = game.board()
    for i in range(4):
        assert board[7][i] == Player.X
        assert board[6][i] == Player.O
        
    # Now make the ninth move which should create a win
    game.move(7, 4)  # X - should win
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have 9 moves now
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores game to initial clean state."""
    # Create and play a game
    game = CaroGame()
    
    # Make some moves
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board = game.board()
    for i in range(15):
        for j in range(15):
            assert board[i][j] is None
    
    # Verify we can make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1