"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This ends with X winning
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Should fail because game is over


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()  # Fresh game
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Test occupied cell move
    game.move(0, 0)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # Move positions: (row, col) forming a horizontal line
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - should win here
    ]
    
    # Play first 8 moves, should be IN_PROGRESS
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play 9th move, should win
    row, col = moves[8]
    game.move(row, col)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Start with a non-standard game state
    game = CaroGame()
    game.move(0, 0)  # Make one move to change state
    game.move(0, 1)  # Another move
    
    # Reset it
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    # Check that board is empty using direct access since we don't expose private attrs
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None