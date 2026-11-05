"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_run_demo_returns_ended_game_with_x_win():
    """Test that the demo run produces a terminal game with X as winner."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence_game_over_error_before_other_checks():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X winning
    assert game.status() == Status.X_WON
    
    # Attempting to move after game end should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_error_for_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    assert game.status() == Status.IN_PROGRESS
    
    # Out of bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_error_for_occupied_cell():
    """Test that InvalidMoveError is raised for moves on occupied cells on IN_PROGRESS game."""
    game = CaroGame()
    assert game.status() == Status.IN_PROGRESS
    
    # Make a valid move
    game.move(7, 7)
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
    
    # Try to move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Still only one move
    assert game.current_player() == Player.O  # Still O's turn


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical nine-move horizontal sequence leads to X win on ninth."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Sequence of moves: each move is (row, col)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins
    ]
    
    # Play first 8 moves, check no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
        
    # Ninth move should win
    game.move(moves[-1][0], moves[-1][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 8)
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Reset
    game.reset()
    
    # Should have clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board