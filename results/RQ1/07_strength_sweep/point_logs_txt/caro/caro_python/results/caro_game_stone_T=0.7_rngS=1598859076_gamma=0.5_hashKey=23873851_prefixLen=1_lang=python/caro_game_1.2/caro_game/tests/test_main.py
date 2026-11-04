"""Automated tests for the Caro game main module and core functionality."""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should result in a win for X
    assert game.status() == Status.X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(0, 0)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to move again on same cell


def test_canonical_nine_move_horizontal_win():
    """Test canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute first 8 moves without win
    moves = [
        (7, 2),  # X
        (7, 0),  # O
        (7, 3),  # X
        (7, 1),  # O
        (7, 4),  # X
        (6, 2),  # O
        (7, 5),  # X
        (8, 2),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should create a win
    game.move(7, 6)  # X ninth move - creates horizontal win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]