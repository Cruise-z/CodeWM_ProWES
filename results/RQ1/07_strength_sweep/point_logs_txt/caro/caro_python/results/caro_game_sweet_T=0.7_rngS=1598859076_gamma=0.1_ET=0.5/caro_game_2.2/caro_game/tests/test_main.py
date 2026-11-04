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
    game = CaroGame()
    
    # Make moves to reach a win condition
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(2, 0)  # O
    game.move(0, 2)  # X
    game.move(3, 0)  # O
    game.move(0, 3)  # X
    game.move(4, 0)  # O
    game.move(0, 4)  # X - win for X
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Should fail - already occupied
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win on the ninth move."""
    # Start with a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Execute the first 8 moves - no win expected
    game.move(0, 0)  # X
    game.move(1, 0)  # O
    game.move(0, 1)  # X
    game.move(2, 0)  # O
    game.move(0, 2)  # X
    game.move(3, 0)  # O
    game.move(0, 3)  # X
    game.move(4, 0)  # O
    
    # Verify no win after 8 moves
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    
    # Make the 9th move - should result in a win for X
    game.move(0, 4)  # X - Horizontal win for X
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.history()[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    game.move(2, 2)  # X
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None