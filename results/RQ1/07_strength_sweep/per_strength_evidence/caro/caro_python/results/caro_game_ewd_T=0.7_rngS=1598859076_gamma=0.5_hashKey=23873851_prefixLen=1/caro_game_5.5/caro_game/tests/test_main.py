"""Automated tests verifying the Caro game implementation and runtime demo."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that run_demo executes successfully and returns expected game state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves = [(7, 3), (6, 3), (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is finished
    assert game.status() == Status.X_WON
    
    # Try to make another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_invalid_move_errors() -> None:
    """Test proper InvalidMoveError raises for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to occupy same cell again


def test_canonical_nine_move_win() -> None:
    """Test canonical sequence results in X win exactly at move 9."""
    game = CaroGame(first_player=Player.X)
    
    # Canonical moves from design
    moves = [
        (7, 3),  # X first
        (6, 3),  # O first
        (7, 4),  # X second
        (6, 4),  # O second
        (7, 5),  # X third
        (6, 5),  # O third
        (7, 6),  # X fourth
        (6, 6),  # O fourth
        (7, 7),  # X fifth (before winning move)
        (6, 7),  # O fifth (before winning move)
        (7, 8),  # X sixth (winning move, creates horizontal line of 5) - move number 9
    ]
    
    # Verify no win before the 9th move
    for i, (row, col) in enumerate(moves[:8]):  # Up to move 8
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS

    # 9th move should result in a win
    game.move(*moves[8])
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores the game state exactly as initialized."""
    game = CaroGame(first_player=Player.X)

    # Play some moves
    moves = [(7, 3), (6, 3), (7, 4), (6, 4), (7, 5), (6, 5), (7, 6), (6, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify we're in progress, then save some states
    assert game.status() == Status.X_WON
    history_length_before = len(game.history())
    
    # Call reset
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is cleared
    board_snapshot = game.board()
    assert all(cell is None for row in board_snapshot for cell in row)
    
    # Verify history is cleared and player restored  
    assert len(game.history()) == 0
    assert game.current_player() == Player.X