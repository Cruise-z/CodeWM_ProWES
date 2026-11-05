"""Automated tests for the Caro game main functionality and core logic."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected canonical win."""
    # Import and run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before any other validations on finished games."""
    game: Final[CaroGame] = run_demo()  # Creates a game with X_WIN status
    
    # Attempting a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS games."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves on IN_PROGRESS games.""" 
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make first move successfully
    game.move(7, 7)
    
    # Attempting to move to same spot should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move sequence creates a horizontal win only on ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define canonical move sequence for a horizontal win
    sequence: Final[list[tuple[int, int]]] = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3)
    ]
    
    # Make first 8 moves, checking game remains in progress
    for i, (row, col) in enumerate(sequence):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        # Should not have won yet
        assert game.winner() is None
        
    # Make 9th move to complete the line of 5
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior_restores_clean_initial_state() -> None:
    """Test that reset brings the game back to pristine starting state.""" 
    game: Final[CaroGame] = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[0])):
            assert board_snapshot[row][col] is None
    
    # History should be cleared
    assert game.history() == []
    
    # Current player should be first player
    assert game.current_player() == Player.X
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None