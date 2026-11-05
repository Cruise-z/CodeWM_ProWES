"""Automated tests for the Caro game main functionality and core logic."""

import pytest
from typing import List

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime boots up correctly and produces expected horizontal win."""
    # Import and run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify that the last move was indeed the winning one (placed at (7,4))
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is ended.""" 
    game = run_demo()  # Creates finished game with X_WIN
    
    # Should raise GameOverError before even checking bounds or occupancy
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors_during_game() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative col
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound col

    # Test move on already occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Same cell again


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence produces a win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Define canonical moves leading to horizontal win on ninth
    canonical_moves: List[tuple[int, int]] = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3)
    ]
    
    # Play first 8 moves, expecting no win
    for i, (row, col) in enumerate(canonical_moves):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS, f"Status changed early on move {i+1}"

    # Play ninth move, expecting X win
    game.move(7, 4)
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset brings the game back to pristine initial state.""" 
    game = run_demo()  # Create a game and let it finish
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[0])):
            assert board_snapshot[row][col] is None

    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None

    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # The game should be playable again
    game.move(7, 7)  # Should work fine
    assert game.status() == Status.IN_PROGRESS