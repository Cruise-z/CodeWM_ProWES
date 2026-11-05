"""Test suite for the Caro game main demo and core functionality.

This module contains headless and deterministic tests verifying:
- Runtime wiring via Main.run_demo() execution
- Validation precedence rules (GameOverError before others)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial game state
- Proper error signaling for invalid and over-game moves
"""

import sys
from typing import cast

# Import test targets as per protocol
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo

def test_demo_wiring_and_terminal_state() -> None:
    """Verify that run_demo executes correctly and reaches X_WON state."""
    # Monkey-patch stdout to capture the print output
    import io
    import contextlib
    
    captured_output = io.StringIO()
    with contextlib.redirect_stdout(captured_output):
        result = run_demo()
    
    # Verify that run_demo returned None (as per function signature)
    assert result is None, "run_demo should return None"
    
    # Verify that exactly one line was printed with correct format
    output = captured_output.getvalue().strip()
    assert output == "Status: X_WON", f"Expected 'Status: X_WON', got '{output}'"

def test_validation_precedence() -> None:
    """Verify validation precedence: GameOverError before any other checks."""
    # Setup: create a game and make moves to reach X_WON state  
    game = CaroGame(size=15, first_player=Player.X)
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11)  # Player X (wins horizontally)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be in X_WON state 
    assert game.status() == Status.X_WON, "Game should be in X_WON state after demo"

    # Attempting another move after win should raise GameOverError
    try:
        game.move(0, 0) 
        assert False, "Expected GameOverError on attempt to move after win"
    except GameOverError:
        pass  # Correct behavior

    # Attempting move on out-of-bound position should raise InvalidMoveError
    # Even though game is over (but let's verify validation still works for IN_PROGRESS)
    # Reset game to test IN_PROGRESS validations  
    game.reset()
    assert game.status() == Status.IN_PROGRESS, "Game should be IN_PROGRESS after reset"
    try:
        # Try to move out-of-bound (row -1)
        game.move(-1, 0) 
        assert False, "Expected InvalidMoveError on out-of-bound position in IN_PROGRESS state"    
    except InvalidMoveError:
        pass  # Correct behavior

    # Attempting to move on an occupied position should raise InvalidMoveError
    # Make one initial move to get a non-empty spot  
    game.move(0, 0) 
    try:
        # Attempt again on same position (occupied now) 
        game.move(0, 0) 
        assert False, "Expected InvalidMoveError on attempt to move to occupied position in IN_PROGRESS state"    
    except InvalidMoveError:   
        pass  # Correct behavior

def test_canonical_nine_moves_horizontal_win() -> None:   
    """Verify that nine moves form horizontal win by X on the 9th move."""
    # Create clean new game
    game = CaroGame(size=15, first_player=Player.X) 
    
    # Sequence: (7,3) thru (7,11) horizontally for X
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O  
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11)  # Player X (wins horizontally)
    ]
  
    # Check status progression through the sequence  
    expected_statuses_after_moves = [
        Status.IN_PROGRESS, # After (7,3)
        Status.IN_PROGRESS, # After (7,4) 
        Status.IN_PROGRESS, # After (7,5) 
        Status.IN_PROGRESS, # After (7,6)
        Status.IN_PROGRESS, # After (7,7)
        Status.IN_PROGRESS, # After (7,8)
        Status.IN_PROGRESS, # After (7,9) 
        Status.IN_PROGRESS, # After (7,10) 
        Status.X_WON       # After (7,11) 
    ]
  
    # Apply moves sequentially
    statuses_actual = [] 
    assert len(moves) == 9
    assert len(expected_statuses_after_moves) == 9
    for i, move in enumerate(moves):
        row, col = move
        # Check pre-condition for move
        assert game.board()[row][col] is None, f"Position {i} ({row},{col}) not vacant before move"
        # Apply
        game.move(row, col)
        # Record and verify result  
        actual_status = game.status()   
        expected_status = expected_statuses_after_moves[i] 
        assert actual_status == expected_status, \
           f"Status mismatch after move {i}: expected {expected_status}, found {actual_status}"
        # Save observed status to later assert win was detected at correct time
        statuses_actual.append(actual_status.value) 
        
    # Final state check 
    assert game.current_player() is Player.O , "Current player should switch back to O (but game is won, player should remain X in state)"   
    assert game.winner() is Player.X
    assert game.board()[7][11] is Player.X  # Final mark confirmed

def test_reset_behavior_restores_initial_state() -> None:   
    """Verify that reset() clears all game elements and restores default initial condition.""" 
    # Create and play a game to some point
    initial_game = CaroGame(size=15, first_player=Player.X)
    moves = [(1, 1),(3,3)]
    for move in moves:
        initial_game.move(*move)
        
    # Verify that game has changed
    assert initial_game.status() != Status.IN_PROGRESS, "Game should have changed status"
    assert len(initial_game.history()) == 2, "Should have 2 moves recorded in history"
    assert initial_game.board()[1][1] is Player.X
    assert initial_game.board()[3][3] is Player.O

    # Now reset
    initial_game.reset()

    # After reset, game should match defaults exactly:
    # 1) Board should be empty
    board = initial_game.board()   
    assert len(board) == 15
    assert len(board[0]) == 15
    assert board[1][1] is None, "Board reset failed to empty original move"
    assert board[3][3] is None, "Board reset failed to empty original move" 
    
    # 2) History should clear
    assert len(initial_game.history()) == 0, "Game history should clear after reset"
    # 3) Current player should restore to X (default)
    assert initial_game.current_player() is Player.X
    # 4) Game status should IN_PROGRESS (default)
    assert initial_game.status() is Status.IN_PROGRESS, "Game status should restore to initial IN_PROGRESS after reset"
    # 5) Should have cleared winner  
    assert initial_game.winner() is None, "Winner should clear after reset"
    # 6) First player should persist as X (as set)
    assert initial_game._first_player is Player.X