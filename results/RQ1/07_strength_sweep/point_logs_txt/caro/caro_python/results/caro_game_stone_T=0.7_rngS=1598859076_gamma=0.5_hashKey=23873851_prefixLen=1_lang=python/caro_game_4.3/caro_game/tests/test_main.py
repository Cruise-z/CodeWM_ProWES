"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Check that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was the winning move
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 2)  # X
    game.move(7, 5)  # O
    game.move(7, 1)  # X
    game.move(7, 6)  # O
    game.move(7, 0)  # X
    game.move(7, 7)  # O
    game.move(7, 8)  # X - wins
    
    # Verify the game is now in a completed state
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the state didn't change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    # Try to move to occupied cell
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to place on occupied cell
    
    # Verify state didn't change
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Execute moves one by one, checking behavior at key points
    moves: List[tuple[int, int]] = [
        (7, 3),  # X first move
        (7, 4),  # O second move
        (7, 2),  # X third move
        (7, 5),  # O fourth move
        (7, 1),  # X fifth move - no win yet
    ]
    
    # Check state before the sixth move
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Fifth move should not produce a win
    assert len(game.history()) == 5
    assert game.status() == Status.IN_PROGRESS
    
    # Sixth move: O places stone
    game.move(7, 6)  # O 
    assert game.status() == Status.IN_PROGRESS
    
    # Seventh move: X places stone
    game.move(7, 0)  # X
    assert game.status() == Status.IN_PROGRESS
    
    # Eighth move: O places stone
    game.move(7, 7)  # O
    assert game.status() == Status.IN_PROGRESS
    
    # Ninth move: X wins horizontally
    game.move(7, 8)  # X - creates horizontal line of 5
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the move that caused the win
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 8
    assert winning_move.player == Player.X
    

def test_reset_behavior() -> None:
    """Test that the reset method correctly restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 2)  # X
    
    # Verify state before reset
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O
    
    # Perform reset
    game.reset()
    
    # Verify state after reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Try to play another move
    game.move(0, 0)  # X
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS