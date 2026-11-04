"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level tests that focus on runtime wiring, core rules,
validation precedence, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and results in X_WIN."""
    # Run the demo which executes the nine-move sequence
    final_game = run_demo()
    
    # Verify the game reached the expected final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (0, 8) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until we have a winner
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), 
             (1, 2), (0, 3), (1, 3), (0, 4)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Even if the move would be valid otherwise, GameOverError takes precedence
    # So (0, 5) being empty shouldn't matter since game is over
    assert game.status() == Status.X_WON  # State unchanged


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to reuse the same cell
    
    # Game state should remain unchanged
    assert game.current_player() == Player.O  # Should be O's turn
    assert game.status() == Status.IN_PROGRESS  # Still in progress
    assert len(game.history()) == 1  # Only one move recorded


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move horizontal win sequence works correctly."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves of the canonical sequence
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), 
             (0, 5), (0, 6), (0, 7), (0, 8)]
    
    # Play first 8 moves - no win should occur
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last one
        game.move(row, col)
        # After each move except last, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Now play the ninth move that should create a win
    game.move(0, 8)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # Last move should be at (0, 8) by Player X
    last_move = game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the state
    moves = [(0, 0), (1, 1), (2, 2), (3, 3)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 4
    assert game.current_player() == Player.O  # O's turn after 4 moves
    
    # Reset the game
    game.reset()
    
    # Verify reset restored initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None