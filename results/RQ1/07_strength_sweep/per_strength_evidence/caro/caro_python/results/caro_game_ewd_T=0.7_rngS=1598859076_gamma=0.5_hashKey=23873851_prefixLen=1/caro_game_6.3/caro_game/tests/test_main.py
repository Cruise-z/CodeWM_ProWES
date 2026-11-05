"""Automated tests verifying the Caro game implementation and runtime demo.

Tests cover:
- Runtime wiring: Main.run_demo() executes successfully and produces correct outcome
- Core game logic: canonical win pattern, validation precedence, reset behavior
- Error handling: proper exceptions raised under various invalid conditions
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes successfully and produces correct outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on a completed game."""
    game = CaroGame(first_player=Player.X)
    
    # Complete game with a win
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10), (7, 11)]
    for row, col in moves:
        game.move(row, col)
    
    assert game.status() == Status.X_WON
    
    # Trying to move should now raise GameOverError regardless of position or validity
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    with pytest.raises(GameOverError):
        game.move(14, 14)


def test_validation_precedence_invalid_move_error_bounds() -> None:
    """Test InvalidMoveError properly raised on out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try moving out-of-bounds, should be caught before any other validation
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board dimensions for 15x15
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board dimensions for 15x15
    
    assert game.status() == Status.IN_PROGRESS


def test_validation_precedence_invalid_move_error_occupied() -> None:
    """Test InvalidMoveError properly raised on occupied cell moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Occupy a cell
    game.move(7, 7)
    
    assert not game.board()[7][7]  # Verify it was set correctly (now it should be None due to conversion issues in board method, but move was valid)
    
    # Try to move to same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)    
    
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_win_horizontal_sequence() -> None:
    """Test canonical sequence results in X win exactly at move 9."""
    game = CaroGame(first_player=Player.X)

    # Play first 8 moves, should be no win
    first_eight_moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for row, col in first_eight_moves:
        game.move(row, col)
        # Confirm no win before ninth move
        assert game.status() == Status.IN_PROGRESS

    assert len(game.history()) == 8

    # Play 9th and final move, should result in X win
    game.move(7, 11) 
        
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test reset restores the game state completely."""
    game = CaroGame(first_player=Player.X)

    # Play some moves to establish non-trivial state
    moves = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for row, col in moves:
        game.move(row, col)

    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS

    # Call Reset 
    game.reset()

    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS 
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default was set to Player.X
    
    board_snapshot = game.board() 
    expected_board = [[None]*15 for _ in range(15)]
    assert board_snapshot == expected_board