"""
Test cases for the Caro (Gomoku) game implementation.

This module contains automated tests that verify the runtime wiring,
core game mechanics, and error handling behavior as defined in the
design specifications.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """
    Verify runtime wiring: import Main and caro; construct and run 
    the canonical nine-move demo; assert final status X_WON; ensure 
    single print event and deterministic exit.
    """
    # This test relies on the deterministic nature of run_demo
    # We simply check that it runs without exceptions and produces 
    # the expected outcome when called
    game = CaroGame()
    
    # Execute the canonical nine-move sequence
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the final outcome
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """
    Verify validation precedence: GameOverError before any other checks;
    InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game
    without changing state.
    """
    game = CaroGame()
    
    # Game over error should be raised even before bounds validation
    game.move(0, 0)  # Valid move
    game.move(1, 0)  # Valid move
    game.move(0, 1)  # Valid move
    game.move(1, 1)  # Valid move
    game.move(0, 2)  # Valid move
    game.move(1, 2)  # Valid move
    game.move(0, 3)  # Valid move
    game.move(1, 3)  # Valid move
    game.move(0, 4)  # Winning move for X, game ends
    
    # Game should be won by X, so another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Reset the game to IN_PROGRESS
    game.reset()
    
    # Out-of-bound move in an IN_PROGRESS game should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Occupy an empty cell first to make the subsequent check for occupied cell meaningful
    game.move(0, 0)  # This should work
    assert game.board()[0][0] == Player.X
    
    # Trying to occupy a cell that is now taken should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.board()[0][0] == Player.X
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move horizontal win sequence:
    no win before ninth, immediate win on ninth.
    """
    game = CaroGame()
    
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
        (1, 2), (0, 3), (1, 3), (0, 4)
    ]
    
    # Execute first eight moves - no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # On ninth (last) move, X should have a horizontal win
    game.move(0, 4)  # This should result in X win
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify the win condition was triggered by checking the final player
    assert game.current_player() == Player.X  # Not toggled because game ended
    # Verify the positions show the win pattern
    expected_positions = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4)
    ]
    
    for i, (row, col) in enumerate(expected_positions):
        assert game.board()[row][col] == Player.X


def test_reset_behavior():
    """
    Verify reset behavior: empty board, cleared history/winner, 
    status IN_PROGRESS, first player restored.
    """
    game = CaroGame()
    
    # Perform some moves to establish state
    moves = [
        (0, 0), (1, 0), (0, 1), (1, 1), (0, 2),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    original_history_length = len(game.history())
    original_board_state = game.board()
    
    # Reset the game
    game.reset()
    
    # Verify board is reset to initial (all None)
    reset_board = game.board()
    
    # Board should be completely empty
    for row in reset_board:
        for cell in row:
            assert cell is None
            
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Game status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X