"""Automated tests for the Caro game implementation.

Verifies runtime wiring, canonical nine-move horizontal win,
validation precedence, reset behavior, and error paths.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected final state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Should be O's turn, but game ended
    assert len(final_game.history()) == 9
    # Verify the last move was by X
    assert final_game.history()[-1].player == Player.X
    assert final_game.history()[-1].row == 7
    assert final_game.history()[-1].col == 7


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation when game is over."""
    game = run_demo()  # This should result in X_WIN
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - no win expected
    moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), 
        (7, 5), (8, 5), (7, 6), (8, 6)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # History should have correct number of moves
        assert len(game.history()) == i + 1
    
    # Ninth move should result in a win for X
    game.move(7, 7)  # This should create a horizontal line of 5 X's
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Start with a demo game
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # Verify state is reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None