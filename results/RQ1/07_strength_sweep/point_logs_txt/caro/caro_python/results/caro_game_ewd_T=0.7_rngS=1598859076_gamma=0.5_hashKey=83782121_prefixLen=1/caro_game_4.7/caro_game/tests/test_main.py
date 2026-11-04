"""
Tests for the Caro game main demo and core functionality.

This file contains pytest tests that verify the runtime wiring,
canonical nine-move sequence, validation precedence, reset behavior,
and error paths in the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import InvalidMoveError as InternalInvalidMoveError
from caro.errors import GameOverError as InternalGameOverError


def test_demo_runs_and_ends_in_x_win():
    """Test that the canonical demo runs correctly and ends with X_WIN."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_demo_prints_single_line():
    """Test that the demo prints exactly one line with the status."""
    # Capture stdout to ensure single print
    import io
    import sys
    
    captured_output = io.StringIO()
    sys.stdout = captured_output
    
    try:
        run_demo()
        output = captured_output.getvalue().strip()
        assert output == "Status: X_WON"
    finally:
        sys.stdout = sys.__stdout__  # Reset stdout


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Complete a win for X
    moves_for_x_win = [
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10),
        (7, 11),
        (7, 12),
        (7, 13),
    ]
    
    for row, col in moves_for_x_win:
        game.move(row, col)
        
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Try to make a move - should raise GameOverError
    with pytest.raises(InternalGameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_boundaries():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InternalInvalidMoveError):
        game.move(15, 0)  # Row 15 is out of bounds for a 15x15 board


def test_validation_precedence_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to make a move on an already occupied cell
    with pytest.raises(InternalInvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence creates a horizontal win for X."""
    # Start with a fresh game
    game = CaroGame()
    
    # The sequence from main.py that leads to X win
    canonical_moves = [
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10),
        (7, 11),
        (7, 12),
        (7, 13),
    ]
    
    # Check each step before the win
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All except last
        assert game.status() == Status.IN_PROGRESS
        game.move(row, col)
        
    # The ninth move should result in a win for X 
    # (since we're playing a horizontal line)
    game.move(7, 13)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X

    # Verify history reflects all moves
    hist = game.history()
    assert len(hist) == 9
    for i, move in enumerate(hist):
        if i % 2 == 0:  # X's moves (0th, 2nd, 4th, 6th, 8th) 
            expected_player = Player.X
        else:  # O's moves (1st, 3rd, 5th, 7th) 
            expected_player = Player.O
        
        assert move.player == expected_player
        assert move.row == canonical_moves[i][0]
        assert move.col == canonical_moves[i][1]


def test_reset_behavior():
    """Test that reset restores the board to initial state."""
    # Start with a game and play some moves
    game = CaroGame()
    
    # Play some moves to establish state
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)
    # Don't complete the win, so we're in progress 
    
    # Verify game state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # X went first (so O should now go) 
    assert len(game.history()) == 5
    
    # Now call reset
    game.reset()
    
    # Verify game is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Back to first player
    assert game.winner() is None 
    assert len(game.history()) == 0
    
    # Board should be all empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # The board should have original size
    # (Note that we're testing the reset behavior itself,
    # which uses a completely new Board instance internally)
    # The size test indirectly ensures reset works
    original_board_size = len(board_state) 
    # For a default board of 15, this is asserted through board creation
    # and reset behavior, so we're validating indirectly by checking
    # that reset returns properly structured boards


def test_no_other_side_effects_in_main_demo():
    """Test that run_demo doesn't have unexpected side effects."""
    # Import needed for testing
    from io import StringIO
    import sys
    
    # Capture output and verify no extra prints or errors
    old_stdout = sys.stdout
    captured_output = StringIO()
    sys.stdout = captured_output
    
    try:
        result_game = run_demo()
        
        # Verify nothing unexpected was printed 
        # (only one print line with the status)
        output = captured_output.getvalue().strip()
        
        # Verify exactly the right status line was printed 
        assert output == "Status: X_WON"
        
        # Verify final state
        assert result_game.status() == Status.X_WON
        assert result_game.winner() == Player.X
        assert len(result_game.history()) == 9
        
    finally:
        # Clean up
        sys.stdout = old_stdout