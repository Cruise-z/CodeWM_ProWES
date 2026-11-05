"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that run_demo properly constructs and executes the canonical sequence."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation on finished game."""
    game = run_demo()  # This game ends with X_WON
    assert game.status() == Status.X_WON

    # Try to move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS

    # Play a move
    game.move(0, 0)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal X win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Position: (7, 0) through (7, 8) - horizontal line
    canonical_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins on 9th move
    ]
    
    # Execute moves one by one
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All except the last one
        game.move(row, col)
        # Verify no win before the final move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Verify history is correct
        assert len(game.history()) == i + 1
        # Verify the last player moved was the correct one
        expected_player = Player.X if (i % 2) == 0 else Player.O
        assert game.history()[-1].player == expected_player

    # Execute final move that causes X win
    final_row, final_col = canonical_moves[-1]
    game.move(final_row, final_col)
    
    # Verify the win happened correctly
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.history()[-1].row == final_row
    assert game.history()[-1].col == final_col
    assert game.history()[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test reset restores the game state to pristine condition."""  
    # Start with a demo
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X
    
    # Reset should clear everything
    final_game.reset()
    assert final_game.status() == Status.IN_PROGRESS
    assert len(final_game.history()) == 0
    assert final_game.winner() is None
    assert final_game.current_player() == Player.X  # Default first player
    board_snapshot = final_game.board() 
    for row in board_snapshot:
        for cell in row:
            assert cell is None