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
    """Test that GameOverError is raised before other validations when game is over."""
    game: Final[CaroGame] = run_demo()  # Should end with X_WIN
    
    # Should raise GameOverError before checking bounds or emptiness
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors_during_in_progress() -> None:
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
    """Test the canonical nine-move sequence results in X win on the ninth move."""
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
        # History should grow with each move
        assert len(game.history()) == i + 1
    
    # Play final move, expect win
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Final board should reflect the last 5 moves
    board = game.board()
    assert board[7][4] == Player.X  # The final win move
    assert board[7][3] == Player.O  # Previous moves
    assert board[7][2] == Player.O
    assert board[7][1] == Player.O
    assert board[7][0] == Player.O
    assert board[6][3] == Player.O  # Previous moves
    assert board[6][2] == Player.O
    assert board[6][1] == Player.O
    assert board[6][0] == Player.O
  

def test_reset_behavior() -> None:
    """Test that reset brings the game back to initial clean state.""" 
    game: Final[CaroGame] = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Should now be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player
    
    # Board should be completely empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None

    # History should be cleared
    assert game.history() == []
    
    # Make sure we can make moves after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should switch to O