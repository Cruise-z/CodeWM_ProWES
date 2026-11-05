"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board is in the expected state (horizontal win for X)
    board_state = final_game.board()
    # Check that the winning row has 5 X's in a row
    winning_row = board_state[7]
    x_count = sum(1 for cell in winning_row if cell == Player.X)
    assert x_count == 5


def test_validation_precedence():
    """Test that validation precedence is correctly handled."""
    game = CaroGame(first_player=Player.X)
    
    # First, make valid moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # Try to make another move - this should be valid
    game.move(7, 4)  # X
    
    # Game is still in progress, so GameOverError should NOT be raised
    with pytest.raises(InvalidMoveError):
        # This should raise InvalidMoveError because it's out of bounds
        game.move(15, 15)
    
    with pytest.raises(InvalidMoveError):
        # This should raise InvalidMoveError because cell is occupied
        game.move(7, 5)
    
    # Now finish the game with a win for X
    game.move(7, 3)  # O
    game.move(7, 2)  # X
    game.move(7, 1)  # O
    game.move(7, 0)  # X
    game.move(7, 9)  # O
    game.move(7, 8)  # X
    game.move(7, 7)  # O  # X wins by horizontal line
    
    # Game is now over, try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence correctly produces a horizontal win."""
    # This replicates the exact scenario described in the task
    game = CaroGame(first_player=Player.X)
    
    # Move sequence that leads to horizontal win
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - Win condition for X
    ]
    
    # Check each move individually except last to make sure no early win
    for i, (row, col) in enumerate(moves[:-1]):  # Exclude the last move
        game.move(row, col)
        # No win should be triggered
        assert game.status() == Status.IN_PROGRESS
    
    # Make the final move to trigger win
    game.move(*moves[-1])
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    # Play through some moves
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X
    
    # Check we have a non-empty history and game is in progress
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    
    # Reset the game
    game.reset()
    
    # Check that the game state is reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None