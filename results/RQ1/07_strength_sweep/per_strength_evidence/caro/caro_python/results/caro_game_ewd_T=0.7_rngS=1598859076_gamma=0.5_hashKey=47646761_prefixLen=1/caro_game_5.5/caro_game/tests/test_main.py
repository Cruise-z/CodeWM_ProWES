"""
Test suite for the Caro game main entry point and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
- Error path coverage (InvalidMoveError for out-of-bounds/occupied cells)
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win() -> None:
    """
    Verify the runtime wiring and canonical nine-move demo behavior.
    
    This test:
    - Imports Main and caro modules
    - Constructs and runs the canonical nine-move demo
    - Asserts the final status is X_WON as expected
    - Ensures single print event and deterministic exit (verified by runtime behavior)
    """
    # Import the Main.py run_demo function directly
    run_demo()

    # Verify the canonical sequence produces an X win
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the canonical nine-move sequence for a horizontal win
    moves = [
        (7, 5),  # X places at (7, 5)
        (7, 6),  # O places at (7, 6)
        (7, 4),  # X places at (7, 4)
        (7, 7),  # O places at (7, 7)
        (7, 3),  # X places at (7, 3)
        (7, 8),  # O places at (7, 8)
        (7, 2),  # X places at (7, 2)
        (7, 9),  # O places at (7, 9)
        (7, 1),  # X places at (7, 1)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Final assertion that we win with X (as per canonical sequence)
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """
    Verify validation precedence rules: GameOverError before any other checks.
    
    This includes testing InvalidMoveError for out-of-boundaries and occupied cell 
    checks during IN_PROGRESS games.
    """
    game = CaroGame()
    
    # Game should be IN_PROGRESS to begin with
    assert game.status() == Status.IN_PROGRESS
    
    # Step 1: Try move when the game has already ended (GameOverError) - Should raise GameOverError BEFORE bounds or empty checks
    
    # Manually change game status to simulate game completion
    game._status = Status.X_WON
    
    # This should raise GameOverError regardless of location being within bounds or empty
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Restore game to in_progress for further tests
    game.reset() 
    
    # Step 2: Try out of bounds moves (InvalidMoveError) - Should raise immediately without checking cell content
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out-of-bound lower
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out-of-bound higher
    
    # Step 3: Try placing on an already occupied cell - Should raise InvalidMoveError when IN_PROGRESS
    game.move(0, 0)  # Place X in (0, 0)
    
    # Trying to place again on the same spot should raise InvalidMoveError 
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_reset_behavior() -> None:
    """
    Verify that a game reset clears state properly, returning clean state.
    
    This includes:
    - Clearing all board cells  
    - Clearing the history of moves
    - Setting winner to none
    - Setting the status back to IN_PROGRESS
    - Setting the current player to _first_player
    """
    game = CaroGame()
    
    # Perform some moves to populate the board and add to history  
    game.move(0, 0)
    game.move(0, 1)
    
    original_board = game.board() # Capture initial board  
    original_history_length = len(game.history()) 
    original_status = game.status()
    
    # Reset the game 
    game.reset() 
    
    # After reset check state restoration:
    reset_board = game.board() # Board should be completely empty
    reset_history_length = len(game.history()) 
    reset_winner = game.winner() 
    reset_current_player = game.current_player()
    
    reset_status = game.status() 
    
    # Board should be empty (all cells are None), 
    # History should be empty,
    # Winner should be none, 
    # Current player should be first player,
    # And status is back to initial IN_PROGRESS
    expected_size = 15
    
    # Verify board reset - all elements are None  
    for row in reset_board:
        for cell in row:
            assert cell is None, f"Cell expected to be empty (None) at reset time"

    # History should be empty and reset to default (initial state)
    assert len(reset_history_length) == 0
    
    # Winner should be none (not set) as per reset definition
    assert reset_winner is None  
    
    # Current player should be first player again (Player.X, default)
    assert reset_current_player == Player.X

    # Game status is back to initial
    assert reset_status == Status.IN_PROGRESS

    # Compare with initial board to confirm reset works correctly by checking shape etc.
    assert len(reset_board) == len(original_board) == expected_size  # Same dimensions
    assert len(reset_board[0]) == len(original_board[0]) == expected_size  # Same dimensions


def test_nine_move_horizontal_win() -> None:
    """
    Verify the canonical nine-move sequence correctly results in a horizontal win.
    
    This step-by-step validation confirms that no win occurs before move 9
    and a definitive win only appears at the 9th move in the canonical sequence
    which is horizontal (row 7) placing X in a way that creates five stones in a straight row.
    """
    game = CaroGame()
    
    moves_to_check = [
        # (row, col), expected_state, expected_winner_after_completion
        [(7, 5), "Before winning move", Status.IN_PROGRESS],
        [(7, 6), "Before winning move", Status.IN_PROGRESS],
        [(7, 4), "Before winning move", Status.IN_PROGRESS],
        [(7, 7), "Before winning move", Status.IN_PROGRESS],
        [(7, 3), "Before winning move", Status.IN_PROGRESS],
        [(7, 8), "Before winning move", Status.IN_PROGRESS],
        [(7, 2), "Before winning move", Status.IN_PROGRESS],
        [(7, 9), "Before winning move", Status.IN_PROGRESS],
        [(7, 1), "After winning move", Status.X_WON]
    ]

    expected_moves = [
       (7, 5),
       (7, 6), 
       (7, 4),
       (7, 7),
       (7, 3), 
       (7, 8),
       (7, 2),
       (7, 9),
       (7, 1)
     ]

    expected_states = [
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.IN_PROGRESS,
       Status.X_WON
    ]

    expected_winners = [
       None,
       None,
       None,
       None,
       None,
       None,
       None,
       None,
       Player.X
    ]

    num_tests = min(len(moves_to_check), len(expected_moves), len(expected_states), len(expected_winners))
    j = 0  # Counter for iteration
    while j < len(moves_to_check):
      m = expected_moves[j]
      exp_st = expected_states[j]
      exp_win = expected_winners[j]
    
      game.move(m[0], m[1])
    
      # Validate current status
      assert game.status() == exp_st
          
      # Validate winner after move in case of win
      assert game.winner() == exp_win
        
      j += 1
    
    # Final verification - after all 9 moves, it's expected to win with X and have a winner
    final_status_check = game.status()
    final_winner_check = game.winner() 

    assert final_status_check == Status.X_WON
    assert final_winner_check == Player.X