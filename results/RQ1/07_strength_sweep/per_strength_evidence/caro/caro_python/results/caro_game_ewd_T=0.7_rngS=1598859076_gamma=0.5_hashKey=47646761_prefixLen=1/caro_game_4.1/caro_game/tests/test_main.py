"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for InvalidMoveError and GameOverError
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo correctly executes the canonical sequence and returns terminal state."""
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation when game is over."""
    game = run_demo()  # This should result in a won game
    
    # Verify that GameOverError is raised on any move attempt
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Out of bounds row
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Out of bounds col
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Make first move successfully
    game.move(7, 7)
    
    # Attempt to make move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that results in a horizontal win for X (row 7, cols 2..6 inclusive)
    moves = [
        (7, 6), (6, 6), (7, 5), (6, 5),
        (7, 4), (6, 4), (7, 3), (6, 3),
        (7, 2)
    ]
    
    # Execute first eight moves
    for i, (row, col) in enumerate(moves[:-1]):  # Skip last move for now
        game.move(row, col)
        # Verify game still in progress after each move except eighth
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Execute ninth (last) move that should result in a win
    game.move(7, 2)
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset returns to initial clean state."""
    original_size = 15
    original_first_player = Player.X
    
    game = CaroGame(size=original_size, first_player=original_first_player)
    
    # Perform some moves to change state
    game.move(7, 6)
    game.move(6, 6)
    
    # Verify game has moved from initial state
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset to initial state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == original_first_player  # Back to original starter
    assert game.winner() is None
    assert game.board() == [[None for _ in range(original_size)] for _ in range(original_size)]