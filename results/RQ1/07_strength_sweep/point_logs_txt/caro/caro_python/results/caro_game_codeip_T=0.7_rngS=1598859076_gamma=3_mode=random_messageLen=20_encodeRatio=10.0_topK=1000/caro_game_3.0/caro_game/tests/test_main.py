"""Automated tests for the Caro game main demo and core functionalities.

This module verifies:
- Runtime wiring via Main.run_demo() returns a terminal game with X win after nine moves
- Validation precedence: GameOverError before any other checks
- Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    # Act
    final_game = run_demo()
    
    # Assert
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    # Arrange
    game = CaroGame()
    # End the game first
    game.move(0, 0)  # O move
    game.move(0, 1)  # X move
    game.move(0, 2)  # O move
    game.move(0, 3)  # X move
    game.move(0, 4)  # O move - X wins here
    
    # Act & Assert
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_validation_precedence_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds


def test_validation_precedence_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cells during IN_PROGRESS."""
    # Arrange
    game = CaroGame()
    game.move(0, 0)  # X makes a move
    
    # Act & Assert
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    # Arrange
    game = CaroGame(size=15, first_player=Player.X)
    
    # Moves that build up to a horizontal win by X on the 9th move
    moves = [
        (7, 3),  # X move 1
        (7, 4),  # O move 1
        (7, 5),  # X move 2
        (7, 6),  # O move 2
        (7, 7),  # X move 3
        (7, 8),  # O move 3
        (7, 9),  # X move 4
        (7, 10), # O move 4
        (7, 11)  # X move 5 - wins horizontally!
    ]
    
    # Act & Assert: Check state after each move
    # After 8 moves, game should still be in progress
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # After 9th move, game should be won by X
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset() properly resets the game to its initial state."""
    # Arrange
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves to change the state
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    
    # Act
    game.reset()
    
    # Assert: Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]