"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level testing. It ensures runtime wiring, validation precedence,
canonical win detection, reset behavior, and error handling.
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify the game status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move in history is at (7, 4) by Player.X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and make moves to trigger a win
    game = CaroGame()
    
    # Make moves to create a horizontal win for X
    moves = [(7, 0), (7, 5), (7, 1), (7, 6), (7, 2), (7, 7), (7, 3), (7, 8), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell
    
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence that results in a horizontal X win."""
    game = CaroGame()
    
    # The sequence from the main demo
    moves = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - wins
    ]
    
    # Check each move leads to expected state
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Before the ninth move, game should still be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # On ninth move, game should be won
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final verification
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make several moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset brings back initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None] * 15 for _ in range(15)]
    
    # Verify we can make moves again
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS