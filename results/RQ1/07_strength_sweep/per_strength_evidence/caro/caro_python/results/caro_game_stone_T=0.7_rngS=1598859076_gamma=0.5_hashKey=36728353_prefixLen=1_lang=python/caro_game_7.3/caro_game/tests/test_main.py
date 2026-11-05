"""Tests for the Caro game demo and core functionality.

Verifies that the demo behaves as expected and tests core game logic
through direct imports and assertions.
"""
import sys
from typing import Any, cast

# Test importing the required modules
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test the demo runtime wiring: import, construct, and run."""
    # Verify we can import everything correctly
    assert CaroGame is not None
    assert Player is not None
    assert Status is not None
    assert InvalidMoveError is not None
    assert GameOverError is not None

    # Run the demo and verify the outcome
    result = run_demo()
    assert result is None  # run_demo doesn't return anything


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win behavior."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the fixed nine-move sequence
    moves = [
        (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 5), (7, 4),
        (7, 3), (7, 2), (7, 1)
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify status before last move
        if i < 8:  # Not the last move
            assert game.status() == Status.IN_PROGRESS
        else:  # Last move triggers win
            assert game.status() == Status.X_WON

    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation takes priority: GameOverError before other checks."""
    game = CaroGame(first_player=Player.X)
    
    # First, win the game
    moves = [
        (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 5), (7, 4),
        (7, 3), (7, 2), (7, 1)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Attempting another move after win should raise GameOverError
    try:
        game.move(0, 0)
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected

    # Reset and try invalid bounds
    game.reset()  
    try:
        game.move(-1, 0)  # Out of bounds
        assert False, "Should have raised InvalidMoveError"
    except InvalidMoveError:
        pass  # Expected

    try:
        game.move(0, 0)  # First move is valid
        game.move(0, 0)  # Second move on same spot
        assert False, "Should have raised InvalidMoveError"    
    except InvalidMoveError:
        pass  # Expected

def test_reset_behavior() -> None:
    """Test the reset method properly resets game to initial state."""
    original_game = CaroGame(first_player=Player.O)
    
    moves = [
        (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 5), (7, 4),
        (7, 3), (7, 2), (7, 1)
    ]
    
    for row, col in moves:
        original_game.move(row, col)
    
    initial_status = Status.IN_PROGRESS
    initial_player = Player.O
    initial_history_length = 0
    initial_winner = None
    
    original_game.reset()

    board = cast('list[list[any], ...]', original_game.board())  # Type casting to suppress IDE warnings
    history = cast('list[any]', original_game.history())  # Type casting to suppress IDE warnings
    
    for row in board:
        for cell in row:
            assert cell is None  # All should be empty
            
    assert original_game.status() ==initial_status
    assert original_game.current_player() ==initial_player
    assert len(history) ==initial_history_length
    assert original_game.winner() ==initial_winner