"""Test suite for the Caro game main demonstration and core functionality.

This module verifies the runtime wiring, core game logic,
and error handling behaviors as specified in the design.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Verify that the canonical demo runs correctly and ends with X_WON."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify the game status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were recorded in history
    assert len(final_game.history()) == 9
    
    # Verify that the last move was made by Player X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Verify validation precedence: GameOverError before any other checks."""
    # Create a game and let it end in a win
    game = CaroGame()
    moves = [
        (7, 6), (7, 7),
        (7, 5), (7, 8),
        (7, 4), (7, 9),
        (7, 3), (7, 10),
        (7, 2),  # This move should win for X
    ]
    
    # Make all the moves to end the game
    for row, col in moves:
        game.move(row, col)
    
    # Now attempt to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Verify InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Attempt to play out-of-bounds (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Attempt to play out-of-bounds (column 15 on 15x15 board)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make a valid move to occupy a cell
    game.move(0, 0)
    
    # Try to play on the same cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Verify that the canonical nine-move sequence results in a win on the 9th move."""
    # Create a new game
    game = CaroGame()
    
    # The sequence for horizontal win by X
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - should win here with horizontal line of 5
    ]
    
    # Make initial 8 moves. The board should still be IN_PROGRESS.
    for i, (row, col) in enumerate(moves[:-1]):  # All but last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Game should still be IN_PROGRESS after move {i+1}"
    
    # Make final move - this should result in a win for X
    final_row, final_col = moves[-1]  # (7, 2)
    game.move(final_row, final_col)
    
    # Verify that game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Verify that reset restores clean initial game state."""
    # Create and play a game to change its state
    game = CaroGame()
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
    ]
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game should have history and be IN_PROGRESS
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None, "All cells should be empty after reset"