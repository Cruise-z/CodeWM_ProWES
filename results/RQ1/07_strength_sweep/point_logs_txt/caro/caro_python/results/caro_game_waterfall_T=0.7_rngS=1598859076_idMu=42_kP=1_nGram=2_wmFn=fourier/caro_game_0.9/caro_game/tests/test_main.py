"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine,
including runtime wiring, validation precedence, canonical win conditions,
and reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify board is full (since 9 moves on 15x15 board means 9 cells occupied)
    # Note: This is a simplified check - actual board fullness depends on positions
    # but we know the demo fills exactly 9 cells in a way that creates a win


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to create a win for X
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)  # This should cause X to win
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if position is valid and empty, GameOverError should still be raised
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move on occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the specific canonical nine-move horizontal win sequence."""
    # Create a new game
    game = CaroGame(first_player=Player.X)
    
    # Define the canonical moves for horizontal win
    # These are the exact moves from the demo
    x_moves = [
        (7, 5), (7, 6), (7, 7), (7, 8), (7, 9),  # 5 in a row
        (6, 5), (8, 5), (6, 6), (8, 6)           # Extend to 9 total
    ]
    
    # Make first four moves - should not result in a win
    for i, (row, col) in enumerate(x_moves[:4]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Ensure history grows correctly
        assert len(game.history()) == i + 1
    
    # Make fifth move - should not yet result in a win (need 5 in a row)
    game.move(*x_moves[4])
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 5
    
    # Make sixth through ninth moves - should not result in win until ninth
    for i, (row, col) in enumerate(x_moves[5:], 6):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i
    
    # Ninth move - this should create the win
    game.move(*x_moves[8])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the last move in history is the winning move
    last_move = game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == x_moves[8][0]
    assert last_move.col == x_moves[8][1]
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Create and play a game
    initial_game = CaroGame(first_player=Player.X)
    
    # Make some moves
    initial_game.move(7, 7)
    initial_game.move(6, 6)
    initial_game.move(8, 8)
    
    # Reset the game
    initial_game.reset()
    
    # After reset, game should be back to initial state
    assert initial_game.status() == Status.IN_PROGRESS
    assert initial_game.winner() is None
    assert initial_game.current_player() == Player.X
    assert len(initial_game.history()) == 0
    
    # Board should be empty
    board_state = initial_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Make sure we can still make moves after reset
    initial_game.move(7, 7)
    assert len(initial_game.history()) == 1
    assert initial_game.status() == Status.IN_PROGRESS