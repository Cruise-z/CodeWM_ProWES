"""Test suite for the Caro game main demonstration and core functionality.

This module contains tests verifying:
- Runtime wiring through Main.run_demo()
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths including InvalidMoveError conditions
"""

import sys
from io import StringIO
from typing import cast

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from caro.game import CaroGame as GameClass
from caro.move import Move
from caro.types import Player as PlayerEnum, Status as StatusEnum
from Main import run_demo


def test_runtime_wiring() -> None:
    """Verify that Main.run_demo() executes correctly and produces expected outcome."""
    # Capture stdout
    captured_output = StringIO()
    old_stdout = sys.stdout
    sys.stdout = captured_output

    try:
        # Run the demo
        run_demo()
        
        # Get output and verify
        output = captured_output.getvalue().strip()
        assert output == "Status: X_WON"
    finally:
        # Restore stdout
        sys.stdout = old_stdout


def test_validation_precedence() -> None:
    """Verify validation precedence: GameOverError before any other checks."""
    # Create a game and finish it
    game = GameClass()
    # Make 9 moves to get to X_WON state (horizontal line at row 7)
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - win!
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is finished
    assert game.status() == StatusEnum.X_WON

    # Attempting another move should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Expected GameOverError"
    except GameOverError:
        pass  # Expected

    # Even invalid move on a finished game should still raise GameOverError
    try:
        game.move(-1, 0)  # Invalid due to out-of-bounds
        assert False, "Expected GameOverError"
    except GameOverError:
        pass  # Expected

    # Invalid move on an IN_PROGRESS game should raise InvalidMoveError
    new_game = GameClass()
    try:
        new_game.move(-1, 0)  # Invalid due to out-of-bounds
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    # Also verify occupied space fails
    new_game.move(0, 0)  # First move
    try:
        new_game.move(0, 0)  # Try to overwrite same position
        assert False, "Expected InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected


def test_canonical_nine_move_win() -> None:
    """Verify that the canonical nine moves produce a horizontal win by X on the 9th move."""
    # Create new game
    game = GameClass()
    # All moves but last (9th) don't create a win
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
    ]
    # Check each first 8 moves don't create a win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == StatusEnum.IN_PROGRESS, f"Move {i+1} should not end game yet"

    # The 9th move (7, 8) creates the win
    game.move(*moves[-1])
    assert game.status() == StatusEnum.X_WON, "Ninth move should result in X_WIN"


def test_reset_behavior() -> None:
    """Verify that reset() correctly restores initial game state."""
    # Create and play a game
    initial_game = GameClass()
    # Make some moves to change state
    initial_game.move(0, 0)  # X
    initial_game.move(1, 1)  # O
    
    # Record state after moves
    board_before = initial_game.board()
    current_player_before = initial_game.current_player()
    status_before = initial_game.status()
    winner_before = initial_game.winner()
    history_before = initial_game.history()
    
    # Reset game
    initial_game.reset()
    
    # After reset, board should be empty
    board_after = initial_game.board()
    assert board_after == [[None for _ in range(15)] for _ in range(15)]
    
    # Current player should match first player again
    assert initial_game.current_player() == PlayerEnum.X
    assert initial_game.status() == StatusEnum.IN_PROGRESS
    
    # Winner should be None since game just reset
    assert initial_game.winner() is None
    
    # History should be empty
    assert initial_game.history() == []
    
    # Ensure other states are restored properly
    assert initial_game.status() == StatusEnum.IN_PROGRESS
    assert initial_game.current_player() == PlayerEnum.X  # First player restored
    assert initial_game.winner() is None  # Winner cleared


def test_empty_history_after_reset() -> None:
    """Verify that reset clears the move history."""
    # Create and play a game
    game = GameClass()
    # Make some moves to change state
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    
    # Verify there is a non-empty history before reset
    assert len(game.history()) > 0
    
    # Reset game
    game.reset()
    
    # Verify that history is cleared after reset
    assert game.history() == []


def test_game_attributes_after_reset() -> None:
    """Verify that reset restores correct attribute values."""
    # Create and play a game
    game = GameClass()
    # Make some moves to change state
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    
    # Check pre-reset state (assumptions from design)
    assert game.current_player() == PlayerEnum.O  # O to move next
    assert game.status() == StatusEnum.IN_PROGRESS  # Not finished
    assert game.winner() is None  # No winner yet
    
    # Reset game
    game.reset()
    
    # Check post-reset state matches initial values from __init__
    assert game.current_player() == PlayerEnum.X  # First player restored
    assert game.status() == StatusEnum.IN_PROGRESS  # Game in progress
    assert game.winner() is None  # No winner anymore


def test_first_player_persists_after_reset() -> None:
    """Verify that reset restores first player correctly even if different first player."""
    # Create and play a game starting with O
    game = GameClass(first_player=PlayerEnum.O)
    # Make one move to change player state
    game.move(0, 0)  # O (starting player)
    # Now X is current
    assert game.current_player() == PlayerEnum.X
    assert game.status() == StatusEnum.IN_PROGRESS
    
    # Reset game
    game.reset()
    
    # Check that game is reset properly, including restoring first player to O
    assert game.current_player() == PlayerEnum.O  # First player restored
    assert game.status() == StatusEnum.IN_PROGRESS  # Game in progress