"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until game ends
    moves = [
        (7, 6),  # X first
        (8, 6),  # O second
        (7, 7),  # X third
        (8, 7),  # O fourth
        (7, 8),  # X fifth
        (8, 8),  # O sixth
        (7, 9),  # X seventh
        (8, 9),  # O eighth
        (7, 10), # X ninth - wins horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Out-of-bounds move should raise InvalidMoveError even when game is over
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Occupied cell move should raise InvalidMoveError even when game is over
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play first eight moves without winning
    moves = [
        (7, 6),  # X first
        (8, 6),  # O second
        (7, 7),  # X third
        (8, 7),  # O fourth
        (7, 8),  # X fifth
        (8, 8),  # O sixth
        (7, 9),  # X seventh
        (8, 9),  # O eighth
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in a win for X
    game.move(7, 10)  # X ninth - wins horizontally
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 6),  # X first
        (8, 6),  # O second
        (7, 7),  # X third
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state reflects moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]