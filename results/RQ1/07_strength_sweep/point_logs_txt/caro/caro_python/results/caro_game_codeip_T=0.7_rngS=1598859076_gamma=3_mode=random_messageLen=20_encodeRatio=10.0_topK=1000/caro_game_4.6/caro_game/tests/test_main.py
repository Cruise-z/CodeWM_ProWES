"""Test suite for the Caro game main demo and core functionality.

This module contains headless and deterministic tests verifying:
- Runtime wiring via Main.run_demo() execution
- Validation precedence rules (GameOverError before others)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error path handling (InvalidMoveError on out-of-bounds/occupied)
"""

import sys
from typing import List
from io import StringIO
from contextlib import redirect_stdout

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Verify that run_demo executes correctly and terminates with X_WON status."""
    # Capture stdout
    captured_output = StringIO()
    with redirect_stdout(captured_output):
        run_demo()
    
    # Verify single print output matches expected format
    output = captured_output.getvalue().strip()
    assert output == "Status: X_WON"


def test_validation_precedence():
    """Verify validation precedence: GameOverError before any other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to progress the game
    game.move(7, 0)  # X
    game.move(7, 1)  # O
    
    # Attempt move after game ends (should raise GameOverError)
    # First, we need to win to end the game
    moves_to_win = [(7, 2), (7, 3), (7, 4), (7, 5)]
    for row, col in moves_to_win:
        game.move(row, col)  # X wins here
    
    # Now try making another move - should raise GameOverError
    try:
        game.move(7, 6)
        assert False, "Expected GameOverError"
    except GameOverError:
        pass  # Expected

    # Ensure board and status haven't changed
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X  # Still X due to win ending the game
    assert len(game.history()) == 6  # 5 successful moves plus win move


def test_invalid_move_errors_during_gameplay():
    """Verify InvalidMoveError is raised on out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds (row -1)
    try:
        game.move(-1, 0)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Try to move out-of-bounds (column 15 on 15x15 board)
    try:
        game.move(0, 15)
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Try to move to occupied position (after making one move)
    game.move(0, 0)  # Valid move
    try:
        game.move(0, 0)  # Try to overwrite same position
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Ensure board and status haven't changed
    assert game.board()[0][0] is Player.X
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    

def test_canonical_nine_move_horizontal_win():
    """Verify that exactly nine moves produce a horizontal win by X on the 9th move."""
    # Create a game
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins!
    ]
    
    # Apply moves sequentially
    for i, (row, col) in enumerate(moves):
        # Check win state after each move
        expected_status_after_moves = [
            Status.IN_PROGRESS,  # After 1st move: X
            Status.IN_PROGRESS,  # After 2nd move: O
            Status.IN_PROGRESS,  # After 3rd move: X
            Status.IN_PROGRESS,  # After 4th move: O
            Status.IN_PROGRESS,  # After 5th move: X
            Status.IN_PROGRESS,  # After 6th move: O
            Status.IN_PROGRESS,  # After 7th move: X
            Status.IN_PROGRESS,  # After 8th move: O
            Status.X_WON,       # After 9th move: X (wins) 
        ]
        assert game.status() == expected_status_after_moves[i], f"Status wrong after move {i+1}"
        game.move(row, col)
        
    # Final state check
    assert game.status() == Status.X_WON
    assert game.winner() is Player.X
    assert len(game.history()) == 9
   

def test_reset_behavior():
    """Verify that reset() clears the board, history, status, and restores first player."""
    # Create and play a game
    game = CaroGame(first_player=Player.X)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Confirm game has advanced past IN_PROGRESS
    assert game.status() != Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Check reset state matches initial setup
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    assert game.current_player() is Player.X
    assert game.status() is Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0