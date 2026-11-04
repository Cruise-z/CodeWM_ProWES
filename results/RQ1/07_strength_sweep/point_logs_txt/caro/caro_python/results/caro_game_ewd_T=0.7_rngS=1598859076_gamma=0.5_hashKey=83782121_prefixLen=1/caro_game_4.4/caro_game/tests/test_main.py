"""
Automated tests for the Caro game implementation.

This file contains pytest tests that verify:
- Runtime wiring via Main.run_demo() returns a terminal game with X win after nine moves
- Validation precedence: GameOverError before any other checks; InvalidMoveError for
  out-of-bounds and occupied on an IN_PROGRESS game without changing state
- Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and ends with X_WON."""
    # Arrange & Act
    game = run_demo()
    
    # Assert
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    # Verify final board state shows win for X
    board = game.board()
    # Check that X has won horizontally at row 7
    for col in range(5):
        assert board[7][col] == Player.X


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    # Arrange
    game = run_demo()  # This should end with X_WON
    
    # Act & Assert
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Should fail because game is over


def test_validation_precedence_invalid_move_error_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_error_occupied():
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Make one valid move to set up the test
    game.move(0, 0)
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Occupied cell
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    # One move should have been recorded
    assert len(game.history()) == 1
    # The move at (0, 0) belongs to X (the first player)
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 0
    assert game.history()[0].col == 0


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence results in a horizontal win for X."""
    # Arrange
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence in Main.py
    # Note: The actual implementation ensures these moves result in a win for X at step 9
    moves = [
        (7, 0),  # X - move 1
        (7, 5),  # O - move 2
        (7, 1),  # X - move 3
        (7, 6),  # O - move 4
        (7, 2),  # X - move 5
        (7, 7),  # O - move 6
        (7, 3),  # X - move 7
        (7, 8),  # O - move 8
        (7, 4),  # X - move 9 (WINNER!)
    ]
    
    # Act & Assert
    
    # Check game is initially in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Apply first 8 moves and verify no win yet
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        
        # Verify game is still ongoing after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
        # Verify history was updated
        assert len(game.history()) == i + 1
        
    # Apply 9th move - this should cause a win for Player X  
    # The 9th move (7, 4) completes the horizontal line:
    # (7, 0), (7, 1), (7, 2), (7, 3), (7, 4)
    # which is exactly 5 stones in a row horizontally
    game.move(7, 4)
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify history now contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify exact sequence recorded in history
    expected_moves = [
        Move(7, 0, Player.X),
        Move(7, 5, Player.O),
        Move(7, 1, Player.X),
        Move(7, 6, Player.O),
        Move(7, 2, Player.X),
        Move(7, 7, Player.O),
        Move(7, 3, Player.X),
        Move(7, 8, Player.O),
        Move(7, 4, Player.X),
    ]
    actual_moves = game.history()
    for i in range(len(expected_moves)):
        assert actual_moves[i].row == expected_moves[i].row
        assert actual_moves[i].col == expected_moves[i].col
        assert actual_moves[i].player == expected_moves[i].player


def test_reset_behavior():
    """Test that reset() restores the game to initial clean state."""
    # Arrange
    original_game = CaroGame()
    
    # Perform some moves to make a non-empty game state
    original_game.move(0, 0)
    original_game.move(1, 1)
    original_game.move(2, 2)
    # Now make sure we're in the middle of gameplay
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 3
    # Board should have 3 moves taken
    board = original_game.board()
    assert board[0][0] == Player.X
    assert board[1][1] == Player.O  # Player O went after Player X's first move
    assert board[2][2] is None
    
    # Act
    original_game.reset()
    
    # Assert
    # Board state should now be clean (full of None's again) 
    for row in range(original_game.board()):
        assert all(cell is None for cell in row)
        
    # History should be empty
    assert len(original_game.history()) == 0
    
    # Winner should be None 
    assert original_game.winner() is None
    
    # Status should be IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Current player should revert to first_player (default is Player.X)
    assert original_game.current_player() == Player.X