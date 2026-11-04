"""
Test suite for the Caro game main demonstration and core functionality.
This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, and reset behavior.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the demo runs correctly and ends with X_WON."""
    # This test verifies that the Main.py entry point works correctly
    # Importing here avoids circular dependency issues during test setup
    import sys
    from io import StringIO
    
    # Capture stdout to verify single print
    captured_output = StringIO()
    sys.stdout = captured_output
    
    try:
        run_demo()
    finally:
        sys.stdout = sys.__stdout__  # Reset redirect
    
    output = captured_output.getvalue().strip()
    assert output == "Status: X_WON"


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # Play until win
    for i in range(9):
        game.move(7, i)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Game is over, so InvalidMoveError on out of bound move too
    with pytest.raises(GameOverError):
        game.move(-1, 0)

    # Game is over, so InvalidMoveError on occupied move too
    with pytest.raises(GameOverError):
        game.move(7, 0)  # This position is occupied already


def test_canonical_nine_move_horizontal_win():
    """Test the canonical sequence that leads to X winning horizontally on the ninth move."""
    game = CaroGame()
    
    # Play the canonical sequence: 9 horizontal moves by X
    moves = [(7, i) for i in range(9)]
    expected_statuses = [Status.IN_PROGRESS] * 8 + [Status.X_WON]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        assert game.status() == expected_statuses[i]
    
    # Check that the game state matches what we expect for the final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Check that the history has the right moves
    expected_history = [Move(7, i, Player.X) for i in range(9)]
    assert game.history() == expected_history
    
    # Check that the board state has the right X positions
    board_state = game.board()
    for i in range(9):
        assert board_state[7][i] == Player.X


def test_reset_behavior():
    """Test that the game correctly resets to initial conditions."""
    game = CaroGame()
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Check that the game state matches initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for various invalid conditions."""
    game = CaroGame()
    
    # Invalid: move out of bounds (row negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Invalid: move out of bounds (col positive)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Invalid: move out of bounds (row positive, col negative)
    with pytest.raises(InvalidMoveError):
        game.move(15, -1)
    
    # Valid move - play a move to make the board not empty
    game.move(0, 0) 
    
    # Invalid: move to occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)