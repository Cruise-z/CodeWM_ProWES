"""Automated tests for the Caro game implementation.

This module verifies the runtime wiring, canonical nine-move sequence,
validation precedence, reset behavior, and error paths as per the
design specifications.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() returns a terminal game with X win after nine moves."""
    final_game = run_demo()
    
    # Verify the game has reached terminal state
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final player is X (who made the winning move)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make a move to reach terminal state
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)  # This should result in a win for X
    
    # Verify game is in terminal state
    assert game.status() == Status.X_WON
    
    # Verify GameOverError is raised for any subsequent move
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied spots on IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell moves
    game.move(7, 6)
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Position already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # Sequence of moves that results in a horizontal win for X on the 9th move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 5), (6, 5), (7, 8), (6, 8), 
        (7, 9)
    ]
    
    # Verify game is in progress before making moves
    assert game.status() == Status.IN_PROGRESS
    
    # After 1 to 8 moves, game should still be in progress
    for i, (row, col) in enumerate(moves[:-1], 1):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i
    
    # On the 9th move, X should win
    game.move(*moves[-1])
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves to change state
    game.move(7, 6)
    game.move(6, 6)
    
    # Verify game has changed state
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]