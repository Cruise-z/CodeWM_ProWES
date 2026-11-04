"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level tests that ensure runtime wiring, core rules, and
error handling work as expected.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Verify runtime wiring and the canonical nine-move demo works correctly."""
    # Run the demo and check the final state
    final_game = run_demo()
    
    # Check that the game ended with X winning
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify the last move was by Player X at (7, 1)
    last_move = history[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 1


def test_validation_precedence():
    """Verify validation precedence: GameOverError before other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    moves = [(7, 5), (7, 6), (7, 4), (7, 7), (7, 3), (7, 8), (7, 2), (7, 9), (7, 1)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X won), so any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move would be valid otherwise, GameOverError should take precedence
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors():
    """Verify InvalidMoveError for out-of-bounds and occupied positions during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move on occupied cell


def test_canonical_nine_move_horizontal_win():
    """Verify canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves (no win yet)
    moves = [(7, 5), (7, 6), (7, 4), (7, 7), (7, 3), (7, 8), (7, 2), (7, 9)]
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each of the first 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that history reflects the correct moves
        history = game.history()
        assert len(history) == i + 1
        assert history[-1].player == (Player.X if i % 2 == 0 else Player.O)
    
    # Make the ninth move that causes a win
    game.move(7, 1)  # Should cause X to win
    
    # Check that game ended with X winning
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that history now contains 9 moves
    history = game.history()
    assert len(history) == 9
    # Check that final move was X at (7, 1)
    assert history[-1].player == Player.X
    assert history[-1].row == 7
    assert history[-1].col == 1


def test_reset_behavior():
    """Verify that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [(7, 5), (7, 6), (7, 4), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Check that we can make moves again
    game.move(7, 7)  # Should succeed
    assert game.status() == Status.IN_PROGRESS  # Should still be in progress