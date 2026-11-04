"""Automated tests for the Caro game implementation, verifying runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify the current player is still Player.X (game ended, so player is not toggled)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This ends with X winning
    
    # Game is now over, so any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell
    game.move(0, 0)  # Make a valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # Positions that result in horizontal win for X on ninth move
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - should win here
    ]
    
    # Play first 8 moves, should be in progress
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        # After each move, should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move, should win
    game.move(moves[-1][0], moves[-1][1])  # Last move
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset method properly restores the game to initial state."""
    # Start with a fresh game
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)
    game.move(0, 1)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # First player restored
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None