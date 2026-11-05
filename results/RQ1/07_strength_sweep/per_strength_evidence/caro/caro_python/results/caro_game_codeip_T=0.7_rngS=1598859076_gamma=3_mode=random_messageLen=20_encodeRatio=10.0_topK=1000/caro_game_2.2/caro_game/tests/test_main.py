"""Test suite for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical nine-move sequence,
validation precedence, reset behavior, and error paths as specified
in the project protocol.
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Verify that Main.run_demo() executes correctly and returns expected state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Verify validation precedence: GameOverError before any other checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    moves = [(7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 4), (7, 10), (7, 3), (7, 11)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Verify InvalidMoveError is raised correctly for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell
    game.move(7, 5)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Try to overwrite


def test_canonical_nine_move_horizontal_win():
    """Verify the canonical nine-move horizontal win sequence behaves correctly."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - none should result in a win
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each of these moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in a win
    game.move(7, 11)  # X
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Verify that reset() restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    moves = [(7, 5), (7, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None