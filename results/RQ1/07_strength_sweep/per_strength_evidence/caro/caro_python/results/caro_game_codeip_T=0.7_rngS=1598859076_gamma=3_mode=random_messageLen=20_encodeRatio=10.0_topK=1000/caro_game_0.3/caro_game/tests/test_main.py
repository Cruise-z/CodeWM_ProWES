"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    # Make moves to end the game
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(1, 1)  # O
    game.move(0, 2)  # X
    game.move(1, 2)  # O
    game.move(0, 3)  # X
    game.move(1, 3)  # O
    game.move(0, 4)  # X - Win for X
    # Game should now be over
    assert game.status() == Status.X_WON
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 2)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds or occupied cells."""
    game = CaroGame()
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    # Test occupied cell move
    game.move(0, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Should fail since cell is occupied
    # Ensure game state remains unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # The canonical sequence
    moves = [
        (0, 0),  # X
        (0, 9),  # O
        (0, 1),  # X
        (0, 10), # O
        (0, 2),  # X
        (0, 11), # O
        (0, 3),  # X
        (0, 12), # O
        (0, 4),  # X - Win on 9th move
    ]
    
    # Execute first 8 moves; game should still be in progress
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.current_player() == (Player.O if i % 2 == 0 else Player.X)
    
    # Make the 9th move that causes a win
    game.move(0, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should contain 9 moves
    assert len(game.history()) == 9
    # Current player should remain X (since game is over)
    assert game.current_player() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Start with a game in progress
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset
    game.reset()
    
    # Check that game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None