"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # X won, so O's turn was last
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, make a move to put the game in progress
    game.move(7, 7)
    
    # Now win the game
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 8)  # This should win for X
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied."""
    game = CaroGame()
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves, expecting no win yet
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move completes the horizontal line for X
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify final history has all nine moves
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 11
    assert history[-1].player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Perform some moves to change the game state
    game.move(7, 7)
    game.move(7, 8)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset restored initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]