"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine through
protocol-level tests that focus on runtime wiring, core rules, and error handling.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    # Check that the last move in history is at position (0, 8)
    last_move = final_game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that validation rules are applied in the correct order."""
    game = CaroGame(first_player=Player.X)
    
    # First move should succeed
    game.move(0, 0)
    
    # Attempting to move after game ends should raise GameOverError
    # (We'll simulate this by manually setting the status)
    game._status = Status.X_WON
    with pytest.raises(GameOverError):
        game.move(0, 1)
    
    # Reset game and try another move
    game.reset()
    game.move(0, 0)  # This should work
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - no win should occur
    for i in range(8):
        game.move(0, i)
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move - this should result in a win for X
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset restored initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_game_over_error_raised_after_win() -> None:
    """Test that GameOverError is raised after a win condition is met."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves until we have a horizontal win for X
    moves = [(0, i) for i in range(9)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game ended in win
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 9)


def test_invalid_move_error_on_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame(first_player=Player.X)
    
    # Try moves that are out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_error_on_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Make a move
    game.move(0, 0)
    
    # Try to make another move at the same position
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    # Check that the first move is still in history
    assert game.history()[0].row == 0
    assert game.history()[0].col == 0
    assert game.history()[0].player == Player.X