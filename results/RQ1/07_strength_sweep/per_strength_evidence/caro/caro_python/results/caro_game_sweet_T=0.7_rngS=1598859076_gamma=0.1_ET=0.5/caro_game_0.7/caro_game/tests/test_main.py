"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py runs correctly and produces expected final state."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify the current player is Player.O (since X just moved and won)
    assert final_game.current_player() == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 2)
    game.move(7, 5)
    game.move(7, 1)
    game.move(7, 6)
    game.move(7, 0)
    game.move(7, 7)
    game.move(7, 8)  # This should cause X to win
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test another out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)
    
    # Test occupied cell move
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Move sequence: X wins on the 9th move
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - should win
    ]
    
    # Make first 8 moves - no win yet
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make final move that causes X to win
    game.move(7, 8)
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 2)
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is first player (X)
    assert game.current_player() == Player.X
    
    # Verify the board size is preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15