"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical win behavior,
validation precedence, reset behavior, and error paths of the Caro game
implementation through deterministic unit tests.
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    # Run the demo sequence
    final_game = run_demo()
    
    # Verify the final game state shows X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the final move
    board = final_game.board()
    assert board[7][2] == Player.X  # The winning move
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10) # O
    game.move(7, 2)  # X (winning move)
    
    # Verify the game is now in X_WON state
    assert game.status() == Status.X_WON
    
    # Try to make another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state hasn't changed
    assert game.status() == Status.X_WON


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make an out-of-bounds move (column too large)
    with pytest.raises(InvalidMoveError):
        game.move(0, 20)
    
    # Try to make a move on an occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell
    
    # Verify the game state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute moves one by one, checking that win doesn't happen until the 9th move
    moves = [
        (7, 6),  # X: First move
        (7, 7),  # O: Second move
        (7, 5),  # X: Third move
        (7, 8),  # O: Fourth move
        (7, 4),  # X: Fifth move
        (7, 9),  # O: Sixth move
        (7, 3),  # X: Seventh move
        (7, 10), # O: Eighth move
    ]
    
    # Verify no win before the 9th move
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # The 9th move should result in a win
    game.move(7, 2)  # X: Ninth move (winning move)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the move was recorded in history
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 2
    assert history[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset() properly restores the game state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 5)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be first player
    
    # Verify board is empty
    board = game.board()
    for i in range(len(board)):
        for j in range(len(board[i])):
            assert board[i][j] is None