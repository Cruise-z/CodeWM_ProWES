"""Automated tests for the Caro game implementation.

This file contains protocol-level tests verifying:
- Runtime wiring and demo execution
- Core game logic including validation precedence
- Canonical nine-move horizontal win scenario
- Reset behavior and error handling
"""

import pytest
from typing import Final

# Import modules as specified in the protocol
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo() -> None:
    """Test that the runtime bootstrap works correctly and produces expected outcome."""
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was by Player.X
    last_move: Final[Move] = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game: Final[CaroGame] = run_demo()  # Creates a won game
    
    # Should raise GameOverError before checking bounds or occupancy
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # The game should remain in X_WON status
    assert game.status() == Status.X_WON


def test_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # These are out of bounds for a 15x15 board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Too large row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Too large column
    
    # The game should remain in progress
    assert game.status() == Status.IN_PROGRESS


def test_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell on IN_PROGRESS game."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Try to occupy the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # The game should remain in progress
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in horizontal X win on ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Sequence of moves leading to horizontal win for X
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X
        (7, 3),  # Move 8: O
        (7, 11), # Move 9: X - Wins!
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Should remain in progress after first 8 moves
        assert game.status() == Status.IN_PROGRESS
        # History should reflect 8 moves
        assert len(game.history()) == i + 1
    
    # Make 9th move - this should result in X win
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game: Final[CaroGame] = run_demo()  # Create a won game
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board: Final[list[list[Player | None]]] = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Should have no winner
    assert game.winner() is None
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    
    # The game should be suitable for another round
    assert game.status() == Status.IN_PROGRESS