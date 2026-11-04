"""Automated tests for the Caro game runtime and core rules."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # Creates a won game
    
    # Should raise GameOverError before checking bounds or occupancy
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game and make a move to get to IN_PROGRESS
    game2 = CaroGame()
    game2.move(7, 7)
    
    # Should raise InvalidMoveError for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game2.move(15, 7)  # Out of bounds
    
    # Should raise InvalidMoveError for occupied cell
    with pytest.raises(InvalidMoveError):
        game2.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves - no win expected
    moves = [
        (7, 5), (8, 5), (7, 6), (8, 6), (7, 7),
        (8, 7), (7, 8), (8, 8)
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should create a horizontal win for X
    game.move(7, 9)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    history = game.history()
    assert len(history) == 9
    assert all(move.player == Player.X for move in history[:5])  # First 5 moves by X
    assert all(move.player == Player.O for move in history[5:])  # Next 4 moves by O


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = run_demo()  # Create a won game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    assert all(all(cell is None for cell in row) for row in board_state)
    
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


def test_game_over_error_on_post_game_moves() -> None:
    """Test that GameOverError is properly raised after game ends."""
    game = run_demo()  # Creates a won game
    
    # Attempting any move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset and test again
    game.reset()
    game.move(7, 7)  # Make one valid move
    game.move(7, 8)  # Make another valid move
    
    # Now make a move that results in a draw
    draw_moves = [
        (6, 7), (6, 8), (6, 9), (6, 10), (6, 11),
        (6, 12), (6, 13), (6, 14), (5, 7), (5, 8),
        (5, 9), (5, 10), (5, 11), (5, 12), (5, 13),
        (5, 14), (4, 7), (4, 8), (4, 9), (4, 10),
        (4, 11), (4, 12), (4, 13), (4, 14), (3, 7),
        (3, 8), (3, 9), (3, 10), (3, 11), (3, 12),
        (3, 13), (3, 14), (2, 7), (2, 8), (2, 9),
        (2, 10), (2, 11), (2, 12), (2, 13), (2, 14),
        (1, 7), (1, 8), (1, 9), (1, 10), (1, 11),
        (1, 12), (1, 13), (1, 14), (0, 7), (0, 8),
        (0, 9), (0, 10), (0, 11), (0, 12), (0, 13),
        (0, 14), (7, 6), (7, 5), (8, 6), (8, 7),
        (8, 8), (8, 9), (8, 10), (8, 11), (8, 12),
        (8, 13), (8, 14), (9, 7), (9, 8), (9, 9),
        (9, 10), (9, 11), (9, 12), (9, 13), (9, 14),
        (10, 7), (10, 8), (10, 9), (10, 10), (10, 11),
        (10, 12), (10, 13), (10, 14), (11, 7), (11, 8),
        (11, 9), (11, 10), (11, 11), (11, 12), (11, 13),
        (11, 14), (12, 7), (12, 8), (12, 9), (12, 10),
        (12, 11), (12, 12), (12, 13), (12, 14), (13, 7),
        (13, 8), (13, 9), (13, 10), (13, 11), (13, 12),
        (13, 13), (13, 14), (14, 7), (14, 8), (14, 9),
        (14, 10), (14, 11), (14, 12), (14, 13), (14, 14)
    ]
    
    for row, col in draw_moves:
        try:
            game.move(row, col)
        except GameOverError:
            break
    
    # At some point, the board should be full and status should be DRAW
    assert game.status() == Status.DRAW
    with pytest.raises(GameOverError):
        game.move(0, 0)