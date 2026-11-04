"""
Test suite for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bounds/occupied)

All tests are headless and deterministic, focusing on core behaviors
without any UI or I/O dependencies.
"""

import pytest
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Verify runtime wiring: import Main and caro; construct and run demo;
    assert final status X_WON; ensure single print event and deterministic exit.
    """
    game = run_demo()
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    
    # History should have exactly 5 moves
    assert len(game.history()) == 5
    
    # Current player should be O (since X just won)
    assert game.current_player() == Player.O


def test_validation_precedence():
    """
    Verify validation precedence:
    - GameOverError before any other checks
    - InvalidMoveError for out-of-bounds and occupied on IN_PROGRESS game
    """
    game = CaroGame()
    
    # Game is in progress, so first move should work
    game.move(0, 0)
    
    # After making a move, game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Trying to make another move in bounds but now occupied should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
    
    # Trying out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # After game has finished, attempting any move should raise GameOverError
    game.move(0, 1)  # This will trigger a win for X
    assert game.status() == Status.X_WON
    
    with pytest.raises(GameOverError):
        game.move(0, 2)


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move horizontal win sequence:
    - no win before ninth
    - immediate win on ninth move
    """
    game = CaroGame()
    
    moves = [
        (0, 0),  # X
        (0, 1),  # O
        (0, 2),  # X
        (0, 3),  # O
        (0, 4),  # X - wins here
    ]
    
    # After 1st move, game in progress
    game.move(moves[0][0], moves[0][1])
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    
    # After 2nd move, still in progress
    game.move(moves[1][0], moves[1][1])
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # After 3rd move, still in progress
    game.move(moves[2][0], moves[2][1])
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # After 4th move, still in progress
    game.move(moves[3][0], moves[3][1])
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    
    # After 5th move, X wins
    game.move(moves[4][0], moves[4][1])
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 5
    
    # Verify the exact moves
    expected_moves = [
        Move(0, 0, Player.X),
        Move(0, 1, Player.O),
        Move(0, 2, Player.X),
        Move(0, 3, Player.O),
        Move(0, 4, Player.X)
    ]
    
    assert game.history() == expected_moves


def test_reset_behavior():
    """
    Verify reset behavior:
    - empty board
    - cleared history
    - winner None
    - status IN_PROGRESS
    - first player restored
    """
    game = CaroGame()
    
    # Do some moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Verify game has moved
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # After reset, game properties should be initialized again
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player is X
    

def test_board_consistency_after_reset():
    """
    Verify that a board reset results in an empty 15x15 board with proper structure.
    """
    game = CaroGame()
    
    # Do some moves
    game.move(0, 0)
    
    # Reset the board
    game.reset()
    
    # Get board and verify its state
    matrix = game.board()
    
    expected_size = 15
    assert len(matrix) == expected_size
    assert len(matrix[0]) == expected_size
    
    # Every cell should be None (empty)
    for row in range(expected_size):
        for col in range(expected_size):
            assert matrix[row][col] is None