"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime entrypoint runs correctly and produces expected result."""
    game: Final[CaroGame] = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify history length
    assert len(game.history()) == 9
    # Verify final moves in history
    final_move: Final[Move] = game.history()[-1]
    assert final_move.row == 7
    assert final_move.col == 4
    assert final_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is ended."""
    game: Final[CaroGame] = run_demo()  # Should end with X_WIN
    
    # Should raise GameOverError before checking bounds or emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors_during_game() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make one valid move so game is IN_PROGRESS
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Test occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win only on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Sequence: X, O, X, O, X, O, X, O, X
    moves: Final[list[tuple[int, int]]] = [
        (7, 0), (6, 0),  # X, O
        (7, 1), (6, 1),  # X, O
        (7, 2), (6, 2),  # X, O
        (7, 3), (6, 3),  # X, O
        (7, 4),          # X - wins horizontally
    ]
    
    # Play first 8 moves, verify no win
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # History should reflect 1-8 moves
        assert len(game.history()) == i + 1
    
    # Play final ninth move, verify win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
  

def test_reset_behavior() -> None:
    """Test that reset brings the game back to pristine initial state.""" 
    game: Final[CaroGame] = run_demo()  # End with X win 
    assert game.status() == Status.X_WON

    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None

    # History should be clear
    assert game.history() == []
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should reset to first player