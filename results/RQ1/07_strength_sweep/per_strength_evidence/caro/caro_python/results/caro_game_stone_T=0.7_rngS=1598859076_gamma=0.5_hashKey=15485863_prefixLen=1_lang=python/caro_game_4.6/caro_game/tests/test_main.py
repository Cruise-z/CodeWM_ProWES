"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected canonical win."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Assert that the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Assert that the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Assert that the last move in history is (7, 4) by Player.X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WIN
    
    # Attempting a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a fresh game and playing a move that would be out of bounds
    game2 = CaroGame()
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Out of bounds
    
    # Creating a fresh game and playing a move that would overwrite an existing stone
    game3 = CaroGame()
    game3.move(7, 7)  # Make first move
    with pytest.raises(InvalidMoveError):
        game3.move(7, 7)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move sequence results in X win exactly on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define moves that would result in X horizontal win on ninth move
    moves: List[tuple[int, int]] = [
        (7, 0),  # Move 1: X
        (8, 0),  # Move 2: O
        (7, 1),  # Move 3: X
        (8, 1),  # Move 4: O
        (7, 2),  # Move 5: X
        (8, 2),  # Move 6: O
        (7, 3),  # Move 7: X
        (8, 3),  # Move 8: O
        (7, 4),  # Move 9: X - winning move
    ]
    
    # Play first 8 moves and check that no win occurs
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play final move, expect win
    game.move(7, 4)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset behavior correctly restores game to initial state."""
    game = run_demo()  # Start with a game ending in X win
    
    # Reset the game
    game.reset()
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the original first player (Player.X)
    assert game.current_player() == Player.X
    
    # Size of board should be retained (defaults to 15)
    assert len(board_snapshot) == 15
    assert len(board_snapshot[0]) == 15