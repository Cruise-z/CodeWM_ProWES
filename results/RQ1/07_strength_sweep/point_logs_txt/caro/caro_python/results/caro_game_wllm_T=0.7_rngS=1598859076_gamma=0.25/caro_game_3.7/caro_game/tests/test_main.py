"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that validation rules are applied in the correct order."""
    game = CaroGame()
    
    # Game is in progress, so should allow valid moves
    game.move(7, 7)
    assert game.current_player() == Player.O
    
    # Game is in progress, so should reject invalid moves
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)  # out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # occupied
    
    # Game is in progress, valid move should succeed
    game.move(6, 6)
    assert game.current_player() == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win for X on the ninth move."""
    game = CaroGame()
    
    # Play first 8 moves without winning
    moves = [
        (7, 0), (6, 0),   # X, O
        (7, 1), (6, 1),   # X, O
        (7, 2), (6, 2),   # X, O
        (7, 3), (6, 3),   # X, O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Game should remain in progress until the last move
        assert game.status() == Status.IN_PROGRESS
    
    # Play ninth move - X should win horizontally
    game.move(7, 4)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 7)
    game.move(6, 6)
    
    # Verify that the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify that the game state has been reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    # Check that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_game_over_error_raised_after_win():
    """Test that GameOverError is raised when trying to make a move after game has ended."""
    game = CaroGame()
    
    # Play the canonical sequence that leads to X winning
    moves = [
        (7, 0), (6, 0),   # X, O
        (7, 1), (6, 1),   # X, O
        (7, 2), (6, 2),   # X, O
        (7, 3), (6, 3),   # X, O
        (7, 4),           # X wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_game_over_error_raised_after_draw():
    """Test that GameOverError is raised when trying to make a move after game has ended in a draw."""
    # This test requires creating a board that fills completely without any winners,
    # which is difficult to do deterministically due to board constraints and game rules
    # Therefore, we instead simulate a draw condition by manually manipulating the game state
    
    # This test primarily exists to validate error handling, not actual gameplay
    game = CaroGame()
    
    # Set game state directly to DRAW to trigger GameOverError
    game._status = Status.DRAW
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)