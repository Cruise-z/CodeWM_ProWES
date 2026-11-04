"""Test suite for the Caro game main demo and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, and reset behavior
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Verify that the demo runs correctly and produces expected final state."""
    # Act
    final_game = run_demo()
    
    # Assert
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    # Verify the last move in history is at (7, 8)
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence_gameover_error():
    """Verify GameOverError is raised before any other validation."""
    # Arrange
    game = CaroGame()
    # Make moves to reach a win state
    game.move(0, 0)  # Player X
    game.move(1, 0)  # Player O
    game.move(0, 1)  # Player X
    game.move(1, 1)  # Player O
    game.move(0, 2)  # Player X
    game.move(1, 2)  # Player O
    game.move(0, 3)  # Player X
    game.move(1, 3)  # Player O
    game.move(0, 4)  # Player X - This should trigger a win for X
    # At this point, game should be in X_WON state
    
    # Act & Assert
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_validation_precedence_invalid_move_out_of_bounds():
    """Verify InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds column
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds column


def test_validation_precedence_invalid_move_occupied():
    """Verify InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    # Make one valid move
    game.move(0, 0)  # Player X
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to occupied cell


def test_canonical_nine_move_horizontal_win():
    """Verify the canonical nine-move sequence results in a horizontal win on the ninth move."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert: Play first 8 moves, no win expected
    for i in range(8):
        game.move(7, i)  # Player X makes moves in row 7
        assert game.status() == Status.IN_PROGRESS
    
    # Make the 9th move, which should result in a win
    game.move(7, 8)  # Player X makes 9th move in row 7
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Check the last move in history is the winning one
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_reset_behavior():
    """Verify that reset restores game to initial clean state."""
    # Arrange
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(0, 0)  # Player X
    game.move(1, 1)  # Player O
    game.move(2, 2)  # Player X
    # Game should now be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Act
    game.reset()
    
    # Assert: Reset should restore clean initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    # Verify board is empty by trying to make a move at (0, 0)
    assert game.board()[0][0] is None