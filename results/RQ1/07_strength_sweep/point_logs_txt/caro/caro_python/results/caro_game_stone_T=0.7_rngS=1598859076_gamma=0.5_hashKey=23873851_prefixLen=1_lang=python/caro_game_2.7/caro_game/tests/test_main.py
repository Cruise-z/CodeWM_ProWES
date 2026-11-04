"""Test suite for the Caro game main entrypoint and core functionality.

This module verifies the behavior of the canonical demo sequence,
validation precedence, win conditions, reset behavior, and error handling
through protocol-compliant pytest tests.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state is a win for X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the board reflects the final move
    board = final_game.board()
    assert board[7][11] == Player.X
    
    # Verify history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 11
    assert history[-1].player == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should not have changed
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite
    
    # Verify history only has one move
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical sequence results in X winning on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Play first eight moves
    first_eight_moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10)
    ]
    for row, col in first_eight_moves:
        game.move(row, col)
    
    # Verify no win after eight moves
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Play ninth move that causes win
    game.move(7, 11)
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the correct history
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 11
    assert history[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None