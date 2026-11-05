"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(game.history()) == 9
    # Verify the last move was X at (7, 11)
    last_move = game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends the game with X_WON
    
    # GameOverError should be raised even if move is valid otherwise
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # GameOverError should be raised even if move is out of bounds
    with pytest.raises(GameOverError):
        game.move(100, 100)
    
    # GameOverError should be raised even if move is on occupied cell
    with pytest.raises(GameOverError):
        game.move(7, 3)  # Already occupied by X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Test moves 1 through 8 don't produce a win
    game = CaroGame()
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in a win for X
    game.move(7, 11)  # X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = run_demo()  # Get a game that ended in win
    game.reset()
    
    # After reset, game should be fresh
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell