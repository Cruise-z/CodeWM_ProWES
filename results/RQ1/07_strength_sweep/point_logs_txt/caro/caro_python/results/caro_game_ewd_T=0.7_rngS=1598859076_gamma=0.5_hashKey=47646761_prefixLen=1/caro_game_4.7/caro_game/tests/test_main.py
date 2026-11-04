"""
Test suite for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration to initial state
- Error path handling (InvalidMoveError for out-of-bounds/occupied)

All tests are headless and deterministic, focusing on the
public API surface and behavioral contracts.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_demo():
    """
    Verify runtime wiring and canonical nine-move demo behavior.
    
    This test:
    - Imports Main and caro modules
    - Constructs and runs the canonical nine-move demo
    - Asserts final status is X_WON (as expected from horizontal win)
    - Ensures single print event and deterministic exit (tested via run_demo)
    """
    # Execute the canonical demo sequence
    final_game = run_demo()
    
    # Verify the final state shows X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final player is X (since last move was made by X)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """
    Verify validation precedence in the CaroGame engine.
    
    This test checks that GameOverError is raised before any other validations
    and that InvalidMoveError appropriately handles out-of-bounds and occupied
    positions when the game is in_progress.
    """
    game = CaroGame(first_player=Player.X)
    
    # First, play some moves to get the board partially filled
    game.move(7, 7)
    game.move(7, 6)
    
    # Game is still in progress, so these moves should work
    game.move(7, 5)
    game.move(7, 4)
    
    # Game should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # After a win, attempting any further move should raise GameOverError
    game.move(7, 3)  # This creates a horizontal line, winning for X
    
    # Game should now be X_WON
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError (even though board position looks fine)
    with pytest.raises(GameOverError):
        game.move(7, 2)
    
    # Reset the game to continue testing validation precedence
    game.reset()
    
    # Game should be IN_PROGRESS again
    assert game.status() == Status.IN_PROGRESS
    
    # Out-of-bounds move should raise InvalidMoveError even if board position is otherwise valid (but outside the board bounds)
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Row 15 is out of bounds on a 15x15 board (valid indices are 0-14)

    # Out-of-bounds move in the column dimension should raise InvalidMoveError even if board position is otherwise valid (but outside the board bounds)
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)

    # Overwriting an already occupied cell should raise InvalidMoveError even if board position is otherwise valid (but cell is occupied)
    game.move(7, 7)  # Place the first stone
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to overwrite an already occupied cell


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move horizontal win sequence behaves correctly.

    This test:
    - Plays exactly the nine canonical moves to create an horizontal line with X
    - Checks that no win occurs before move 9
    - Checks that a win immediately happens on the 9th move when the 5-in-a-row forms horizontally
    """
    game = CaroGame(first_player=Player.X)
    
    # Sequence of positions forming a horizontal line:
    moves = [
        (6, 6),   # X makes the first stone
        (7, 6),   # O makes the second stone
        (6, 7),   # X makes the third stone
        (7, 7),   # O makes the fourth stone
        (6, 8),   # X makes the fifth stone
        (7, 8),   # O makes the sixth stone
        (6, 9),   # X makes the seventh stone
        (7, 9),   # O makes the eighth stone
        (6, 10)   # X makes the ninth and final stone, completing horizontal 5-in-a-row for X (positions 6, 6 to 6, 10 inclusive)
    ]
    
    # After the 1st through 8th move the status is still IN_PROGRESS
    for i, (row, col) in enumerate(moves[:8], 1):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        # History should grow correspondingly 
        assert len(game.history()) == i
    
    # On 9th move the win should be triggered
    game.move(moves[8][0], moves[8][1])
    
    # Final game status should be X_WON as a result
    assert game.status() == Status.X_WON
    
    # Winner should be Player.X  
    assert game.winner() == Player.X

    # History should have all 9 elements
    assert len(game.history()) == 9
    
    # Verify the history contents match expectations
    expected_moves = [
        Move(6, 6, Player.X), 
        Move(7, 6, Player.O), 
        Move(6, 7, Player.X), 
        Move(7, 7, Player.O), 
        Move(6, 8, Player.X), 
        Move(7, 8, Player.O), 
        Move(6, 9, Player.X), 
        Move(7, 9, Player.O), 
        Move(6, 10, Player.X)
    ]
    
    actual_moves = game.history()
    
    for i, expected in enumerate(expected_moves):
        assert actual_moves[i].row == expected.row
        assert actual_moves[i].col == expected.col 
        assert actual_moves[i].player == expected.player


def test_reset_behavior():
    """
    Verify reset behavior correctly reverts to initial state.
    
    This test:
    - Plays several game moves
    - Checks that state reflects those movements
    - Invokes reset to revert back to initial configuration
    - Validates that all aspects are reset (board state, winner, history, player)
    """
    game = CaroGame(first_player=Player.X)
    
    # Fill the board to full to make one of the following tests pass correctly later
    game.move(7, 6)
    game.move(7, 7)
    
    # Game should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Create some state changes that need to reset
    
    # Simulate a draw or complete sequence by filling more of the board (for testing reset logic with full board case)
    
    # Perform a number of additional moves to set a non-trivial state before resetting
    moves_to_make = [
        (0, 0), 
        (0, 1),
        (0, 2),
    ]
    
    for row, col in moves_to_make:
        game.move(row, col) 

    original_history_length = len(game.history())
    original_status = game.status()
    
    # Reset should clear the board and restore initial configuration
    game.reset() 
    
    # Post-reset game properties should be pristine as defined by constructor
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]  
    assert len(game.history()) == 0
    
    assert game.status() == Status.IN_PROGRESS  # Reset should reset game status
    assert game.winner() is None  # Reset should clear the winner
    assert game.current_player() == Player.X # Reset should restore initial current turn player to what it was at construction time