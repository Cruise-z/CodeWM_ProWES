"""Automated tests for the Caro game implementation, focusing on runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board is not empty
    board_state = game.board()
    assert any(cell is not None for row in board_state for cell in row)


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(0, 0)  # Make a valid move first
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on the same spot


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence that results in a horizontal win for X."""
    game = CaroGame()
    
    # Sequence that results in X winning on the ninth move
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - wins here
    ]
    
    # Execute first 8 moves, checking that no win occurs
    for i, (row, col) in enumerate(moves[:-1]):  # First 8 moves
        game.move(row, col)
        # Game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Winner should be none
        assert game.winner() is None
    
    # Execute final move, which should result in a win
    game.move(*moves[-1])  # Last move
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should have 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Make some moves to put the game in a non-initial state
    original_game.move(0, 0)
    original_game.move(1, 1)
    
    # Verify the game is in progress with history
    assert original_game.status() == Status.IN_PROGRESS
    assert len(original_game.history()) == 2
    assert original_game.current_player() == Player.O
    
    # Reset the game
    original_game.reset()
    
    # Verify the reset conditions
    # Board should be empty
    board_state = original_game.board()
    assert all(cell is None for row in board_state for cell in row)
    
    # History should be cleared
    assert len(original_game.history()) == 0
    
    # Status should be IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert original_game.winner() is None
    
    # Current player should be the first player (Player.X)
    assert original_game.current_player() == Player.X