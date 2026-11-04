"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state for X
    moves = [(7, 6), (7, 5), (7, 7), (7, 4), (7, 8), (7, 3), (7, 9), (7, 2), (7, 10)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X won)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even invalid moves after game over should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(100, 100)  # Out of bounds
    
    with pytest.raises(GameOverError):
        game.move(7, 10)  # Already occupied by X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Test moves 1-8: No win expected
    moves_1_to_8 = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
    ]
    
    for i, (row, col) in enumerate(moves_1_to_8):
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
    
    # Move 9: Should result in X win
    game.move(7, 10)  # X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    moves = [(7, 6), (7, 5), (7, 7)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn after 3 moves
    
    # Reset the game
    game.reset()
    
    # Verify reset restores clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell
    
    # Ensure game state remains unchanged after invalid move
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Current player should be O