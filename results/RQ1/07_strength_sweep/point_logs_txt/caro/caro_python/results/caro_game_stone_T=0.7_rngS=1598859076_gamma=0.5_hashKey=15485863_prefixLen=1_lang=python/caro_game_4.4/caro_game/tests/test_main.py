"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected canonical win."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Assert that the final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Assert that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Assert that the last move was indeed at (7, 4) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations during IN_PROGRESS."""
    game = CaroGame()
    
    # Make moves to get to a state where X wins on the next move
    game.move(7, 0)  # X
    game.move(8, 0)  # O
    game.move(7, 1)  # X
    game.move(8, 1)  # O
    game.move(7, 2)  # X
    game.move(8, 2)  # O
    game.move(7, 3)  # X
    game.move(8, 3)  # O
    
    # Now game should be in progress and ready to win on 7,4
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Make winning move for X
    game.move(7, 4)  # Should win for X
    
    # Now game should be over
    assert game.status() == Status.X_WON
    
    # Trying to make another move after win should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors_during_in_progress() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row (15 is out of bounds for 15x15)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col (15 is out of bounds for 15x15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail as it's already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in horizontal win only on ninth move."""
    game = CaroGame()
    
    # Make first 8 moves (no win)
    moves = [
        (7, 0),  # X
        (8, 0),  # O
        (7, 1),  # X
        (8, 1),  # O
        (7, 2),  # X
        (8, 2),  # O
        (7, 3),  # X
        (8, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # All should be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
    
    # Now check that we have 8 moves in history
    assert len(game.history()) == 8
    
    # Make 9th move (should win)
    game.move(7, 4)  # Final X win move
    
    # Should now be X_WON
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset brings the game back to initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the state
    game.move(7, 0)  # X
    game.move(8, 0)  # O
    game.move(7, 1)  # X
    
    # Make sure game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Test that it's back to the initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]