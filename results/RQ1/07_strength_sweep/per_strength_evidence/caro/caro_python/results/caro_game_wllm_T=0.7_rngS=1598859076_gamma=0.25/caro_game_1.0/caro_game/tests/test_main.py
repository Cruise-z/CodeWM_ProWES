"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board shows a win for X
    board_state = game.board()
    # Check that the winning line is indeed filled with X
    for col in range(5):  # Columns 0 to 4 inclusive
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to make another move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to move to same occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that leads to horizontal win for X on the ninth move
    moves = [
        (7, 4),  # X first
        (7, 5),  # O second
        (7, 3),  # X third
        (7, 6),  # O fourth
        (7, 2),  # X fifth
        (7, 7),  # O sixth
        (7, 1),  # X seventh
        (7, 8),  # O eighth
        (7, 0),  # X ninth - completes horizontal line of 5
    ]
    
    # Play moves until the eighth move, checking no win occurs
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        # Should not have a winner before ninth move
        assert game.status() == Status.IN_PROGRESS
    
    # Play the ninth move - should result in a win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Reset the game
    game.reset()
    
    # After reset, the board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player
    assert game.current_player() == Player.X
    
    # The board size should be preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15