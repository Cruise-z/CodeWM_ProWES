"""Automated tests for the Caro game main module and core functionality."""

import pytest
from typing import Final
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 4
    
    # Verify current player is still X (since game is over)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correct."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make a valid move
    game.move(7, 0)
    
    # Try to move after game is over (should raise GameOverError)
    with pytest.raises(GameOverError):
        game.move(7, 1)
    
    # Create new game and test InvalidMoveError for out-of-bounds
    game2: Final[CaroGame] = CaroGame(first_player=Player.X)
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Test InvalidMoveError for occupied cell
    game3: Final[CaroGame] = CaroGame(first_player=Player.X)
    game3.move(7, 0)
    with pytest.raises(InvalidMoveError):
        game3.move(7, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make first 8 moves, checking no win
    moves = [
        (7, 0), (6, 0),
        (7, 1), (6, 1),
        (7, 2), (6, 2),
        (7, 3), (6, 3)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Should not have won yet
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move that causes win
    game.move(7, 4)
    
    # Should now be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset behavior works correctly."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    
    # Save initial state
    initial_board = game.board()
    initial_history = game.history()
    initial_status = game.status()
    initial_winner = game.winner()
    initial_current_player = game.current_player()
    
    # Reset the game
    game.reset()
    
    # Check that board is reset to empty
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that status is reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is reset to first player
    assert game.current_player() == Player.X
    
    # Check that first player is still the same
    assert game._first_player == Player.X  # Accessing private member for test
    
    # Verify that reset doesn't affect the original game object state
    assert initial_board is not None
    assert initial_history is not None
    assert initial_status == Status.IN_PROGRESS
    assert initial_winner is None
    assert initial_current_player == Player.X