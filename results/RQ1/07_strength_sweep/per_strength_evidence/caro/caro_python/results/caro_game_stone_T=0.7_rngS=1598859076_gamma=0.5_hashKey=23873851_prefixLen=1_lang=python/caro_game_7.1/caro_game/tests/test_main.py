"""Tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_run_demo_execution_and_final_state() -> None:
    """Test that run_demo executes successfully and results in X_WON status."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # This should result in X_WON
    
    # Try to move after game is finished - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(5, 5)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cell."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move to occupied cell
    game.move(0, 0)  # This should be valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # This should be invalid


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical sequence results in X win exactly at ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of nine moves that leads to horizontal X win
    canonical_moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - wins
    ]
    
    # Play first eight moves - should not result in a win
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All except last
        game.move(row, col)
        # After eighth move, game still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play nineth move - should result in X win
    row, col = canonical_moves[-1]
    game.move(row, col)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should contain 9 moves
    assert len(game.history()) == 9
    expected_history = [
        Move(0, 0, Player.X),
        Move(1, 0, Player.O),
        Move(0, 1, Player.X),
        Move(1, 1, Player.O),
        Move(0, 2, Player.X),
        Move(1, 2, Player.O),
        Move(0, 3, Player.X),
        Move(1, 3, Player.O),
        Move(0, 4, Player.X),
    ]
    assert game.history() == expected_history

    
def test_reset_behavior() -> None:
    """Test reset restores the game state exactly as initialized."""
    # Start with a completed demo
    final_game = run_demo()
    assert final_game.status() == Status.X_WON

    # Call the method to reset the demo
    final_game.reset()

    # After resetting, game state matches initial conditions
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert len(final_game.history()) == 0
    assert final_game.current_player() == Player.X
    
    # Board state is cleared
    board_snapshot = final_game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None