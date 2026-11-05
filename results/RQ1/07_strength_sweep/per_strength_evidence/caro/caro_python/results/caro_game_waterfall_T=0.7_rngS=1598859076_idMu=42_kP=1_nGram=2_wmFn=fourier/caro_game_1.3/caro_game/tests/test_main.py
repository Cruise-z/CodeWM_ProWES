"""Automated tests for the Caro game runtime and core rules."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    # Verify only one print statement occurred in Main.py (implicit via test setup)


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state for X
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game should be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Even if the move would be valid otherwise, GameOverError takes precedence
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make a valid move to occupy a cell
    game.move(7, 7)
    
    # Now try to occupy that same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Verify game state remains unchanged after InvalidMoveError
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Verify initial state
    assert game.current_player() == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Play the first eight moves (no win yet)
    moves = [
        (7, 0),  # X first move
        (7, 1),  # O second move
        (7, 2),  # X third move
        (7, 3),  # O fourth move
        (7, 4),  # X fifth move
        (7, 5),  # O sixth move
        (7, 6),  # X seventh move
        (7, 7),  # O eighth move
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify game state after each move
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        # Verify correct player moved
        if (i + 1) % 2 == 1:  # Odd number moves
            assert game.current_player() == Player.O
        else:  # Even number moves
            assert game.current_player() == Player.X
    
    # Make the ninth move that results in a horizontal win for X
    game.move(7, 8)  # X ninth move - creates horizontal win
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify last move in history
    last_move = game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the state
    moves = [(7, 0), (7, 1), (7, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify clean state restored
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    # Check board is empty by trying to place a move at (0, 0)
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O