"""Automated tests verifying the runtime wiring and core behaviors of the Caro game.

This file tests the canonical nine-move sequence, validation precedence,
reset behavior, and error paths as specified in the design documentation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify that only nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was indeed at (0, 4) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should put the game in X_WON status
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board limits)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on already occupied cell
    game.move(0, 0)  # First move by X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to play on the same spot


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence leads to horizontal win on ninth move."""
    game = CaroGame()
    
    # Perform the first 8 moves without a win
    moves = [
        (0, 0),  # X plays first
        (1, 0),  # O plays second
        (0, 1),  # X plays third
        (1, 1),  # O plays fourth
        (0, 2),  # X plays fifth
        (1, 2),  # O plays sixth
        (0, 3),  # X plays seventh
        (1, 3),  # O plays eighth
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Assert game remains in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Now play the ninth move that should result in X win horizontally
    game.move(0, 4)  # X plays ninth at (0, 4)
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to pristine initial state."""
    game = run_demo()  # Start with a game that ends in X win
    
    # Reset the game
    game.reset()
    
    # Assert board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Assert history is cleared
    assert len(game.history()) == 0
    
    # Assert no winner
    assert game.winner() is None
    
    # Assert game status is back to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Assert player is back to first player (X)
    assert game.current_player() == Player.X
    
    # Assert board size is still 15x15
    assert len(board_snapshot) == 15
    assert len(board_snapshot[0]) == 15