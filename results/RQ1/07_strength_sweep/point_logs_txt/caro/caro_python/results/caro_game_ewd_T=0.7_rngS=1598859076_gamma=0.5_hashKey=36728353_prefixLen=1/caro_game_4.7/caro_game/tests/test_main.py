"""Protocol-level pytest verifying runtime wiring and core rules.

This module contains automated tests covering:
- Runtime wiring via Main.run_demo() returns a terminal game with X win
- Validation precedence: GameOverError before any other checks
- Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
- Error paths including InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the demo runs correctly and ends with X win after nine moves."""
    game = run_demo()
    
    # Verify final state matches expectation for canonical nine-move demo
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify exactly nine moves were recorded
    history = game.history()
    assert len(history) == 9
    expected_moves = [
        Move(7, 6, Player.X),
        Move(6, 6, Player.O),
        Move(7, 7, Player.X),
        Move(6, 7, Player.O),
        Move(7, 8, Player.X),
        Move(6, 8, Player.O),
        Move(7, 9, Player.X),
        Move(6, 9, Player.O),
        Move(7, 10, Player.X),
    ]
    assert history == expected_moves


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised immediately when attempting to move after game ended."""
    game = run_demo()
    
    # Game should be in X_WON state now; trying to make a move should fail
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # State should remain unchanged (still won by X)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence_invalid_move_errors() -> None:
    """Test InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game."""
    # Start a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Test moving out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test moving on an occupied space
    game.move(7, 7)  # First legal move
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win_on_ninth() -> None:
    """Test the sequence leads to no win after eight moves and immediate win on ninth."""
    game = CaroGame(first_player=Player.X)
    
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), (7, 8),
        (6, 8), (7, 9), (6, 9), (7, 10)
    ]
    
    # After first 8 moves
    for i in range(8):
        game.move(moves[i][0], moves[i][1])
        
        # Game should remain IN_PROGRESS after eight moves
        assert game.status() == Status.IN_PROGRESS
    
    # Ninth move triggers win for X
    game.move(moves[8][0], moves[8][1])

    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    # Run a few moves
    game = run_demo()
    
    # Reset should clear board and state
    game.reset()
    
    # Verify basic properties match initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify the board is completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify the history has been cleared
    assert len(game.history()) == 0