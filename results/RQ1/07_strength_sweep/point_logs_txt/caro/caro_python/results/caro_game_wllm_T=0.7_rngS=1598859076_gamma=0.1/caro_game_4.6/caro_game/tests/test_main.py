"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that runtime wiring works correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify moves follow the expected pattern
    expected_moves = [
        (7, 0), (6, 0), (7, 1), (6, 1), (7, 2),
        (6, 2), (7, 3), (6, 3), (7, 4)
    ]
    actual_moves = [(move.row, move.col) for move in game.history()]
    assert actual_moves == expected_moves


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = run_demo()  # This leaves the game in X_WON state
    
    # Attempting to move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (beyond board size)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column (beyond board size)
    
    # Test occupied cell raises InvalidMoveError
    game.move(0, 0)  # First move is valid
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Play first 8 moves, expecting no wins
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move that should result in a win
    game.move(7, 4)  # X
    # Should now be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X