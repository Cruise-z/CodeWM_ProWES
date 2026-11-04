"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations."""
    game = CaroGame()
    
    # First, make a move to progress the game
    game.move(7, 6)
    
    # Now, make another move to put us in progress
    game.move(6, 6)
    
    # Win the game
    game.move(7, 7)
    game.move(6, 7)
    game.move(7, 8)
    game.move(6, 8)
    game.move(7, 9)  # This should cause X to win
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Try to move to same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical sequence step by step
    # Moves that lead to a horizontal win for X on the ninth move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9),
        (7, 10)
    ]
    
    # Play first 8 moves, should not result in a win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move, should result in a win
    game.move(7, 10)
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the game resets properly."""
    game = CaroGame()
    
    # Play some moves to change the game state
    game.move(7, 6)
    game.move(6, 6)
    game.move(7, 7)
    
    # Reset the game
    game.reset()
    
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that the history is cleared
    assert len(game.history()) == 0
    
    # Check that the status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that the current player is reset to first player
    assert game.current_player() == Player.X
    
    # Check that the winner is None
    assert game.winner() is None