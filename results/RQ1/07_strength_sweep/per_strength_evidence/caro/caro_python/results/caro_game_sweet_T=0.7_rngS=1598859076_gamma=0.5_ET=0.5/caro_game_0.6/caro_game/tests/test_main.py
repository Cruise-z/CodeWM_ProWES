"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    
    # Try to make another move while game is still in progress - should succeed
    game.move(7, 8)
    
    # Now win the game
    game.move(7, 6)
    game.move(7, 9)
    game.move(7, 5)
    game.move(7, 10)  # This should cause X to win
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Trying to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 0)
    
    # Creating a new game and making an invalid move (occupied cell) should raise InvalidMoveError
    new_game = CaroGame()
    new_game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        new_game.move(7, 7)  # Invalid - occupied
    
    # Creating a new game and making an invalid move (out of bounds) should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 7)  # Invalid - out of bounds


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Positions for the canonical nine-move horizontal X win
    moves = [
        (7, 4),  # X
        (7, 5),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 1),  # X
        (7, 8),  # O
        (7, 0),  # X - should win here
    ]
    
    # Play the first 8 moves - no win should occur
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play the 9th move - X should win
    row, col = moves[8]
    game.move(row, col)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history
    assert len(game.history()) == 9
    assert game.history()[8].player == Player.X
    assert game.history()[8].row == 7
    assert game.history()[8].col == 0


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 6)
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None