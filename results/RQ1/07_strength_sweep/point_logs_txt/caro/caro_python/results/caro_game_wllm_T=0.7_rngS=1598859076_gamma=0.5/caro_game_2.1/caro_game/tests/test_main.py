"""Automated tests for the Caro game implementation, focusing on runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Verify that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when the game is over."""
    game = CaroGame()
    
    # Play moves until game ends (horizontal win for X)
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - completes 5 in a row horizontally
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over and won by X
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row for 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column for 15x15 board
    
    # Test occupied cell moves
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # These moves are chosen to create a horizontal line of 5 X's
    # starting from (7, 0) going right to (7, 4) on a 15x15 board
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - completes 5 in a row horizontally
    ]
    
    # Check that no win occurs before the ninth move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move which should result in a win
    game.move(7, 4)  # X - completes 5 in a row horizontally
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    game = CaroGame()
    
    # Play some moves to change the game state
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify that the game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify that the game state has been reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    assert game.winner() is None
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None