"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that Main.run_demo() executes the canonical sequence and ends with X_WON."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence leads to win on the ninth move."""
    game = CaroGame()
    
    # Sequence of moves that results in a horizontal win for X on the ninth move
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins here
    ]
    
    # Verify no win before ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in a win
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = run_demo()  # Get a game in a final state
    
    # Verify game is in a non-initial state
    assert game.status() != Status.IN_PROGRESS
    assert len(game.history()) > 0
    
    game.reset()  # Reset the game
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None