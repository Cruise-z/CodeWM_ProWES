"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine,
including runtime wiring, validation precedence, canonical win conditions,
and reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and win it
    game = CaroGame()
    
    # Make moves to create a win for X
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    game.move(7, 7)  # O
    game.move(7, 3)  # X
    game.move(7, 8)  # O
    game.move(7, 2)  # X
    game.move(7, 9)  # O
    game.move(7, 1)  # X - wins here
    
    # Verify game is now won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (positive)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame()
    
    # The sequence to achieve a horizontal X win on the ninth move
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - wins here
    ]
    
    # Execute moves one by one and check intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that we're still in progress until the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        else:
            # On 9th move, should have a win
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final verification
    assert len(game.history()) == 9
    assert game.history()[-1].player == Player.X
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 1


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game
    game = CaroGame()
    
    # Make several moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)  # X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 7
    assert game.history()[0].col == 7