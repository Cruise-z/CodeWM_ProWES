"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_run_demo_returns_ended_game_with_x_win():
    """Test that the demo run results in a terminal game with X as winner."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence_game_over_error_before_other_checks():
    """Test GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This creates a won game
    assert game.status() == Status.X_WON
    
    # Attempt to make a move when game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_for_bounds_and_occupied():
    """Test InvalidMoveError raised for out-of-bounds or occupied cells in IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Out-of-bounds moves should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Occupied cell should raise InvalidMoveError
    game.move(7, 4)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 4)  # Try to move on occupied cell


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical nine-move horizontal sequence leads to X win on ninth."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exactly eight moves without a win
    moves = [
        (7, 4),  # Player X
        (8, 4),  # Player O
        (7, 5),  # Player X
        (8, 5),  # Player O
        (7, 6),  # Player X
        (8, 6),  # Player O
        (7, 7),  # Player X
        (8, 7),  # Player O
        # (7, 8)  # Player X - this move wins for X
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Ensure no win occurs before the ninth move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Now make the winning move
    game.move(7, 8)  # Player X - this move wins for X
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior_restores_clean_initial_state():
    """Test the reset functionality restores a completely clean initial game state."""
    game = run_demo()  # Start with finished game
    assert game.status() == Status.X_WON
    
    # Perform reset
    game.reset()
    
    # Check initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Check board
    board_state = game.board()
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check history
    assert len(game.history()) == 0