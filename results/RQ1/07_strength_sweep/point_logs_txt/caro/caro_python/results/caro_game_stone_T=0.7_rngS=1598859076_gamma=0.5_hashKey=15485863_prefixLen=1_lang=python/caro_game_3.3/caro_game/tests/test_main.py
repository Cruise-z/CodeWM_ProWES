"""Automated tests for the Caro game runtime and core behavior."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    game = run_demo()
    assert game.status() == Status.X_WON
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    # Verify final player and winner
    assert game.current_player() == Player.O  # Should be O's turn, but game ended
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This creates a won game

    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Creating a fresh game and making an out-of-bounds move should raise InvalidMoveError
    fresh_game = CaroGame()
    with pytest.raises(InvalidMoveError):
        fresh_game.move(-1, 0)  # Out of bounds row

    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 15)  # Out of bounds col

    # Make a valid move then try to play on occupied cell
    fresh_game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        fresh_game.move(0, 0)  # Occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win on ninth move."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves for horizontal win sequence (as in main)
    sequence: List[tuple[int, int]] = [
        (7, 0),  # X move
        (6, 0),  # O move
        (7, 1),  # X move
        (6, 1),  # O move
        (7, 2),  # X move
        (6, 2),  # O move
        (7, 3),  # X move
        (6, 3),  # O move
        (7, 7),  # X move - this should result in a win for X
    ]
    
    # Play all moves but track status
    for i, (row, col) in enumerate(sequence):
        game.move(row, col)
        # Should not win until the last move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:  # On 9th move
            assert game.status() == Status.X_WON

    # Final verification
    assert game.winner() == Player.X
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.history()[-1].player == Player.X
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 7


def test_reset_behavior() -> None:
    """Test that reset brings the game back to initial clean state."""
    # Run canonical demo to get a game in terminal state
    game = run_demo()

    # Reset the game
    game.reset()

    # Assert that reset brings the game back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]