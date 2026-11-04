"""Automated tests verifying the Caro game implementation and runtime behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 3)  # X first
    game.move(7, 4)  # O second
    game.move(7, 2)  # X third
    game.move(7, 5)  # O fourth
    game.move(7, 1)  # X fifth
    game.move(7, 6)  # O sixth
    game.move(7, 0)  # X seventh
    game.move(7, 7)  # O eighth
    game.move(7, 8)  # X ninth - wins
    
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Attempting to move should now raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is appropriately raised."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move to occupied cell
    game.move(7, 7)  # X first
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence of moves leading to horizontal win
    moves = [
        (7, 3),  # X first
        (7, 4),  # O second
        (7, 2),  # X third
        (7, 5),  # O fourth
        (7, 1),  # X fifth
        (7, 6),  # O sixth
        (7, 0),  # X seventh
        (7, 7),  # O eighth
        (7, 8),  # X ninth - wins horizontally
    ]
    
    # Check game state before moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Play through each move
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify we're still in progress except on ninth move
        expected_status = Status.X_WON if i == 8 else Status.IN_PROGRESS
        assert game.status() == expected_status
        
        # Verify move was recorded
        history_length = i + 1
        assert len(game.history()) == history_length
    
    # After nine moves, game should be won by X
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    game.move(7, 3)  # X first
    game.move(7, 4)  # O second
    game.move(7, 2)  # X third
    game.move(7, 5)  # O fourth
    game.move(7, 1)  # X fifth
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    
    # Reset game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Board should be completely empty
    board_snapshot = game.board()
    assert all(cell is None for row in board_snapshot for cell in row)