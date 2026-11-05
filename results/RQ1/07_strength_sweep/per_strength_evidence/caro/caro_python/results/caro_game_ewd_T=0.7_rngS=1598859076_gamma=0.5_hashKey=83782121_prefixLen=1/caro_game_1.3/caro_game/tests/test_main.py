"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
headless, deterministic tests that cover runtime wiring, core rules, validation
precedence, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final state is as expected
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and force it to end in a win
    game = CaroGame()
    
    # Make moves to create a win for X
    # Horizontal win at row 7: X at cols 5-9
    moves = [
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X
        (6, 7),  # O
        (7, 8),  # X
        (6, 8),  # O
        (7, 9),  # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # The game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Test move on occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on occupied cell
        
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence results in X win on ninth move."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Canonical nine-move sequence for horizontal X win
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 12), # O
        (7, 13), # X - wins here
    ]
    
    # Verify no win before ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Ninth move should result in win
    game.move(7, 13)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game
    game = CaroGame()
    
    # Make several moves
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # X went first, so O is current
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Make another move after reset
    game.move(5, 5)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].row == 5
    assert game.history()[0].col == 5
    assert game.history()[0].player == Player.X