"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board has the expected configuration for a horizontal win
    board_state = final_game.board()
    # Check that the winning row (row 7) has 5 X's in a row
    row_7 = board_state[7]
    x_stones = [cell for cell in row_7 if cell == Player.X]
    assert len(x_stones) == 5
    
    # Verify that the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify that the history contains exactly 9 moves
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame(first_player=Player.X)
    
    # First, play a valid move
    game.move(7, 5)
    
    # Try to make another move - this should be valid
    game.move(7, 6)
    
    # Now, try to make a move when the game is over (should raise GameOverError)
    with pytest.raises(GameOverError):
        game.move(7, 7)
    
    # Create a new game for further testing
    game2 = CaroGame(first_player=Player.X)
    
    # Try to make an invalid move (out-of-bounds) - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)
    
    # Try to make an invalid move (occupied cell) - should raise InvalidMoveError
    game2.move(7, 5)  # Valid move
    with pytest.raises(InvalidMoveError):
        game2.move(7, 5)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - completes five in a row horizontally
    ]
    
    # Play the first 8 moves - no win should occur
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move - this should result in a win
    game.move(*moves[-1])  # Last move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly restores the initial state."""
    # Create a game and make some moves
    game = CaroGame(first_player=Player.X)
    
    # Make several moves
    game.move(7, 5)
    game.move(7, 6)
    
    # Verify the game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # After reset, the game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None