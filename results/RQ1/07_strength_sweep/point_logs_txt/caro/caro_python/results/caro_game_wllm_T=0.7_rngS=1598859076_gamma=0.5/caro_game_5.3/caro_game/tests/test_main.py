"""
Protocol-level automated tests for the Caro game implementation.

These tests verify:
1. Runtime wiring: import Main and caro; construct and run canonical nine-move demo
2. Core behaviors:
   - Validation precedence: GameOverError before other validations
   - Canonical nine-move horizontal win
   - Reset behavior restoring clean state
   - Error paths (InvalidMoveError for out-of-bounds/occupied)

All tests are headless and deterministic, importing only:
- Main
- caro (the package itself)
- caro.errors (error types for assertion)
- caro.types (Player/Status enums for assertions)
"""
import sys
from typing import List

# Import test targets
from Main import run_demo
import caro
from caro.errors import InvalidMoveError, GameOverError
from caro.types import Player, Status


def test_runtime_wiring():
    """Verify the Main.py entrypoint constructs and executes demo correctly."""
    # Import and run the demo
    game = run_demo()
    
    # Assert the final status is X_WON
    assert game.status() == Status.X_WON


def test_canonical_nine_move_horizontal_win():
    """Verify the exact canonical nine-move sequence leads to X win on 9th move."""
    # Reconstruct the game state from scratch
    game = caro.CaroGame()
    
    # The exact moves from the demo
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8), 
        (7, 4), (7, 9), (7, 3), (7, 10), 
        (7, 2)  
    ]

    # Play the first 8 moves, should remain in progress
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # After 8 moves, should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History grows
        assert len(game.history()) == i + 1

    # Play the 9th move, should result in win
    game.move(moves[8][0], moves[8][1])
    # Verify the win
    assert game.status() == Status.X_WON
    # Verify the winner is X
    assert game.winner() == Player.X
    # History is complete
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is thrown before other validations if game is over."""
    # First, run a full demo
    game = run_demo()
    # Game is over now
    assert game.status() == Status.X_WON
    
    # Trying to move after game over raises GameOverError
    try:
        # Any move at any position should raise
        game.move(0, 0) 
    except GameOverError:
        # Expected
        pass
    else:
        # Unexpected - no error raised 
        raise AssertionError("Expected GameOverError when moving after game ended")


def test_invalid_move_errors_during_in_progress():
    """Test invalid move errors during an in-progress game.
    
    Should raise InvalidMoveError for:
        - Out-of-bounds moves  
        - Occupied cell moves
    
    These should NOT mutate state during validation.
    """
    game = caro.CaroGame()
    
    # Test out of bounds - negative row
    try:
        game.move(-1, 0)
        raise AssertionError("Expected InvalidMoveError for negative row.")
    except InvalidMoveError:
        # Expected
        pass 

    # Test out of bounds - negative col
    try:
        game.move(0, -1)
        raise AssertionError("Expected InvalidMoveError for negative col.")        
    except InvalidMoveError:
        # Expected
        pass 

    # Test out of bounds - exceeds size
    try:
        game.move(0, 15) 
        raise AssertionError("Expected InvalidMoveError for large col.")        
    except InvalidMoveError:
        # Expected
        pass 

    # Test occupied cell
    # Make one legal move first
    game.move(0, 0) 
    # Now try that cell
    try:
        game.move(0, 0) 
        raise AssertionError("Expected InvalidMoveError for occupied cell")
    except InvalidMoveError:
        # Expected
        pass 

    # Verify original board state unchanged (no mutation during validation)
    board_state = game.board()
    # First move was at 0,0 and should be set to X
    expected_first_move = board_state[0][0]
    # Check that only that cell was set to X, others None
    # Since we only played one move, all else should be none
    # Check the first 5 rows/columns are all None except (0,0) 
    # Or iterate to make sure only (0,0) is X
    total_stones_on_board = sum(
        1 for row in board_state 
        for cell in row 
        if cell is not None
    )
    # There is only 1 stone on the board now
    assert total_stones_on_board == 1  
    # The single stone should be at 0,0 and should be X
    assert expected_first_move == Player.X


def test_reset_behavior():
    """Test reset method properly restores initial clean state."""  
    
    # Start fresh game
    game = caro.CaroGame()
    
    # Play the 9 move canonical sequence 
    moves = [
        (7, 6), (7, 7), (7, 5), (7, 8), 
        (7, 4), (7, 9), (7, 3), (7, 10), 
        (7, 2)  
    ]

    # Play the moves, should win
    for row, col in moves[:-1]: # 8 moves, not the win
        game.move(row, col)

    # At 8, should still in progress    
    assert game.status() == Status.IN_PROGRESS
    # History is 8
    assert len(game.history()) == 8
    # No winner 
    assert game.winner() is None
    
    # Reset
    game.reset()

    # New state checks
    # Status back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    # No winner 
    assert game.winner() is None
    # History empty
    assert game.history() == []
    
    # Check that board is completely empty 
    board_state = game.board()
    total_stones_on_board = sum(
        1 for row in board_state 
        for cell in row 
        if cell is not None
    )
    # There are no stones on board 
    assert total_stones_on_board == 0
    
    # Check that start player is X
    # First player defaulted to X
    assert game.current_player() == Player.X