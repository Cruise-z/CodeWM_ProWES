"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    # Complete the game with a win
    game.move(0, 0)
    game.move(1, 0)
    game.move(0, 1)
    game.move(1, 1)
    game.move(0, 2)
    game.move(1, 2)
    game.move(0, 3)
    game.move(1, 3)
    game.move(0, 4)  # This move should cause X to win
    
    # Verify game is in progress before the win
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(2, 2)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to move out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out of bounds (column)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on an IN_PROGRESS game."""
    game = CaroGame()
    
    # Make a valid move
    game.move(0, 0)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves for X to win horizontally
    moves_x = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4)]
    moves_o = [(1, 0), (1, 1), (1, 2), (1, 3)]
    
    # Play X moves
    for row, col in moves_x:
        game.move(row, col)
        # Should not win before 5th move
        assert game.status() == Status.IN_PROGRESS
    
    # Play O moves
    for row, col in moves_o:
        game.move(row, col)
        # Should not win before 9th move
        assert game.status() == Status.IN_PROGRESS
    
    # Final move by X to win
    game.move(0, 5)  # This should create a horizontal line of 6
    
    # Verify X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]