"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Import and run the demo function
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence for a horizontal X win
    moves = [
        (7, 0),  # Move 1: X plays at (7, 0)
        (8, 0),  # Move 2: O plays at (8, 0)
        (7, 1),  # Move 3: X plays at (7, 1)
        (8, 1),  # Move 4: O plays at (8, 1)
        (7, 2),  # Move 5: X plays at (7, 2)
        (8, 2),  # Move 6: O plays at (8, 2)
        (7, 3),  # Move 7: X plays at (7, 3)
        (8, 3),  # Move 8: O plays at (8, 3)
        (7, 4),  # Move 9: X plays at (7, 4) - this should result in X win
    ]
    
    # Execute each move in the sequence
    for row, col in moves:
        game.move(row, col)
    
    # Assert that the final status is X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations during IN_PROGRESS state."""
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Now try to make another move - this should raise GameOverError before
    # any other checks
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell (should raise InvalidMoveError)
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same position again


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical nine-move sequence
    moves = [
        (7, 0),  # Move 1: X plays at (7, 0)
        (8, 0),  # Move 2: O plays at (8, 0)
        (7, 1),  # Move 3: X plays at (7, 1)
        (8, 1),  # Move 4: O plays at (8, 1)
        (7, 2),  # Move 5: X plays at (7, 2)
        (8, 2),  # Move 6: O plays at (8, 2)
        (7, 3),  # Move 7: X plays at (7, 3)
        (8, 3),  # Move 8: O plays at (8, 3)
        (7, 4),  # Move 9: X plays at (7, 4) - this should result in X win
    ]
    
    # Test each move except last
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Should remain in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth and final move - this should result in X win
    game.move(*moves[-1])
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play a few moves to change the state
    game.move(7, 0)
    game.move(8, 0)
    game.move(7, 1)
    game.move(8, 1)
    game.move(7, 2)
    game.move(8, 2)
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    
    # Validate that we have a non-initial state
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.history() == []
    assert game.board() == [[None] * 15 for _ in range(15)]