"""
Protocol-level tests for the Caro game implementation.

These tests verify:
- Runtime wiring: Main.py can be imported and executed correctly
- Core behaviors: Validation precedence, canonical nine-move horizontal win,
  reset behavior, and error paths
"""

import sys
from typing import List

# Import test targets
import Main
import caro
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime entrypoint works correctly and returns a terminal game state."""
    # Import and run the demo
    game = Main.run_demo()
    
    # Verify final state matches expectations
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make enough moves to end the game
    moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in a terminal state
    assert game.status() == Status.X_WON
    
    # Any further attempt to move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Expected GameOverError to be raised"
    except GameOverError:
        pass  # Expected
    
    # Game state should remain unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test invalid move out of bounds (row < 0)
    try:
        game.move(-1, 0)
        assert False, "Expected InvalidMoveError to be raised"
    except InvalidMoveError:
        pass  # Expected
    
    # Test invalid move out of bounds (col < 0)
    try:
        game.move(0, -1)
        assert False, "Expected InvalidMoveError to be raised"
    except InvalidMoveError:
        pass  # Expected
    
    # Test invalid move out of bounds (row > max)
    try:
        game.move(15, 0)
        assert False, "Expected InvalidMoveError to be raised"
    except InvalidMoveError:
        pass  # Expected
    
    # Test invalid move out of bounds (col > max)
    try:
        game.move(0, 15)
        assert False, "Expected InvalidMoveError to be raised"
    except InvalidMoveError:
        pass  # Expected
    
    # Make one legal move to put a stone on the board
    game.move(0, 0)
    
    # Now test moving to an occupied cell
    try:
        game.move(0, 0)
        assert False, "Expected InvalidMoveError to be raised"
    except InvalidMoveError:
        pass  # Expected
    
    # Game state should remain consistent
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that results in a horizontal win."""
    game = CaroGame()
    
    # Play through the canonical sequence step by step
    expected_positions = [
        (7, 3), (8, 3), (7, 4), (8, 4), (7, 5),
        (8, 5), (7, 6), (8, 6), (7, 7)
    ]
    
    # Check each intermediate game state
    for i, (row, col) in enumerate(expected_positions):
        # Check that the current board is in correct pre-move state for the given move number
        expected_history_length = i
        actual_history_length = len(game.history())
        assert (
            actual_history_length == expected_history_length
        ), f"History wrong size before move {i}: expected {expected_history_length}, got {actual_history_length}"
        
        # Make move
        game.move(row, col)
        
        # Check that the history has the new element
        expected_history_length = i + 1
        actual_history_length = len(game.history())
        assert (
            actual_history_length == expected_history_length
        ), f"History wrong size after move {i}: expected {expected_history_length}, got {actual_history_length}"
        
        expected_move = Move(row, col, Player.X if i % 2 == 0 else Player.O)
        actual_last_move = game.history()[-1]
        assert (
            actual_last_move == expected_move
        ), f"Unexpected last move. Got: {actual_last_move}, Expected: {expected_move}"
        
        # Check that no victory is declared yet except maybe the very last move
        expected_status_after_move = Status.IN_PROGRESS if i < 8 else Status.X_WON
        actual_status_after_move = game.status()
        assert (
            actual_status_after_move == expected_status_after_move
        ), f"Status wrong after move {i}: expected {expected_status_after_move}, got {actual_status_after_move}"
        
        # Check that no winner is declared yet except maybe the very last move
        expected_winner_after_move = None if i < 8 else Player.X
        actual_winner_after_move = game.winner()
        assert (
            actual_winner_after_move == expected_winner_after_move
        ), f"Winner wrong after move {i}: expected {expected_winner_after_move}, got {actual_winner_after_move}"
    
    # At end we should have 9 moves, a winner, and game over
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the game correctly resets to initial state."""
    # Create game and perform some moves
    original_game = CaroGame()
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        original_game.move(row, col)
    
    # Reset the game
    original_game.reset()
    
    # Check that the board is empty and reset correctly
    expected_board_size = 15
    actual_board_size = len(original_game.board())
    assert (
        actual_board_size == expected_board_size
    ), f"Board wrong size after reset. Got: {actual_board_size}, Expected: {expected_board_size}"
    
    expected_empty_cell = None
    for row in range(len(original_game.board())):
        for col in range(len(original_game.board()[0])):
            actual_value = original_game.board()[row][col]
            assert (
                actual_value == expected_empty_cell
            ), f"Cell at ({row},{col}) not None after reset. Got: {actual_value}"
    
    # Check that no move history is kept
    expected_history_size = 0
    actual_history_size = len(original_game.history())
    assert (
        actual_history_size == expected_history_size
    ), f"History not cleared after reset. Got: {actual_history_size}, Expected: {expected_history_size}"
    
    # Check that no winner is declared
    expected_winner = None
    actual_winner = original_game.winner()
    assert (
        actual_winner == expected_winner
    ), f"Winner incorrectly reset. Got: {actual_winner}, Expected: {expected_winner}"
    
    # Check that the game state is in progress again
    expected_status = Status.IN_PROGRESS
    actual_status = original_game.status()
    assert (
        actual_status == expected_status
    ), f"Status wrong after reset. Got: {actual_status}, Expected: {expected_status}"
    
    # Check that the current player is reset correctly to first player
    expected_current_player = Player.X
    actual_current_player = original_game.current_player()
    assert (
        actual_current_player == expected_current_player
    ), f"Current player not reset. Got: {actual_current_player}, Expected: {expected_current_player}"