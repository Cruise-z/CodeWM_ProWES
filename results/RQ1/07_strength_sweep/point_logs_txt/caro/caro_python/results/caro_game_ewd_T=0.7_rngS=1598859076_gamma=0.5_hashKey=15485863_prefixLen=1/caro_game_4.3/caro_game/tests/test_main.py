"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and ends in X_WIN."""
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was by Player.X at (7, 11)
    last_move = history[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON status
    
    # Attempting a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors_during_in_progress() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (beyond board limits)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 7)  # Make first move successfully
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical moves create a win exactly on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves leading to horizontal win for X
    moves: List[tuple[int, int]] = [
        (7, 7),  # X first move
        (7, 6),  # O second move
        (7, 8),  # X third move
        (7, 5),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11)  # X ninth move - this should create horizontal win
    ]
    
    # Play first 8 moves, checking game remains in progress
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move - this should result in X win
    game.move(7, 11)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset cleans the board and restores initial state."""
    game = run_demo()  # Start with canonical game ending in X win
    
    # Reset the game
    game.reset()
    
    # After reset, the board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
             
    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # Board size should be preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15