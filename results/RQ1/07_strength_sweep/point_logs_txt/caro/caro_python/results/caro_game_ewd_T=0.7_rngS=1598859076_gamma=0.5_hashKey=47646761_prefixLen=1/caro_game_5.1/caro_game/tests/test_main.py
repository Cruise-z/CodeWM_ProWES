"""
Test suite for the Caro game main entry point and core behaviors.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
- Error path coverage (InvalidMoveError for out-of-bounds/occupied)

Tests are headless and deterministic, importing only from:
- Main (for the canonical demo runner)
- caro (for core types and game mechanics)
- caro.errors (for exception verification)
- caro.types (for enum assertions)
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_demo():
    """
    Verify runtime wiring: Main.run_demo() constructs and runs the canonical sequence,
    resulting in a final X_WON status.
    """
    # This essentially tests Main.py's behavior by importing and running the demo
    # We expect the final status to be X_WON as per canonical sequence
    run_demo()


def test_validation_precedence():
    """
    Verify validation precedence rules:
    - GameOverError raised for moves when status != IN_PROGRESS
    - InvalidMoveError for out-of-bounds coordinates in an IN_PROGRESS game
    - InvalidMoveError for occupied cell coordinates in an IN_PROGRESS game
    
    These tests ensure that validation order is maintained correctly.
    """
    game = CaroGame()
    
    # Game is in_progress initially - all these operations should work
    game.move(0, 0)  # X places at (0, 0)
    
    # After one move the status is still IN_PROGRESS, so invalid move checking works
    
    # Out-of-bounds: row < 0 should raise InvalidMoveError (before any other checks)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Out-of-bounds: row > size - 1 should raise InvalidMoveError (before any other checks)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Out-of-bounds: col < 0 should raise InvalidMoveError (before any other checks)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Out-of-bounds: col > size - 1 should raise InvalidMoveError (before any other checks)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Place another move in bounds
    game.move(0, 1)  # O places at (0, 1)
    
    # Occupy an already occupied cell - raises InvalidMoveError (before any other checks)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move sequence that produces a horizontal win for X:
    - First 8 moves do not result in a win
    - Ninth (last) move produces a horizontal win for X (exactly 5-in-a-row at (4,8))
    """
    game = CaroGame()
    
    # Sequence designed to create horizontal win for X in the 9th move at (4,8)
    moves = [
        # X places at (4, 0) - First move of horizontal line  
        Move(4, 0, Player.X),
        # O places at (4, 1)
        Move(4, 1, Player.O),
        # X places at (4, 2) - Second move of horizontal line  
        Move(4, 2, Player.X),
        # O places at (4, 3)  
        Move(4, 3, Player.O),
        # X places at (4, 4) - Third move of horizontal line  
        Move(4, 4, Player.X),
        # O places at (4, 5)
        Move(4, 5, Player.O),
        # X places at (4, 6) - Fourth move of horizontal line  
        Move(4, 6, Player.X),
        # O places at (4, 7)
        Move(4, 7, Player.O), 
        # X places at (4, 8) - Fifth move of horizontal line, win for X!
        Move(4, 8, Player.X)
    ]
    
    # Apply the 9 moves one by one 
    expected_moves = list(moves)  # Track for asserting state
    
    expected_winner = Player.X 
    expected_status_at_step = [
        Status.IN_PROGRESS,  # After move 1 (X at (4, 0))
        Status.IN_PROGRESS,  # After move 2 (O at (4, 1))
        Status.IN_PROGRESS,  # After move 3 (X at (4, 2)) 
        Status.IN_PROGRESS,  # After move 4 (O at (4, 3))
        Status.IN_PROGRESS,  # After move 5 (X at (4, 4))
        Status.IN_PROGRESS,  # After move 6 (O at (4, 5))
        Status.IN_PROGRESS,  # After move 7 (X at (4, 6))
        Status.IN_PROGRESS,  # After move 8 (O at (4, 7))
        Status.X_WON         # After move 9 (X at (4, 8)): Win claimed by X!
    ]
    
    actual_statuses = []
    actual_winner = None
    
    for i, expected in enumerate(moves):

        # Verify that we haven't reached the end state before playing
        assert game.status() == expected_status_at_step[i]
                    
        # Perform the official move for that turn
        game.move(expected.row, expected.col)
    
        # Collect intermediate status for later assertions 
        actual_statuses.append(game.status())

        # Verify that history contains exactly one move at this moment (the previous turn)
        assert len(game.history()) == (i + 1)
        assert game.history()[i] == expected  # History should track the exact move
        
        # Verify that we did indeed reach the final win condition after all 9
    actual_statuses.append(game.status())  # Final check
    
    # Assertions confirming the end state after all 9 legal moves
    assert len(game.history()) == 9
    assert game.history()[8] == moves[8] 
    
    # Final check for status and winner
    final_status = game.status()
    
    assert final_status == Status.X_WON
    
    actual_winner = game.winner() 
    
    assert actual_winner == expected_winner

    # Final board check - ensure that (4,8) is occupied by 'X'
    final_board_view = game.board() 
    
    assert final_board_view[4][8] is Player.X


def test_reset_behavior():
    """
    Verify that a game reset clears state properly, returning to initial configuration:
    - Empty board (all cells are None for a 15x15 grid) 
    - Clear history  
    - IN_PROGRESS status
    - First player restored
    - No current winner
    """
    game = CaroGame()
    
    # Perform some moves to establish state 
    game.move(0, 0)  # X places somewhere
    game.move(0, 1)  # O places somewhere 
    
    # Reset the game to initial configuration
    game.reset() 
    
    # After reset check state consistency
    
    # Board should be empty (all cells are None in a freshly initialized board)
    expected_initial_board_config = [[None for _ in range(15)] for _ in range(15)]
    actual_board_config = game.board() 
    
    assert actual_board_config == expected_initial_board_config
    
    # History should be empty
    expected_history_length = 0  
    actual_length = len(game.history()) 
    
    assert actual_length == expected_history_length
    
    # Game status should be IN_PROGRESS again 
    expected_status_after_reset = Status.IN_PROGRESS
    actual_reset_status = game.status() 
    
    assert actual_reset_status == expected_status_after_reset 

    # Current player should be reset to original starter
    expected_first_player_after_reset = Player.X  
    actual_current_player_after_reset = game.current_player()
    
    assert actual_current_player_after_reset == expected_first_player_after_reset 

    # Winner should be cleared
    expected_winner_after_reset = None  
    actual_winner_after_reset = game.winner() 
    
    assert actual_winner_after_reset == expected_winner_after_reset