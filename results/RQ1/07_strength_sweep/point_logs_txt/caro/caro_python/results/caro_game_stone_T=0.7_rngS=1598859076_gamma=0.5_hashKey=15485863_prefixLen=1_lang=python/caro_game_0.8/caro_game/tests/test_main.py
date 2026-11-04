"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level tests that focus on runtime wiring, core rules, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify current player is still X (game ended, so no toggle)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that validation checks happen in the correct order."""
    game = CaroGame(first_player=Player.X)
    
    # First, try to make a move on an occupied cell
    game.move(7, 5)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Invalid: occupied
    
    # Now try to make a move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Invalid: out of bounds
    
    # Now play a few more moves to get to a win state
    game.move(7, 6)  # Valid move
    game.move(7, 4)  # Valid move
    game.move(7, 7)  # Valid move
    game.move(7, 3)  # Valid move
    game.move(7, 8)  # Valid move
    game.move(7, 2)  # Valid move
    game.move(7, 9)  # Valid move
    
    # At this point, the game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now try to make another move - this should result in a win
    game.move(7, 1)  # X wins with horizontal line
    
    # After the win, the game should be over
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)  # Invalid: game is over


def test_canonical_nine_move_win() -> None:
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # The exact sequence from Main.py
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - completes 5 in a row horizontally
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Check that we're still in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move
    game.move(7, 1)  # Should cause X to win
    
    # Check that the game now has X_WON status
    assert game.status() == Status.X_WON
    
    # Verify the winner is X
    assert game.winner() == Player.X
    
    # Check that the history has 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform a few moves to make the game non-trivial
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 4)
    
    # Verify game isn't in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Since X moved first
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None  # Winner should be reset
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None


def test_game_over_error_raised_after_win() -> None:
    """Test that GameOverError is properly raised after a win condition."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until win
    moves = [
        (7, 5),
        (7, 6),
        (7, 4),
        (7, 7),
        (7, 3),
        (7, 8),
        (7, 2),
        (7, 9),
        (7, 1),  # This should trigger a win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(6, 5)


def test_invalid_move_error_on_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out of bounds (too high)
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)
    
    # Try to play out of bounds (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)
    
    # Try to play out of bounds (column too high)
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)
    
    # Try to play out of bounds (column negative)
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)


def test_invalid_move_error_on_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Play a valid move
    game.move(7, 7)
    
    # Try to play on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_initial_state() -> None:
    """Test that a newly created game has correct initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Check initial status
    assert game.status() == Status.IN_PROGRESS
    
    # Check initial current player
    assert game.current_player() == Player.X
    
    # Check that there's no winner yet
    assert game.winner() is None
    
    # Check that history is empty
    assert len(game.history()) == 0
    
    # Check board content is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None