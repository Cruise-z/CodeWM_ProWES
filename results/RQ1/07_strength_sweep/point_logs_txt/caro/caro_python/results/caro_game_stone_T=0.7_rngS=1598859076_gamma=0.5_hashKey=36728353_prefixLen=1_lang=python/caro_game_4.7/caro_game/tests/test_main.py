"""Protocol-level pytest tests for the Caro game implementation.

These tests verify the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Complete the nine-move sequence to end the game
    moves = [(0, n) for n in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is now over
    assert game.status() != Status.IN_PROGRESS
    
    # Attempting to make a move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 9)


def test_validation_precedence_invalid_move_error_bounds() -> None:
    """Test validation precedence: InvalidMoveError for out-of-bounds."""
    game = CaroGame()
    
    # Game is in progress, try out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test validation precedence: InvalidMoveError for occupied cell."""
    game = CaroGame()
    
    # Play a move to occupy a cell
    game.move(0, 0)
    
    # Now try to play on that cell again
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Play the first eight moves, expect no win
    moves = [(0, n) for n in range(8)]
    for row, col in moves:
        game.move(row, col)
    
    # After eight moves, game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move, this should create a horizontal win for X
    game.move(0, 8)
    
    # Verify that the win is detected correctly
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame()
    
    # Play a few moves to change state
    moves = [(0, n) for n in range(3)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # After reset, state should be clean
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None