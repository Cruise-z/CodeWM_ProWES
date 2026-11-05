"""Automated tests for the Caro game implementation.

This module verifies the runtime wiring, core rules, validation precedence,
canonical nine-move horizontal win, and reset behavior of the Caro game.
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
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][6] == Player.X  # First move in sequence
    assert board_state[7][10] == Player.X  # Last move in sequence


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until it's over
    game = CaroGame(first_player=Player.X)
    
    # Play moves to create a win for X
    moves = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
             (6, 8), (7, 9), (6, 9), (7, 10)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Try to make a move that would be invalid due to bounds - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)
    
    # Try to make a move that would be invalid due to occupied cell - should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Test moves 1-8 don't result in a win
    moves_1_to_8 = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8), 
                    (6, 8), (7, 9), (6, 9)]
    
    for row, col in moves_1_to_8:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9 should result in a win
    game.move(7, 10)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history
    history = game.history()
    assert len(history) == 9
    assert history[-1].row == 7
    assert history[-1].col == 10
    assert history[-1].player == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Create a game
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [(7, 6), (6, 6), (7, 7), (6, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Check that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert len(game.history()) == 0
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player is back to first player
    assert game.current_player() == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    # Create a game
    game = CaroGame(first_player=Player.X)
    
    # Try to move out of bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Try to move to an occupied cell - should raise InvalidMoveError
    game.move(7, 7)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to reoccupy the same cell