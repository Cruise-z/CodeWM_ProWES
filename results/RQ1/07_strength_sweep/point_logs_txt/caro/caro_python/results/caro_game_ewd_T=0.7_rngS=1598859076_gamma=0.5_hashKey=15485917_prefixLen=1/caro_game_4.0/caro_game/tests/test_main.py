"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the demo runs correctly and produces expected final state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validations."""
    game = CaroGame()
    
    # Play until game ends
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other validation
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    assert game.current_player() == Player.O
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play exactly the canonical moves: first 5 by X, then 4 by O skipping (7, 5)
    canonical_moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 6), (7, 7), (7, 8), (7, 9)
    ]
    
    # Play first 4 moves, verify no win
    for i, (row, col) in enumerate(canonical_moves[:4]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        assert game.current_player() == Player.O if i % 2 == 0 else Player.X
    
    # Make fifth move by X - still no win
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    assert game.current_player() == Player.O

    # Play next 4 moves, O should not win
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 9)
    assert game.status() == Status.X_WON  # Last move by X wins

    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform some moves to make the game non-trivial
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)  # Now X has a 4-stone line
    
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is clear
    board_snapshot = game.board()
    assert all(all(cell is None for cell in row) for row in board_snapshot)