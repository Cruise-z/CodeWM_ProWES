"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Verify runtime wiring: import and execution of canonical demo."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    # The last move should be at (7, 1) and should be X
    assert board_state[7][1] == Player.X


def test_validation_precedence() -> None:
    """Verify validation precedence: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win expected
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # After 8 moves, game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move which should create a horizontal win for X
    game.move(7, 1)  # X - completes 5-in-a-row horizontally
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Verify reset behavior: empty board, cleared history/winner, status IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change state
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset:
    # - Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # - History should be empty
    assert len(game.history()) == 0
    
    # - Winner should be None
    assert game.winner() is None
    
    # - Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # - Current player should be first player (X)
    assert game.current_player() == Player.X


def test_invalid_move_errors() -> None:
    """Verify InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column too large for 15x15 board
    
    # Try to move to an occupied cell
    game.move(7, 7)  # X plays (7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # O tries to play same spot