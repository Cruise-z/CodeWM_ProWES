"""Test suite for the Caro game main demo and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_demo_runtime_wiring():
    """Test that the demo runs correctly and produces expected final state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    # End the game first
    moves_to_end_game = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2),  # Player X - wins here
    ]
    for row, col in moves_to_end_game:
        game.move(row, col)
    assert game.status() == Status.X_WON

    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)

    # Make a valid move to progress the game
    game.move(7, 7)
    # Now try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    # Verify that game state remains unchanged
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal win sequence works."""
    game = CaroGame()
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2),  # Player X - wins here
    ]
    # Make first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Verify no win after 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move to win
    game.move(*moves[-1])
    # Verify win state and winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores game to initial clean state."""
    game = CaroGame()
    moves = [
        (7, 6),  # Player X
        (7, 7),  # Player O
        (7, 5),  # Player X
        (7, 8),  # Player O
        (7, 4),  # Player X
        (7, 9),  # Player O
        (7, 3),  # Player X
        (7, 10), # Player O
        (7, 2),  # Player X - wins here
    ]
    # Make some moves to change state
    for row, col in moves:
        game.move(row, col)
    # Verify state after moves
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.board()[7][2] is Player.X

    # Reset the game
    game.reset()
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    # Verify that initial board configuration is restored
    board = game.board()
    assert all(cell is None for row in board for cell in row)