"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected final state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the board reflects the final state
    board_state = game.board()
    assert board_state[7][11] == Player.X  # Last move should be X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = CaroGame()
    
    # Play moves until game ends (X wins)
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6), (7, 7),
        (7, 8), (7, 9), (7, 10), (7, 11)  # X wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is valid, it should still raise GameOverError
    # because the game is over
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (out of bounds)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column (out of bounds)
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame()
    
    # Play the first 8 moves without any win
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should still be in progress after each move
        assert game.status() == Status.IN_PROGRESS
    
    # Now, make the 9th move that should result in a win for X
    game.move(7, 11)  # X - should win horizontally
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly restores the game to initial state."""
    game = CaroGame()
    
    # Make some moves
    moves = [
        (0, 0),  # X
        (0, 1),  # O
        (0, 2),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next player after X, O
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should be first player again
    assert game.board()[0][0] is None  # Board should be empty
    
    # Verify that the board is completely empty except for the initial state
    for row in game.board():
        for cell in row:
            assert cell is None