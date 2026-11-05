"""Automated tests for the Caro game main entrypoint and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that run_demo properly wires up the game and produces correct result."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X
    # Verify the last move was by X
    assert final_game.history()[-1].player == Player.X
    assert final_game.history()[-1].row == 7
    assert final_game.history()[-1].col == 4


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on finished game."""
    game = run_demo()
    assert game.status() == Status.X_WON
    # Try to move after game is over - should raise GameOverError regardless
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to play out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Play a valid move to get to IN_PROGRESS state
    game.move(7, 7)
    
    # Try to play on occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_win() -> None:
    """Test canonical nine-move horizontal X win behavior with exact sequence."""
    game = CaroGame(first_player=Player.X)
    
    canonical_moves = [
        (7, 0),  # X move 1
        (6, 0),  # O move 1
        (7, 1),  # X move 2
        (6, 1),  # O move 2
        (7, 2),  # X move 3
        (6, 2),  # O move 3
        (7, 3),  # X move 4
        (6, 3),  # O move 4
        (7, 4),  # X move 5 - completes 5-in-a-row horizontally
    ]
    
    # Verify no win before the 9th move
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # All except the last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
        
    # The 9th move should result in a win
    game.move(7, 4)
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test reset restores clean game state."""
    # Start with a completed game
    final_game = run_demo()
    assert final_game.status() == Status.X_WON
    
    # Call reset
    final_game.reset()
    
    # Check all elements are reset
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.winner() is None
    assert len(final_game.history()) == 0
    assert final_game.current_player() == Player.X
    
    # Board should be completely empty
    board_snapshot = final_game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Try to play another move
    final_game.move(7, 7)
    
    assert len(final_game.history()) == 1
    assert final_game.status() == Status.IN_PROGRESS
    assert final_game.current_player() == Player.O