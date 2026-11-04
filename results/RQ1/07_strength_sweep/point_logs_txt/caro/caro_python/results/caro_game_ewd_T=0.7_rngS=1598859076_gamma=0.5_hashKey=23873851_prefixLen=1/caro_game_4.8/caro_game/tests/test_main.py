"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends with a win
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3), (7, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in a completed state
    assert game.status() == Status.X_WON
    
    # Try to make another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # History should remain unchanged
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds, should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move to occupied cell
    game.move(0, 0)  # This should work
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should fail


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves, should not result in a win
    moves = [(7, 0), (6, 0), (7, 1), (6, 1), (7, 2), (6, 2), (7, 3), (6, 3)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play 9th move that results in a win
    game.move(7, 4)  # This completes five in a row horizontally
    
    # Verify the win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 0), (6, 0), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Perform reset
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_snapshot = game.board()
    assert all(cell is None for row in board_snapshot for cell in row)