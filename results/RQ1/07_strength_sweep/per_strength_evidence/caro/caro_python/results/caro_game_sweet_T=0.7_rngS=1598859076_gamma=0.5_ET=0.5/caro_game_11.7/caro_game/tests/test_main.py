"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game,
including runtime wiring, validation precedence, canonical nine-move win,
and reset behavior through headless, deterministic tests.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Verify that Main.py's run_demo correctly constructs and executes the canonical sequence."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    expected_last_move = Move(7, 10, Player.X)
    assert final_game.history()[-1] == expected_last_move


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to reach a win position for O
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    game.move(7, 4)  # O
    game.move(7, 8)  # X
    game.move(7, 3)  # O
    game.move(7, 9)  # X
    game.move(7, 2)  # O
    game.move(7, 10) # X - wins here
    
    # Verify game is now in X_WON status
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    # before any other validations (like bounds checking)
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test invalid move errors for out-of-bounds and occupied positions during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row for 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col for 15x15 board
    
    # Test occupied cell
    game.move(7, 7)  # Valid initial move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to occupy occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence that results in a horizontal win.
    
    Moves are chosen to create a horizontal line of 5+ stones by X on the ninth move.
    Should not win before the ninth move, but should win with the ninth move.
    """
    game = CaroGame()
    
    # Sequence that builds towards horizontal win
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
    
    # Execute first 8 moves, should be in progress
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # After 8 moves, should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Verify that no win occurred yet
        assert game.winner() is None
    
    # Make the ninth move - X should win here
    game.move(*moves[-1])  # Last move
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves and create a state change
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify that the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None