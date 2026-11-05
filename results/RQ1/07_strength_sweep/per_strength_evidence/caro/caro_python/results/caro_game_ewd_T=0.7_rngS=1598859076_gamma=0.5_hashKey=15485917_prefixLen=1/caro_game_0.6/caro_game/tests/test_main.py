"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game, including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration
- Error path handling
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move in history was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board is full or at least has the expected configuration
    board_state = final_game.board()
    assert board_state[7][1] == Player.X  # Last move should be at (7,1)
    assert board_state[7][5] == Player.X  # First move of the winning sequence
    assert board_state[7][6] == Player.O  # Second move of the sequence
    assert board_state[7][4] == Player.X  # Third move of the sequence


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state for X
    moves_to_win = [(7, 5), (7, 6), (7, 4), (7, 7), (7, 3)]
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Now the game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)
    
    # Even an out-of-bounds move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # And an occupied cell move should also raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors_during_in_progress():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell raises InvalidMoveError
    game.move(7, 7)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to move on occupied cell should fail
    assert game.status() == Status.IN_PROGRESS  # Game should remain in progress
    assert len(game.history()) == 1  # History should not grow


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Pre-check: Game should start in IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - Should win here
    ]
    
    # Make each move and verify game state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Before the 9th move, game should still be IN_PROGRESS
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert len(game.history()) == i + 1
        else:
            # On the 9th move, game should be X_WON
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            assert len(game.history()) == 9
            break
    
    # Verify the final board configuration shows the win
    board = game.board()
    assert board[7][1] == Player.X  # Winning move
    assert board[7][2] == Player.X  # Part of the winning line
    assert board[7][3] == Player.X  # Part of the winning line
    assert board[7][4] == Player.X  # Part of the winning line
    assert board[7][5] == Player.X  # Part of the winning line
    assert board[7][6] == Player.O  # Opponent's move
    assert board[7][7] == Player.O  # Opponent's move
    assert board[7][8] == Player.O  # Opponent's move
    assert board[7][9] == Player.O  # Opponent's move


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.O)
    
    # Make some moves to change the game state
    moves = [(7, 5), (7, 6), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # O made first move, so X's turn now
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # The board should be completely empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[0])):
            assert board[row][col] is None
    
    # Try making a new move after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.O  # Should have been O's turn