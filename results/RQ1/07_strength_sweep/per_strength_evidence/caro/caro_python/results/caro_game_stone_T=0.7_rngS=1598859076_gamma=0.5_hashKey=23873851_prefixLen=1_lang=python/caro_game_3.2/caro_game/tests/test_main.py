"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical win behavior,
validation precedence, and reset functionality of the Caro game
through protocol-level tests.
"""

import pytest
from typing import List
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify the game has ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify the final move was recorded in history
    history = final_game.history()
    assert len(history) == 9
    assert history[-1].row == 6
    assert history[-1].col == 11
    assert history[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends
    moves = [
        (6, 1), (6, 0), (6, 2), (6, 3), (6, 4), 
        (6, 5), (6, 6), (6, 7), (6, 11)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move to occupied cell - should raise InvalidMoveError
    game.move(0, 0)  # First move should work
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to reoccupy
    
    # Verify state is unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play the exact canonical sequence
    moves = [
        (6, 1),   # X
        (6, 0),   # O  
        (6, 2),   # X
        (6, 3),   # O
        (6, 4),   # X
        (6, 5),   # O
        (6, 6),   # X
        (6, 7),   # O
        (6, 11)   # X - wins horizontally!
    ]
    
    # Play all moves except the last one
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # Verify no win before the last move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Play the final move that causes X win
    game.move(6, 11)
    
    # Verify X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset() restores the game to pristine initial state."""
    # Start with a game and make some moves
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify state is changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify state is restored
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None