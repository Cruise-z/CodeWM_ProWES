"""Automated tests for the Caro game runtime and core behavior."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to create a win for X
    moves = [(7, 4), (7, 5), (7, 3), (7, 6), (7, 2), (7, 7), (7, 1), (7, 8), (7, 0)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Positions: (row, col) for X to win horizontally
    moves = [
        (7, 4),  # X first
        (7, 5),  # O second
        (7, 3),  # X third
        (7, 6),  # O fourth
        (7, 2),  # X fifth
        (7, 7),  # O sixth
        (7, 1),  # X seventh
        (7, 8),  # O eighth
        (7, 0),  # X ninth - horizontal win
    ]
    
    # Play first eight moves, no win expected
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play ninth move, should result in win
    game.move(*moves[-1])  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all moves
    history: List[Move] = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 0
    assert history[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player
    assert game.current_player() == Player.X
    
    # Board size should be preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15