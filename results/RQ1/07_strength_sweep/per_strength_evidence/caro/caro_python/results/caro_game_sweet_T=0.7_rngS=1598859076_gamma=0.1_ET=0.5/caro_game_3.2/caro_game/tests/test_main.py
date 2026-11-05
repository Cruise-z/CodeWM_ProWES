"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should end in X_WON
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a new game and make a few moves
    new_game = CaroGame()
    new_game.move(0, 0)  # Valid move
    new_game.move(1, 1)  # Valid move
    
    # Now try an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)  # Out of bounds
    
    # Try a move on an occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start a fresh game for this test
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - This should win
    ]
    
    # Play the first 8 moves, expecting no win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        # After 8 moves, the game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move which should win
    game.move(7, 8)  # X wins here
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify final history has 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Run the canonical demo
    original_game = run_demo()
    
    # Reset the game
    original_game.reset()
    
    # After reset, the board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(original_game.history()) == 0
    
    # Winner should be None
    assert original_game.winner() is None
    
    # Status should be IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player (X)
    assert original_game.current_player() == Player.X
    
    # The game should behave as a fresh start
    # Try making a move, which should succeed
    original_game.move(0, 0)
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 1