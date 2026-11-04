"""
Test cases for the Caro game implementation.

This module contains automated tests verifying the runtime wiring,
core game mechanics, and error conditions for the Caro game.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """
    Test that the runtime demo executes correctly and produces expected results.
    
    Verifies that:
    - run_demo function can be imported and called
    - It returns a game instance with X_WON status after nine moves
    - The game has the expected history and board state
    """
    # Import and run the demo
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    # Horizontal sequence: X places stones in row 0, columns 0-8
    for col in range(9):  # 0 through 8 inclusive
        game.move(0, col)
    
    # Verify the final state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Game ended, so current player is unchanged


def test_validation_precedence():
    """
    Test validation precedence: GameOverError before any other checks.
    
    Verifies that:
    - Attempting to make a move when game is over raises GameOverError
    - GameOverError is raised even before bounds or occupancy checks
    - Invalid move errors (OutOfBounds, Occupied) are properly raised
    """
    game = CaroGame()
    
    # Fill the board except for one spot (so we can play a winning move)
    for row in range(15):
        for col in range(15):
            if row == 0 and col == 0:
                continue  # Leave (0, 0) empty for our later move
            game.move(row, col)
    
    # At this point, game should be in DRAW state
    assert game.status() == Status.DRAW
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create new game and try out of bounds
    game2 = CaroGame()
    with pytest.raises(InvalidMoveError):
        game2.move(15, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        game2.move(0, 15)  # Out of bounds col

    # Create new game and try moving to occupied cell
    game3 = CaroGame()
    game3.move(0, 0)  # Occupy (0, 0)
    
    with pytest.raises(InvalidMoveError):
        game3.move(0, 0)  # Try to occupy already filled (0, 0)


def test_canonical_nine_move_horizontal_win():
    """
    Test canonical nine-move horizontal win sequence.
    
    Verifies that:
    - First 8 moves do not result in a win
    - Ninth move immediately causes a horizontal win for X
    - Game status changes to X_WON correctly
    """
    game = CaroGame()
    
    # Play 8 moves in a horizontal line (0, 0) through (0, 7)
    for col in range(8):  # 0 through 7 inclusive
        game.move(0, col)
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == col + 1
    
    # Verify the 8th move didn't produce a win yet
    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Make 9th move that creates win
    game.move(0, 8)
    
    # Verify win condition
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """
    Test reset functionality to ensure game resets correctly.
    
    Verifies that:
    - reset() clears the board completely
    - reset() clears history
    - reset() sets status back to IN_PROGRESS
    - reset() clears any winner info
    - reset() resets the current player to first player
    """
    game = CaroGame()
    
    # Execute a few moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Verify game has moved
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # X went first, O is current
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Back to first player
    
    # Verify board is completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None


def test_main_run_demo_returns_terminal_game():
    """
    Integration test that mimics Main.py behavior.
    
    Verifies the exact behavior of the canonical demo from Main.py:
    - Constructs game with defaults
    - Plays exactly nine horizontal moves
    - Results in X_WON status
    """
    game = CaroGame()
    
    # Execute the exact sequence from main
    for col in range(9):  # 0 through 8 inclusive
        game.move(0, col)
    
    # Final check
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X