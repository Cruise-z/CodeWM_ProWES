"""
Test suite for the Caro (Gomoku) game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration to initial state
- Error path coverage for InvalidMoveError scenarios
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py runtime wiring produces expected canonical result."""
    final_game = run_demo()
    
    # Verify game ended with X win after nine moves
    assert final_game.status() == Status.X_WON
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # O's turn should have been next but game ended
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """
    Test validation precedence:
    1. GameOverError raised before any other checks when status != IN_PROGRESS
    2. InvalidMoveError raised for out-of-bounds or occupied cell on IN_PROGRESS game
    """
    game = CaroGame()
    
    # Fill the board to make it full and trigger DRAW
    moves_to_fill_board = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3), (1, 4),
        (2, 0), (2, 1), (2, 2), (2, 3), (2, 4),
        (3, 0), (3, 1), (3, 2), (3, 3), (3, 4),
        (4, 0), (4, 1), (4, 2), (4, 3), (4, 4),
    ]
    
    for row, col in moves_to_fill_board:
        game.move(row, col)
    
    # Game should be in DRAW state now
    assert game.status() == Status.DRAW

    # Trying to make another move should raise GameOverError (not InvalidMoveError)
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 5)
    
    assert "Cannot make a move in a completed game" in str(excinfo.value)


def test_canonical_nine_move_horizontal_win():
    """
    Test canonical nine-move sequence that results in X win.
    Verify win condition only kicks in on the ninth (last) move.
    """
    game = CaroGame()
    
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10)  # X move 5 - completes the win
    ]
    
    # Verify game remains IN_PROGRESS until the 9th move
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Apply the 9th move that creates win
    game.move(7, 10)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

    
def test_reset_behavior():
    """
    Test reset restores clean state:
    - Clear board (all cells None)
    - Clear history
    - Set status to IN_PROGRESS
    - Set current player to starting player
    - Set winner to None
    """
    game = CaroGame()
    
    moves = [
        (0, 0), (0, 1), (0, 2),
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    game.reset()
    
    # Board should be empty
    initial_board = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == initial_board
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Game should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X


def test_invalid_move_scenarios_during_game():
    """
    Test various InvalidMoveError conditions occur during IN_PROGRESS games:
    - Moving out of board bounds
    - Moving to occupied cell
    """
    game = CaroGame()
    
    # Place an initial move to make the board non-empty
    game.move(0, 0)
    
    # Out-of-bound move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of range

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of range

    # Occupy an empty cell
    game.move(0, 1)
    
    # Trying to occupy already filled spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError) as excinfo:
        game.move(0, 1)
    
    assert "already occupied" in str(excinfo.value)