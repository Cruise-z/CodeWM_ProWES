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
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows the expected configuration
    board = final_game.board()
    assert board[0][0] == Player.X  # First move
    assert board[0][8] == Player.X  # Winning move
    
    # Verify history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    assert history[-1].player == Player.X  # Last move was X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves until game ends (win by X)
    game.move(0, 0)  # X plays
    game.move(1, 1)  # O plays
    game.move(0, 1)  # X plays
    game.move(1, 2)  # O plays
    game.move(0, 2)  # X plays
    game.move(1, 3)  # O plays
    game.move(0, 3)  # X plays
    game.move(1, 4)  # O plays
    game.move(0, 4)  # X wins
    
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Even if it would be a valid move, it should still raise GameOverError
    # because the game is already over
    with pytest.raises(GameOverError):
        game.move(1, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Valid move to place first stone
    game.move(0, 0)
    
    # Trying to place on occupied cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute moves 1-8
    for col in range(8):
        game.move(0, col)
        # After 7 moves, game should still be in progress
        if col == 7:
            assert game.status() == Status.IN_PROGRESS
    
    # Move 9 should result in X winning
    game.move(0, 8)
    
    # Final state should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9
    
    # Board should show the winning configuration
    board = game.board()
    for col in range(9):
        assert board[0][col] == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    game.move(0, 1)
    
    # Assert game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board


def test_game_over_after_draw() -> None:
    """Test that GameOverError is raised after a draw."""
    # Create a small board for testing draw conditions
    game = CaroGame(size=3, first_player=Player.X)
    
    # Fill the board except one spot to force a draw
    # X plays first
    game.move(0, 0)
    game.move(0, 1)
    game.move(0, 2)
    game.move(1, 0)
    game.move(1, 1)
    game.move(1, 2)
    game.move(2, 0)
    game.move(2, 1)
    
    # Now O should play to finish the last spot
    game.move(2, 2)
    
    # The game should be a draw
    assert game.status() == Status.DRAW
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 2)