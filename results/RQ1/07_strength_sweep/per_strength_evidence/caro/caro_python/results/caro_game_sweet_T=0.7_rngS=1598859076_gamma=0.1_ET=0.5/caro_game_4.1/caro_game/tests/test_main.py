"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that runtime wiring works correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify final player is X (since X started and won)
    assert game.current_player() == Player.X
    
    # Verify winner is X
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # Make a move to put the game in progress
    game.move(7, 0)
    
    # Try to make another move in bounds but occupied
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
    
    # Try to make a move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Finish the game with a win
    game.move(7, 1)
    game.move(7, 2)
    game.move(7, 3)
    game.move(7, 4)
    
    # At this point, game should be over and attempting any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Construct a fresh game for this test
    game = CaroGame()
    
    # Make first 8 moves, none should win
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move except the last, status should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9 should win for X
    game.move(7, 4)  # X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Create a game and perform some moves
    game = CaroGame()
    
    # Perform a few moves
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    
    # Reset the game
    game.reset()
    
    # After reset, state should be clean
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None