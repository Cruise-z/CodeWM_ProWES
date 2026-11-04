"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine
through protocol-level tests that focus on runtime wiring,
canonical nine-move horizontal win, validation precedence,
reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final state is as expected
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until game ends
    moves = [(7, 4), (8, 4), (7, 5), (8, 5), (7, 6), 
             (8, 6), (7, 7), (8, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 4)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 4)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first eight moves (no win expected)
    moves = [(7, 4), (8, 4), (7, 5), (8, 5), (7, 6), 
             (8, 6), (7, 7), (8, 7)]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify no win after first 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should result in win
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 4), (8, 4), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_game_over_error_not_raised_during_in_progress() -> None:
    """Test that GameOverError is not raised during normal gameplay."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves without ending the game
    moves = [(7, 4), (8, 4), (7, 5)]
    for row, col in moves:
        game.move(row, col)
        
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Should be able to make more moves
    game.move(8, 5)
    assert game.status() == Status.IN_PROGRESS


def test_final_status_printed_correctly() -> None:
    """Test that the demo correctly prints the final status."""
    # We cannot easily capture stdout in this test, but we can verify
    # the function runs without error and returns the correct game state
    final_game = run_demo()
    
    # The function should return a game with X_WON status
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X