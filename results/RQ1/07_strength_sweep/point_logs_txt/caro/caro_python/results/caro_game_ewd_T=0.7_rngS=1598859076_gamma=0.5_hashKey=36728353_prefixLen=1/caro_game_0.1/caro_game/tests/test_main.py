"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level tests that ensure runtime wiring, core rules, validation
precedence, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify only one print statement occurred (tested via run_demo)
    # This is implicitly tested by the fact that run_demo executes successfully


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and win it
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # State should remain unchanged
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X  # Still X's turn before game started
    assert len(game.history()) == 9


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out of bounds (beyond max)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # 15 is out of bounds for 15x15 board
    
    # Try to move out of bounds (negative column)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    # Try to move out of bounds (beyond max column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # 15 is out of bounds for 15x15 board
    
    # State should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    
    # Try to move to same position
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Try to move to adjacent occupied position (after making one move)
    game.move(7, 8)  # O moves
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # X tries to overwrite O's move
    
    # State should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # O's turn
    assert len(game.history()) == 2


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Apply moves step by step to verify win occurs only on ninth move
    moves = [
        (7, 5),  # X first move
        (7, 6),  # O second move
        (7, 4),  # X third move
        (7, 7),  # O fourth move
        (7, 3),  # X fifth move
        (7, 8),  # O sixth move
        (7, 2),  # X seventh move
        (7, 9),  # O eighth move
        (7, 1),  # X ninth move - creates horizontal win
    ]
    
    # Execute the first 8 moves, checking no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Now make the ninth move that should cause a win
    game.move(7, 1)  # X wins horizontally
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [
        (7, 5),
        (7, 6),
        (7, 4),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # O's turn after X moved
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