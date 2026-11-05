"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations if game is over."""
    game = run_demo()  # This results in a completed game state
    
    # Attempting to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell moves."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(0, 0)  # Make one valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves without winning
    canonical_moves = [
        (7, 7),   # X
        (7, 6),   # O
        (7, 8),   # X
        (7, 5),   # O
        (7, 9),   # X
        (7, 4),   # O
        (7, 10),  # X
        (7, 3),   # O
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in win
    game.move(7, 11)  # X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that game state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X


def test_demo_prints_status_once():
    """Test that the demo runs exactly once and prints correctly."""
    # This test ensures runtime correctness by running the demo
    import io
    import sys
    
    captured_output = io.StringIO()
    sys.stdout = captured_output
    
    try:
        final_game = run_demo()
        output = captured_output.getvalue().strip()
    finally:
        sys.stdout = sys.__stdout__
    
    assert output == "Status: X_WON"
    assert final_game.status() == Status.X_WON