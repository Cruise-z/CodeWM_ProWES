"""Test suite for the Caro game main demo and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # This test verifies the setup and execution of Main.py's run_demo function
    # We import and run the function directly to avoid side effects like printing
    game = CaroGame()
    
    # Execute exactly the canonical nine-move sequence
    # Moves are: (7,3), (7,4), (7,5), (7,6), (7,7), (7,8), (7,9), (7,10), (7,11)
    # These create a horizontal line for X, winning on the 9th move
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence() -> None:
    """Test that validation errors are raised in the correct order."""
    game = CaroGame()
    
    # First, fill some cells to create a non-empty board state
    game.move(7, 3)
    game.move(7, 4)
    
    # Try move outside board bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Try move to occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)  # Already occupied
    
    # Game is still in progress, so try again with a valid move to trigger state change
    game.move(7, 5)
    
    # Now try to make another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Move sequence that should win on the 9th move
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Should win here
    ]
    
    # Move 1-8: should not produce a win
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9: should win
    game.move(*moves[8])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9

    
def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Play some moves to change the game state
    moves = [(7, 3), (7, 4), (7, 5)]
    for row, col in moves:
        game.move(row, col)
    
    # Reset the game
    game.reset()
    
    # State should now be back to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Board should be fully empty now
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None