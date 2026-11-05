"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine,
including runtime wiring, validation precedence, canonical win sequences,
and reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][6] == Player.X  # First move in the winning sequence
    assert board_state[7][10] == Player.X  # Last move in the winning sequence


def test_validation_precedence() -> None:
    """Test that validation checks occur in the correct order."""
    game = CaroGame(first_player=Player.X)
    
    # First, try to make a move on an occupied cell (should fail with InvalidMoveError)
    # We'll make one move first to occupy a cell
    game.move(7, 7)
    
    # Now try to move to the same cell again (should be InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Try to make a move that's out of bounds (should be InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make a move when the game is over (should be GameOverError)
    # To trigger a win, make moves that form a horizontal line of 5
    game.reset()
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # This should result in a win for X
    
    # Now try to make another move after the game has ended
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move horizontal win sequence works correctly."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Make moves 1 through 8, ensuring no win occurs
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col)
        # After each move, the game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # The current player should be alternating correctly
        if i % 2 == 0:
            # X's turn
            assert game.current_player() == Player.X
        else:
            # O's turn  
            assert game.current_player() == Player.O
    
    # Make the ninth move that should result in a win for X
    game.move(*moves[-1])  # Move (7, 10)
    
    # The game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    original_game.move(7, 7)
    original_game.move(6, 6)
    
    # Verify the game is no longer in progress
    assert original_game.status() == Status.IN_PROGRESS
    
    # Reset the game
    original_game.reset()
    
    # After reset, the game should be in initial state
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X
    assert len(original_game.history()) == 0
    
    # The board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Test with different first player
    game_o_first = CaroGame(first_player=Player.O)
    game_o_first.move(7, 7)
    game_o_first.reset()
    
    assert game_o_first.status() == Status.IN_PROGRESS
    assert game_o_first.current_player() == Player.O
    assert len(game_o_first.history()) == 0
    assert game_o_first.winner() is None


def test_error_paths() -> None:
    """Test specific error conditions and path coverage."""
    game = CaroGame(first_player=Player.X)
    
    # Test GameOverError when trying to move after game has ended
    # Create a win scenario first
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)
    game.move(6, 9)
    game.move(7, 10)  # Should win for X
    
    # Now try to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Test InvalidMoveError for out-of-bounds
    game.reset()
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test InvalidMoveError for occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to move to occupied cell