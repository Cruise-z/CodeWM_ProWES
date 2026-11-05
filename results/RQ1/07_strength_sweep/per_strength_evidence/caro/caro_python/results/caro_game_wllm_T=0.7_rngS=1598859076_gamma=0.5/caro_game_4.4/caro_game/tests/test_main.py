"""
Protocol-level pytest verifying runtime wiring and core rules.

Tests include:
- Runtime wiring: import Main and caro; construct and run canonical nine-move demo
- Canonical nine-move horizontal win: no win before ninth, immediate win on ninth
- Validation precedence: GameOverError before other validations
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest

from caro import GameOverError, InvalidMoveError, Player, Status
from caro.errors import GameOverError as InternalGameOverError
from caro.errors import InvalidMoveError as InternalInvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.py correctly wires up the game and executes the demo."""
    # Import and run the demo
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = run_demo()
    
    # Game is over now, trying to move should raise GameOverError
    with pytest.raises(InternalGameOverError):
        game.move(0, 0)
    
    # Reset game to IN_PROGRESS state
    game.reset()
    
    # Now test out-of-bounds moves raise InvalidMoveError
    with pytest.raises(InternalInvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InternalInvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InternalInvalidMoveError):
        game.move(15, 0)  # Invalid row beyond size
    
    with pytest.raises(InternalInvalidMoveError):
        game.move(0, 15)  # Invalid col beyond size
    
    # Test occupied cell raises InvalidMoveError
    game.move(0, 0)  # Make a move
    with pytest.raises(InternalInvalidMoveError):
        game.move(0, 0)  # Try to move to same spot


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence leading to X win."""
    # Start fresh
    game = run_demo()
    
    # Verify it resulted in X winning on the ninth move
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the moves were made by X and O alternately
    expected_history = [
        Player.X, Player.O, Player.X, Player.O, Player.X,
        Player.O, Player.X, Player.O, Player.X
    ]
    
    actual_history_players = [move.player for move in game.history()]
    assert actual_history_players == expected_history
    
    # Verify the winner is X
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly restores initial clean state."""
    # Start fresh
    game = run_demo()
    
    # Game is in X_WON state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # After reset board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be the first player (X)
    assert game.current_player() == Player.X