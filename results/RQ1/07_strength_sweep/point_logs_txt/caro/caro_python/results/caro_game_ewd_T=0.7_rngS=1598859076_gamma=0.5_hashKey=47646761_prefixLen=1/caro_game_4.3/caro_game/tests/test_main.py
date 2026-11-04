"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py runtime wiring executes correctly and produces expected outcome."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence_gameover_error():
    """Test that GameOverError is raised before any other validation when game is over."""
    game = CaroGame()
    
    # Complete a game with a win
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9),
        (7, 5)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify game has ended
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds or occupied cells on IN_PROGRESS games."""
    game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)

    # Occupy a cell first
    game.move(0, 0)
    
    # Trying to occupy the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to an immediate X win on the ninth move."""
    game = CaroGame()
    
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9),
        (7, 5)
    ]
    
    # Execute first eight moves, verify no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        # Verify history grows appropriately
        assert len(game.history()) == i + 1
    
    # Execute ninth (last) move that results in a horizontal win for X
    game.move(7, 5)  # This should create five in a horizontal line for X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores clean initial state including board, history, winner, status, and current player."""
    game = CaroGame()
    
    # Perform some moves to populate the game
    moves_to_win = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9),
        (7, 5)
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # Verify we've completed a game with a winner
    assert game.status() == Status.X_WON
    
    original_board_state = game.board()
    
    # Reset the game
    game.reset()
    
    # After reset, game should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    # Current player should be first player again (X)
    assert game.current_player() == Player.X
    # Winner should be cleared
    assert game.winner() is None
    # History should be empty
    assert len(game.history()) == 0
    
    # Board should be empty
    expected_empty_board = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == expected_empty_board
    
    # Verify that a subsequent move is accepted after reset
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.board()[0][0] is Player.X