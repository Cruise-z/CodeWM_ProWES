"""Automated tests verifying the Caro game implementation.

This module contains protocol-level tests that verify:
- Runtime wiring and the canonical nine-move horizontal win
- Validation precedence (GameOverError before other checks)
- InvalidMoveError on out-of-bounds and occupied cells during IN_PROGRESS
- Reset behavior restoring clean initial state
- Error path handling
"""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.X
    assert final_game.winner() == Player.X

    # Verify the last few moves in history are correct
    last_moves: List[Move] = final_game.history()[-3:]
    assert last_moves[-1].row == 7
    assert last_moves[-1].col == 4
    assert last_moves[-1].player == Player.X

    # Check board is properly set up
    board_state = final_game.board()
    assert board_state[7][4] == Player.X  # Last move
    assert board_state[7][0] == Player.X  # First move
    assert board_state[6][0] == Player.O  # Opponent move


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on completed games."""
    game = run_demo()
    assert game.status() == Status.X_WON

    # Try to make another move after game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # History should be unchanged
    assert len(game.history()) == 9

    # Board state should be unchanged
    board_state = game.board()
    assert board_state[7][4] == Player.X
    assert board_state[7][0] == Player.X
    assert board_state[6][0] == Player.O


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised on out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Try to play on occupied cell
    game.move(0, 0)  # This move should succeed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    
    # This should fail since (0, 0) is taken
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)

    # History should be unchanged
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence behavior step-by-step."""
    game = CaroGame(first_player=Player.X)

    # Play first 8 moves, none should result in a win
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should grow with each move
        assert len(game.history()) == i + 1

    # Ninth move should result in a win
    game.move(7, 4)  # X wins horizontally at row 7
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X

    # Verify the win happened correctly
    board_state = game.board()
    assert board_state[7][0] == Player.X
    assert board_state[7][1] == Player.X
    assert board_state[7][2] == Player.X
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X
    assert board_state[6][0] == Player.O


def test_reset_behavior() -> None:
    """Test reset restores the game to a clean initial state."""
    # Start with a completed game
    final_game = run_demo()
    assert final_game.status() == Status.X_WON

    # Reset the game
    final_game.reset()

    # Check reset properties
    assert final_game.status() == Status.IN_PROGRESS
    assert len(final_game.history()) == 0
    assert final_game.winner() is None
    assert final_game.current_player() == Player.X  # Default first player

    # Check board is cleared
    board_state = final_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None

    # Try to play again
    final_game.move(0, 0)
    assert final_game.status() == Status.IN_PROGRESS
    assert len(final_game.history()) == 1
    assert final_game.current_player() == Player.O


def test_game_over_error_propagated_from_move() -> None:
    """Ensure GameOverError properly propagates when trying to move in a completed game."""
    game = run_demo()
    assert game.status() == Status.X_WON

    # Trying to move should raise GameOverError even if coordinates are valid
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Also check with a valid move that is outside the bounds of our test
    with pytest.raises(GameOverError):
        game.move(5, 5)

    # History should be unchanged
    assert len(game.history()) == 9


def test_invalid_move_error_propagated_from_move() -> None:
    """Ensure InvalidMoveError properly propagates when trying an illegal move."""
    game = CaroGame(first_player=Player.X)

    # Out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)

    # Try to play on occupied cell
    game.move(0, 0)  # This should work
    assert len(game.history()) == 1

    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should fail as cell is taken
    assert len(game.history()) == 1  # History should be unchanged