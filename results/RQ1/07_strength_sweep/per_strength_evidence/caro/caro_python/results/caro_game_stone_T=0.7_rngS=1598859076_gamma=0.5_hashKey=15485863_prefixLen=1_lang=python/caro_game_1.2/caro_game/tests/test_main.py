"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    # Check that the winning line (row 7, cols 5-9) is filled with X
    for col in range(5, 10):
        assert board_state[7][col] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves to create a win for X
    moves = [(7, 5), (8, 5), (7, 6), (8, 6), (7, 7), (8, 7), (7, 8), (8, 8), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """Test the specific canonical nine-move sequence that creates a horizontal win."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    moves = [(7, 5), (8, 5), (7, 6), (8, 6), (7, 7), (8, 7), (7, 8), (8, 8)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win after moves 1-8
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Play the 9th move which should result in a win
    game.move(7, 9)  # This completes a horizontal line of 5 X's
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the winning move is recorded correctly
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 9
    assert winning_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play several moves to change the game state
    game.move(7, 7)
    game.move(8, 8)
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset brings back initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should reset to first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None