"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level tests that focus on runtime wiring, core rules,
validation precedence, and reset behavior.
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board shows the expected configuration
    board_state = final_game.board()
    # Check that the top row has X's in positions 0-8
    for col in range(9):
        assert board_state[0][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, make a move to put the game in progress
    game.move(0, 0)
    
    # Now make a move to win the game
    game.move(0, 1)
    game.move(0, 2)
    game.move(0, 3)
    game.move(0, 4)  # This should result in a win for X
    
    # Check that the game status is now X_WON
    assert game.status() == Status.X_WON
    
    # Try to make another move after the game has ended - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Make a move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move horizontal win scenario."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play moves 1-8: X plays horizontally across the top row
    for col in range(8):
        game.move(0, col)
        # After 7 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Current player should be X throughout
        assert game.current_player() == Player.X
    
    # Make move 9: X wins by completing a horizontal line of 5
    game.move(0, 8)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make several moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify the game has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None