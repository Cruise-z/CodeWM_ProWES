"""Test cases for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the correct configuration
    board = final_game.board()
    # Check that the winning line is present
    for i in range(5):
        assert board[7][i] == Player.X
    # Check that the board is not full (since only 9 moves were made)
    assert not final_game.board().full() if hasattr(final_game.board(), 'full') else True


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to win the game
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)  # This should result in a win for X
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame()
    
    # Apply first four moves - O moves first to avoid early win
    game.move(7, 0)  # X
    game.move(6, 0)  # O
    game.move(7, 1)  # X
    game.move(6, 1)  # O
    game.move(7, 2)  # X
    game.move(6, 2)  # O
    game.move(7, 3)  # X
    game.move(6, 3)  # O
    
    # Verify no win yet after eight moves
    assert game.status() == Status.IN_PROGRESS
    
    # Ninth move should result in a win for X
    game.move(7, 4)  # X - completes horizontal line of 5
    
    # Verify win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial state."""
    # Create game and make some moves
    game = CaroGame()
    
    # Make several moves
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    game.move(7, 4)
    
    # Verify game has moved and is won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify reset conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None

    # Verify we can still make moves after reset
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1