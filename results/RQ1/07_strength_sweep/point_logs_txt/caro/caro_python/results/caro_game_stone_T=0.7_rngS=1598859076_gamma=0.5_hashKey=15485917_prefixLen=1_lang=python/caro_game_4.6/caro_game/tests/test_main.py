"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the demo runs correctly and produces expected final state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame()
    # First make a few moves to progress the game
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This should be a win for X
    
    # Now attempt to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This creates X win
    
    # Attempt to make an invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells in IN_PROGRESS game."""
    game = CaroGame()
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This creates X win
    
    # Attempt to make a move on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Cell already occupied


def test_canonical_nine_move_win_sequence():
    """Test the exact canonical nine-move horizontal sequence leads to X win."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Play through 8 moves - no win should occur
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 8)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 9)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 10)
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 11)
    assert game.status() == Status.X_WON  # Should win here


def test_reset_behavior():
    """Test the reset functionality properly reinitializes the game state."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # Win for X
    
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Ensure the board is reset
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None