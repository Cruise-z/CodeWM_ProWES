"""Test suite for the Caro game main entrypoint and core functionality.

This module verifies the behavior of the canonical nine-move demo,
validation precedence, win detection, reset behavior, and error handling
through protocol-level tests that import and execute Main.py and caro modules.
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test that Main.run_demo() executes correctly and produces expected outcome."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows the correct pattern for a win
    board_state = final_game.board()
    # Check that the winning row (row 7) has X in positions 2-6
    expected_row = [Player.X, Player.X, Player.X, Player.X, Player.X, None, None, None, None, None, None, None, None, None, None]
    assert board_state[7] == expected_row
    
    # Verify the move history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - this should result in a win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # After win, attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state remains unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test occupied cell move
    game.move(0, 0)  # This should succeed
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should fail since it's occupied
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the specific canonical sequence results in a win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Verify no win before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # The ninth move should trigger a win
    game.move(7, 2)  # X wins horizontally
    
    # Verify the win occurred
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset() properly restores the game to initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Since X started and made 3 moves
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]