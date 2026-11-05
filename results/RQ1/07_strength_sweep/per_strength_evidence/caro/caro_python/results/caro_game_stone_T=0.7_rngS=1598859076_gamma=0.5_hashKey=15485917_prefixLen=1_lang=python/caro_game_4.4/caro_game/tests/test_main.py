"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_run_demo_returns_terminal_game_with_x_win() -> None:
    """Test that the demo executes correctly and ends with X winning."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error_before_other_checks() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    
    # Now win the game
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)
    game.move(7, 12)  # This should win for X
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 13)


def test_validation_precedence_invalid_move_error_for_out_of_bounds() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_validation_precedence_invalid_move_error_for_occupied_cell() -> None:
    """Test that InvalidMoveError is properly raised for occupied cells."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    
    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the exact canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform the first 8 moves without winning
    game.move(7, 3)  # X
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 4)  # O
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 5)  # X
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 6)  # O
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 8)  # O
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 9)  # X
    assert game.status() == Status.IN_PROGRESS
    game.move(7, 10)  # O
    assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should be a win for X
    game.move(7, 11)  # X - this wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior_restores_clean_initial_state() -> None:
    """Test that reset restores a completely clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)  # This should win
    
    # Game state should reflect the win
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Should be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]