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
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X winning
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    # Out of bounds move
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    # Move on occupied cell
    new_game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These moves create a horizontal line of 5 X's (positions 7,6 through 7,10)
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Play first 8 moves - should not result in a win
    for i, (row, col) in enumerate(moves[:-1]):  # All but the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # After each move, the current player should be toggled correctly
        if i % 2 == 0:
            assert game.current_player() == Player.O
        else:
            assert game.current_player() == Player.X
    
    # Make the 9th move which should result in X winning
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = run_demo()  # Start with a completed game
    
    # Verify game is in final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should start with first player
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_error_paths() -> None:
    """Test various error paths in the game logic."""
    game = CaroGame()
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
    
    # Test move on occupied cell
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite
    
    # Test GameOverError after game ends
    # First, we need to create a situation that leads to a win
    game.reset()  # Reset to clear previous state
    # Make enough moves to fill the board or create a win, 
    # but for simplicity, let's create a clear win scenario
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # This should trigger a win for X
    assert game.status() == Status.X_WON
    
    # Now any additional moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)