"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    # Play until game ends
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)  # This should cause X to win
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Now try to make another move, should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # History should remain unchanged
    assert len(game.history()) == 9


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test occupied cell
    game.move(7, 5)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Trying to move to same spot


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to X winning on the ninth move."""
    game = CaroGame()
    
    # Play the first 8 moves, should not win yet
    moves = [(7, 5), (6, 5), (7, 6), (6, 6), (7, 7), (6, 7), (7, 8), (6, 8)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Current player alternates (starting with X)
        if len(game.history()) % 2 == 1:
            assert game.current_player() == Player.O
        else:
            assert game.current_player() == Player.X

    # Make the ninth move, should result in X winning
    game.move(7, 9)  # This completes a horizontal line for X
    assert game.status() == Status.X_WON
    # Verify the winner is X
    assert game.winner() == Player.X
    # Verify the history has 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset method properly restores the initial game state."""
    game = CaroGame()
    
    # Play some moves to change the game state
    game.move(7, 5)
    game.move(6, 5)
    game.move(7, 6)
    
    # Reset the game
    game.reset()
    
    # Verify the board is empty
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
    
    # Verify current player is the first player (X)
    assert game.current_player() == Player.X