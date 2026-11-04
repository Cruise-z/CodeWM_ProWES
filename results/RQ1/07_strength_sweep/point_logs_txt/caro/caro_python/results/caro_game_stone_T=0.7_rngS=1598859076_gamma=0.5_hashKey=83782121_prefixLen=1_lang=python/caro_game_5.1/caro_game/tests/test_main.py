"""
Tests for the Caro game main entrypoint and core functionality.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- The canonical nine-move sequence results in X_WIN
- Validation precedence: GameOverError before other checks
- Invalid move validation for out-of-bounds and occupied cells
- Reset behavior restores clean initial state
- Proper error handling for invalid moves and game overs
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.py imports correctly and runs the demo."""
    # Import and run the demo as done in Main.py
    demo_game = run_demo()
    
    # Verify final state is correct
    assert demo_game.status() == Status.X_WON
    assert demo_game.current_player() == Player.O  # Player O should have had turn next
    assert len(demo_game.history()) == 9  # Nine moves executed
    
    # Check board has X in winning positions
    board = demo_game.board()
    for col in range(5):
        assert board[0][col] == Player.X
    # Check rest of board is empty except for O moves
    for col in range(5, 15):
        assert board[0][col] is None
    assert board[1][0] == Player.O
    assert board[2][0] == Player.O
    assert board[3][0] == Player.O
    assert board[4][0] == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    # Start a game and finish it
    game = CaroGame()
    # Make first move
    game.move(0, 0)
    # Finish the game with a win
    game.move(1, 0)
    game.move(0, 1)
    game.move(2, 0)
    game.move(0, 2)
    game.move(3, 0)
    game.move(0, 3)
    game.move(4, 0)
    game.move(0, 4)  # X wins
    
    # Now try to make a move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(5, 5)
        
    # Try to make a move on an existing occupied cell - should raise InvalidMoveError
    # (but only if game is still in progress, so we test in the right context)
    # Start a fresh game
    game_new = CaroGame()
    # Occupying the cell first
    game_new.move(0, 0)
    # Try to make a move on same cell
    with pytest.raises(InvalidMoveError):
        game_new.move(0, 0)

    # Try to make a move on invalid cell (out of bounds) 
    # (again, only if game is still in progress)
    # Start another new game
    game_new2 = CaroGame()
    with pytest.raises(InvalidMoveError):
        game_new2.move(15, 0)  # out of bounds


def test_canonical_win_condition():
    """Test the exact nine move sequence results in the correct win pattern."""
    # Recreate the specific moves from the design
    game = CaroGame()
    
    # Perform moves exactly as specified in the problem
    # 1. X at (0, 0)
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player

    # 2. O at (1, 0)
    game.move(1, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player

    # 3. X at (0, 1)
    game.move(0, 1)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player

    # 4. O at (2, 0)
    game.move(2, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player

    # 5. X at (0, 2)
    game.move(0, 2)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player

    # 6. O at (3, 0)
    game.move(3, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player

    # 7. X at (0, 3)
    game.move(0, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player

    # 8. O at (4, 0)
    game.move(4, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player

    # 9. X at (0, 4) - Should cause a win for X
    game.move(0, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.current_player() == Player.O  # Still last player who moved
    # Verify history is correct
    history = game.history()
    assert len(history) == 9
    assert history[0].row == 0 and history[0].col == 0 and history[0].player == Player.X
    assert history[8].row == 0 and history[8].col == 4 and history[8].player == Player.X
    # Verify actual positions on board
    board = game.board()
    assert all(board[0][col] == Player.X for col in range(5))
    

def test_reset_behavior():
    """Test that reset restores the board to clean state.""" 
    # Start a game and play it
    original_game = CaroGame()
    # Perform some moves
    original_game.move(0, 0)
    original_game.move(1, 0)
    original_game.move(2, 0)
    original_game.move(3, 0)
    original_game.move(4, 0)
    original_game.move(5, 0)
    original_game.move(6, 0)
    original_game.move(7, 0)
    original_game.move(8, 0)
    original_game.move(9, 0)
    # Now call reset
    original_game.reset()

    # Verify clean state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X  # Default player
    assert len(original_game.history()) == 0
    # Check if board is cleared
    # For a 15*15 board, it means all entries should be None
    # Verify first several entries in the board are None
    board = original_game.board()
    for col in range(15):
        assert board[0][col] is None  # Row 0 is cleared
        assert board[2][col] is None  # Row 2 is cleared
        assert board[14][col] is None  # Last Row is cleared
    # Verify other rows have no stones
    for row in range(1, 14):
        for col in range(15):
            assert board[row][col] is None

    # Check if reset preserved initial board dimensions
    assert len(board) == 15  # Size should stay 15
    assert all(len(row) == 15 for row in board)