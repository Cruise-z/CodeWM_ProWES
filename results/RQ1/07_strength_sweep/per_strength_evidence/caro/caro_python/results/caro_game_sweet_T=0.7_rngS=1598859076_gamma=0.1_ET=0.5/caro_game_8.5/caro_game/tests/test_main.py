"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that runtime wiring works and leads to expected canonical win."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence game_over_error_before_other_checks():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to trigger a win for X
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)
    game.move(8, 3)
    game.move(7, 5)
    game.move(9, 3)
    game.move(7, 6)
    game.move(10, 3)
    game.move(7, 7)  # This move should win for X
    
    # At this point, game should be over and raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_invalid_move_errors_for_out_of_bounds_and_occupied():
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Move positions: (row, col) forming a horizontal line for Player.X
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (6, 3), (8, 3), (9, 3), (10, 3)
    ]
    
    # Move 1 through 8: should not result in a win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9: should result in a win for X
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is reset
    assert game.current_player() == Player.X