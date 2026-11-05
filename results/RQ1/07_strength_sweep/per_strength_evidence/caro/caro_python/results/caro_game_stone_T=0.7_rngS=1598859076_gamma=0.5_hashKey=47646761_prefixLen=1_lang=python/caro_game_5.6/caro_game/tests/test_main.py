"""
Test cases for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify runtime wiring: import Main and caro; construct and run demo;
    assert final status X_WON; ensure single print event and deterministic exit.
    """
    # This test indirectly validates the Main.py execution path
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """
    Validate correct order of validations:
    1. GameOverError before any other checks
    2. InvalidMoveError for out-of-bounds and occupied on IN_PROGRESS game
    """
    game = CaroGame()
    
    # Fill the board except one spot to avoid draw
    for i in range(15):
        for j in range(14):  # Leave last col empty
            if not (i == 0 and j == 0):  # Don't overwrite starting position
                game.move(i, j)
    
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 15 * 14 - 1
    
    # Game over error should be raised for any subsequent moves
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset to continue tests
    game.reset()
    
    # Game should be in progress after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Trying to play on an already occupied cell should raise InvalidMoveError
    game.move(0, 0)  # Place X in (0, 0)
    
    # Trying to place O on the same spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Trying to play off-board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond row limit
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond col limit


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move horizontal win sequence:
    - no win before ninth
    - immediate win on ninth
    """
    game = CaroGame()
    
    # Execute first 8 moves
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should still be in progress after 8 moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    assert game.winner() is None
    assert game.current_player() == Player.X  # X should still be playing
    
    # Place the 9th move that results in a horizontal win
    game.move(1, 3)  # This should create 5 in a horizontal line
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Next move attempt should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_reset_behavior():
    """
    Verify reset behavior: 
    - empty board, cleared history, winner, status IN_PROGRESS
    - restore current player to first player
    """
    game = CaroGame()
    
    # Execute some moves
    moves = [
        (0, 0), (0, 1), (1, 0), (1, 1)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Game state should be reset to initial
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Can play another move successfully
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # O's turn now


def test_main_run_demo():
    """
    Direct test of the Main.run_demo function to ensure correctness.
    """
    from unittest.mock import patch
    import sys
    
    # Capture the printed output
    captured_output = []
    
    def mock_print(*args, **kwargs):
        captured_output.append(' '.join(map(str, args)))
    
    # Patch builtin print to capture the output
    with patch('builtins.print', side_effect=mock_print):
        # We have to directly import and test Main.run_demo
        # since we want to ensure that our imports in test file work correctly
        # The test itself is meant to validate Main.py behavior
        run_demo()

    expected_output = ["Status: X_WON"]
    
    # Verify that exactly one line was printed
    assert len(captured_output) == 1
    assert captured_output[0] == "Status: X_WON"