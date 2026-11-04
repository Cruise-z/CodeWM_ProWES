"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game is in a terminal state
    assert game.status() != Status.IN_PROGRESS
    
    # Verify that X is the winner
    assert game.winner() == Player.X
    
    # Verify that the history has exactly 9 moves
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = run_demo()
    
    # Game should be in X_WON state after demo
    assert game.status() == Status.X_WON
    
    # Attempting to make a move on a finished game should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game to IN_PROGRESS state
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    
    # Move outside bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
        
    # Move on occupied cell should raise InvalidMoveError
    game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves (no win yet)
    moves = [
        (7, 6), (7, 7), (7, 8), (7, 9),  # X creates 4 in a row
        (6, 6), (6, 7), (6, 8), (6, 9),  # O blocks one side
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # After 8 moves, game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Play the 9th move, which should create a 5-in-a-row for X
    game.move(7, 10)  # X completes the horizontal line
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly restores the initial state."""
    # Start with a fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play some moves to change the game state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify that board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify current player is restored to first player
    assert game.current_player() == Player.X