"""Automated tests for the Caro game implementation and runtime demo."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This creates a game that ends in X win after 9 moves
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (too large index)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play on the same cell
    
    # Game state should be unchanged (still IN_PROGRESS)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Should have switched to O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves leading to horizontal X win
    moves: List[tuple[int, int]] = [
        (7, 5),  # X plays at center-left
        (7, 6),  # O plays adjacent to X
        (7, 7),  # X plays next to previous X
        (7, 8),  # O plays adjacent to previous O
        (7, 9),  # X plays next to previous X
        (7, 4),  # O plays left of first X
        (7, 10), # X plays right of last X
        (7, 3),  # O plays left of first X
        (7, 11), # X plays right of last X - completes five in a row!
    ]
    
    # Play first 8 moves, verify no win yet
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play final move that causes X win
    final_row, final_col = moves[8]
    game.move(final_row, final_col)
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has 9 moves
    assert len(game.history()) == 9
    
    # Verify final move in history matches expected
    last_move = game.history()[-1]
    assert last_move.row == final_row
    assert last_move.col == final_col
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    game.move(7, 7)  # X plays in center
    game.move(7, 8)  # O plays adjacent
    
    # Verify state is changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None