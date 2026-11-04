"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and produces expected result."""
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify that the last move was indeed the winning one
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # Creates a game that has ended with X_WON
    
    # Attempting a move after game over should immediately raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row coordinate
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column coordinate
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column
    
    # Test move on occupied cell (should raise InvalidMoveError)
    game.move(7, 7)  # Make first move successfully
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to play again on same spot


def test_canonical_nine_move_horizontal_win() -> None:
    """Verify the canonical nine-move sequence results in X win only on the ninth move."""
    game = CaroGame()
    
    # Define the canonical moves (same as in Main.py)
    moves: List[tuple[int, int]] = [
        (7, 7),  # Move 1: X plays at center
        (7, 6),  # Move 2: O plays adjacent to center
        (7, 8),  # Move 3: X plays adjacent to center
        (7, 5),  # Move 4: O plays adjacent to center
        (7, 9),  # Move 5: X plays adjacent to center
        (7, 4),  # Move 6: O plays adjacent to center
        (7, 10), # Move 7: X plays adjacent to center
        (7, 3),  # Move 8: O plays adjacent to center
        (7, 11)  # Move 9: X plays adjacent to center (winning move)
    ]
    
    # Play each move in sequence
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # All moves before the ninth should keep the game in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # The ninth and final move should result in X win
        else:
            assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to pristine initial state."""
    game = run_demo()  # End the canonical game to get it in non-initial state
    
    # Reset the game to initial state
    game.reset()
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be restored to first player (Player.X)
    assert game.current_player() == Player.X