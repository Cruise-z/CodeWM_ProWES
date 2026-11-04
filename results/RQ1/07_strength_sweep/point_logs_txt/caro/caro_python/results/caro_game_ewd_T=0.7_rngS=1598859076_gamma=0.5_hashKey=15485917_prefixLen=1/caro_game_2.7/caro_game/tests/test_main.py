"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the demo runs correctly and produces expected final state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X winning
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Sequence that leads to horizontal X win on ninth move
    moves = [
        (7, 4),  # X plays at (7, 4)
        (7, 3),  # O plays at (7, 3)
        (7, 5),  # X plays at (7, 5)
        (7, 2),  # O plays at (7, 2)
        (7, 6),  # X plays at (7, 6)
        (7, 1),  # O plays at (7, 1)
        (7, 7),  # X plays at (7, 7)
        (7, 0),  # O plays at (7, 0)
        (7, 8),  # X plays at (7, 8) - wins!
    ]
    
    # Play first 8 moves, check no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play last move, check win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play some moves
    game.move(7, 4)
    game.move(7, 3)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Check everything is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board