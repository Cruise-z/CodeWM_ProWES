"""
Automated tests for the Caro game main entrypoint and core functionality.

This file verifies the runtime wiring, canonical nine-move sequence,
validation precedence, reset behavior, and error conditions.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and ends with X_WON."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final game state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    
    # Verify board has the correct pattern
    board_state = final_game.board()
    # Check that the winning row (7) has 5 X's in a row
    for col in range(5):
        assert board_state[7][col] == Player.X
    # Check that the winning move (7,8) is X
    assert board_state[7][8] == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # Make moves to get to a win condition
    # Row 7, columns 0-4: X, O, X, O, X
    game.move(7, 0)  # X
    game.move(7, 1)  # O
    game.move(7, 2)  # X
    game.move(7, 3)  # O
    game.move(7, 4)  # X
    
    # Now make a move to win
    game.move(7, 5)  # O - should win for O
    assert game.status() == Status.O_WON
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 6)
    
    # Check that the state hasn't changed
    assert game.status() == Status.O_WON
    assert game.winner() == Player.O
    assert len(game.history()) == 5


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for invalid moves."""
    game = CaroGame()
    
    # Try to make a move in an occupied cell
    game.move(7, 0)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # O tries to overwrite X
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Try to make a move with negative indices
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
    
    # Check that the state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win():
    """Test the exact nine-move sequence for horizontal win."""
    # Explicitly define the move sequence as in Main.py
    moves = [
        (7, 0),  # X move 1
        (7, 1),  # O move 1
        (7, 2),  # X move 2
        (7, 3),  # O move 2
        (7, 4),  # X move 3
        (7, 5),  # O move 3
        (7, 6),  # X move 4
        (7, 7),  # O move 4
        (7, 8),  # X move 5 - wins the game
    ]
    
    game = CaroGame()
    
    # Apply moves one by one
    for i, (row, col) in enumerate(moves):
        if i < 8:  # For first 8 moves, should be valid
            game.move(row, col)
            # Check game is still in progress
            assert game.status() == Status.IN_PROGRESS
        else:  # For the 9th move, should result in win
            game.move(row, col)
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            break
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify specific moves in history
    hist = game.history()
    assert hist[0].row == 7 and hist[0].col == 0 and hist[0].player == Player.X
    assert hist[1].row == 7 and hist[1].col == 1 and hist[1].player == Player.O
    assert hist[8].row == 7 and hist[8].col == 8 and hist[8].player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial state."""
    # Start with the canonical sequence
    game = CaroGame()
    
    # Apply moves to make a game state
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Check reset restores initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check board is cleared
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None
    
    # Check current player is first player
    assert game.current_player() == Player.X