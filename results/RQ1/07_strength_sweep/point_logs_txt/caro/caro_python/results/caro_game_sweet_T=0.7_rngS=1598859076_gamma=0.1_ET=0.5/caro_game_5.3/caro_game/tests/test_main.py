"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from caro.errors import GameOverError as InternalGameOverError
from caro.types import Player as InternalPlayer, Status as InternalStatus


def test_runtime_wiring():
    """Test that runtime wiring works correctly and returns a terminal game with X win."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test validation precedence: GameOverError before any other checks."""
    game = run_demo()  # This ends with X winning
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(InternalGameOverError):
        game.move(0, 5)


def test_invalid_move_errors():
    """Test InvalidMoveError for out-of-bounds and occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(0, 0)  # X goes first
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell again


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves, checking no win
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Should not have won yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Ninth move should win for X
    game.move(0, 4)  # X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # First player restored
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None