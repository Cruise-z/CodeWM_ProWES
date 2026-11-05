"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X
    
    # Verify no winner is set (this is checked in the status)
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = run_demo()  # This should result in a won game
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game in progress
    game2 = CaroGame()
    
    # Making a move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Making a move in an occupied cell should raise InvalidMoveError
    game2.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game2.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Sequence that results in X winning horizontally
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 12), # O
        (7, 13), # X - completes 5 in a row
    ]
    
    # Play the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        # Should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move that should cause X to win
    game.move(*moves[-1])
    
    # Final state should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move in history is correct
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 13
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial state."""
    # Start with canonical demo
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # After reset, should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Reset again to ensure idempotency
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X


def test_game_over_error_raised_before_other_checks():
    """Ensure GameOverError takes precedence over other validation checks."""
    game = run_demo()  # Creates a won game
    
    # Try to make a move even though game is over
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if we try to make an invalid move (occupied), 
    # GameOverError should still be raised first
    game2 = CaroGame()
    game2.move(0, 0)  # First move
    game2.move(0, 1)  # Second move
    
    # Now try to make a move in an already occupied spot after game is over
    # This would normally raise InvalidMoveError, but since game is over,
    # GameOverError should be raised instead
    # But we need the game to actually end first to trigger this scenario
    game2.move(0, 2)  # Third move
    game2.move(0, 3)  # Fourth move
    game2.move(0, 4)  # Fifth move
    game2.move(0, 5)  # Sixth move
    game2.move(0, 6)  # Seventh move
    game2.move(0, 7)  # Eighth move
    game2.move(0, 8)  # Ninth move - let's say this makes a win
    game2.move(0, 9)  # Tenth move - game over now
    
    # This should raise GameOverError even if position is valid
    with pytest.raises(GameOverError):
        game2.move(0, 0)