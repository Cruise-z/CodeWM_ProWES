"""Test suite for the Caro game's main demo and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_demo_execution_wins_x() -> None:
    """Test that the canonical demo results in X winning."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation.""""
    game = run_demo()  # This results in a completed game.
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assumes 15x15 board
        
    # Test occupied cell
    game.move(0, 0)  # Make one valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that demonstrates a horizontal win."""
    positions = [
        (7, 0),   # X
        (7, 1),   # O  
        (7, 2),   # X
        (7, 3),   # O
        (7, 4),   # X - will form line of 5 and win!
        (7, 5),   # O
        (7, 6),   # X 
        (7, 7),   # O
        (7, 8),   # X
    ]
    
    game = CaroGame()
    
    # Make first 8 moves, should be in progress
    for i in range(8):
        move = positions[i]
        game.move(move[0], move[1])
        assert game.status() == Status.IN_PROGRESS
    
    # Make winning move, should result in X WIN
    game.move(7, 4)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    positions = [
        (7, 0),   # X
        (7, 1),   # O  
        (7, 2),   # X
        (7, 3),   # O
        (7, 4),   # X - will form line of 5 and win!
    ]
    
    game = CaroGame()
    
    # Make some moves, should be in progress
    for row, col in positions:
        game.move(row, col)
        original_winner = game.winner()
    
    # Reset the game
    game.reset()
    
    # Check that the board is empty and no winner remains
    expected_board = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == expected_board
    assert game.winner() is None
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X # X was the first player
    assert game.history() == []