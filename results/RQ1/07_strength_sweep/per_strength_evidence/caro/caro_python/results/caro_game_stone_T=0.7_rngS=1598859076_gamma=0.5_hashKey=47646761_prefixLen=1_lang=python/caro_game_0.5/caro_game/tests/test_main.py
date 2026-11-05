"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X
    assert len(game.history()) == 9
    # Verify the last move was at (0, 8) by X
    last_move = game.history()[-1]
    assert last_move.row == 0
    assert last_move.col == 8
    assert last_move.player == Player.X


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This ends with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 9)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Should fail as cell is occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first 8 moves, no wins expected
    moves = [(0, i) for i in range(8)]
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move should result in win
    game.move(0, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = run_demo()  # End with win
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None