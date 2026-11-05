"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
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
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board shows a win for X
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 0)  # X
    game.move(7, 2)  # O
    game.move(7, 1)  # X
    game.move(7, 4)  # O
    game.move(7, 3)  # X
    game.move(7, 6)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 7)  # X - win
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even invalid moves after game over should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(100, 100)  # Out of bounds


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - no win expected
    moves = [
        (7, 0),  # X
        (7, 2),  # O
        (7, 1),  # X
        (7, 4),  # O
        (7, 3),  # X
        (7, 6),  # O
        (7, 5),  # X
        (7, 8),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should create a win for X
    game.move(7, 7)  # X - completes horizontal line of 5
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Play some moves
    original_game.move(7, 0)  # X
    original_game.move(7, 2)  # O
    
    # Verify game state changed
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 2
    assert original_game.current_player() == Player.O
    
    # Reset the game
    original_game.reset()
    
    # Verify reset state
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 0
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X  # Should be first player
    
    # Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_moves_during_game() -> None:
    """Test that invalid moves during an IN_PROGRESS game raise InvalidMoveError."""
    game = CaroGame(first_player=Player.X)
    
    # Valid moves
    game.move(7, 0)  # X
    game.move(7, 2)  # O
    
    # Try to make a move in an occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Already occupied by X
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Try to make a move outside the board (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative coordinate
    
    # Game state should be unchanged after failed moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2  # Only two valid moves
    assert game.current_player() == Player.O  # Should still be O's turn


def test_game_over_error_not_raised_for_valid_moves() -> None:
    """Test that GameOverError is not raised for valid moves during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Make several valid moves
    game.move(7, 0)  # X
    game.move(7, 2)  # O
    game.move(7, 1)  # X
    game.move(7, 3)  # O
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # These should all succeed without raising GameOverError
    game.move(7, 4)  # X
    game.move(7, 5)  # O
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5