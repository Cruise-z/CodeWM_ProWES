"""Automated tests for the Caro game main module and core functionality."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly."""
    # Import and run the demo
    final_game: Final[CaroGame] = run_demo()
    
    # Assert that the final status is X_WON
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that validation precedence is respected."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make a valid move
    game.move(7, 0)
    
    # Try to make another move while the game is in progress (should succeed)
    game.move(8, 0)
    
    # Make enough moves to win
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # This should result in X winning
    
    # Now try to make a move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Test that we still have a winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game: Final[CaroGame] = run_demo()
    
    # The game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # The winner should be Player.X
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # The final move in the history should be at (7, 4) by Player.X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset behavior correctly restores the initial state.""" 
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)  # Should win
    
    # Assert that we have a winner and it's not in progress
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Reset the game
    game.reset()
    
    # After reset:
    # - Game status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # - Winner should be None
    assert game.winner() is None
    
    # - History should be cleared
    assert len(game.history()) == 0
    
    # - Current player should be the first player
    assert game.current_player() == Player.X
    
    # - Board should be completely empty
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[row])):
            assert board_snapshot[row][col] is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for various scenarios."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)
    
    # Test move on occupied cell
    game.move(7, 0)
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Already occupied