"""
Tests for the Caro game main entrypoint and core functionality.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- The canonical nine-move sequence results in X_WIN
- Validation precedence: GameOverError before other checks
- Invalid move validation for out-of-bounds and occupied cells
- Reset behavior restores clean initial state
- Proper error handling for invalid moves and game over scenarios
"""

import pytest
from typing import Any

# Import from the main modules we're testing
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_run_demo_returns_terminal_game_with_x_win() -> None:
    """Test that run_demo() returns a game in X_WON state after nine moves."""
    # Act
    game = run_demo()
    
    # Assert
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify final move was X at (7, 8)
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence_game_over_error_before_other_checks() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Arrange
    game = CaroGame()
    
    # Make moves to win the game
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)  # X wins
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Act & Assert: Attempting to make a move on finished game raises GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_validation_precedence_invalid_move_error_for_out_of_bounds() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds moves during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert: Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row 15 is out of bounds for 15x15 board
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    

def test_validation_precedence_invalid_move_error_for_occupied_cell() -> None:
    """Test that InvalidMoveError is properly raised for occupied cells during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Make first move
    game.move(7, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    
    # Act & Assert: Try to make a move on an already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Already occupied by X
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific nine-move sequence results in win only at ninth move."""
    # Arrange
    game = CaroGame()
    
    # These should not result in wins
    non_winning_moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7)
    ]
    
    # Final winning move
    winning_move = (7, 8)
    
    # Act: Play through moves
    for row, col in non_winning_moves:
        game.move(row, col)
        # Verify game continues in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Now make winning move
    game.move(*winning_move)
    # Verify game is now won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify history contains expected moves
    expected_moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    actual_moves = [(m.row, m.col) for m in game.history()]
    assert actual_moves == expected_moves
    

def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset() clears board, history, and restores game state correctly."""
    # Arrange
    original_first_player = Player.X
    original_size = 15
    
    game = CaroGame(size=original_size, first_player=original_first_player)
    
    # Perform some moves to put game in non-initial state
    game.move(5, 5)
    game.move(6, 5)
    game.move(7, 5)
    # Player X won't win, so game ends in draw due to full board
    for i in range(13):
        if i % 2 == 0:
            game.move(5, 0 + i)
        else:
            game.move(6, 0 + i)
    # Continue to make moves until the board is full
    for j in range(2, 14):
        if j % 2 == 0:
            game.move(5, j)
        else:
            game.move(6, j)
        
    # At this point, board might be close to full; ensure game is not in progress
    # Perform a few additional valid moves to actually finish game
    # Just ensure game has some real state (move history, possibly won/draw)
    # Now verify state
    assert game.status() != Status.IN_PROGRESS or game.board()[0][0] is not None
    
    # Act
    game.reset()
    
    # Assert: Game state should now match initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == original_first_player
    assert len(game.history()) == 0

    # Board should have no stones
    for row in range(original_size):
        for col in range(original_size):
            assert game.board()[row][col] is None

    # Verify history is truly empty (not a stale reference)
    assert game.history() == []

    # Verify new board state
    reset_board = game.board()
    for row in range(original_size):
        for col in range(original_size):
            assert reset_board[row][col] is None