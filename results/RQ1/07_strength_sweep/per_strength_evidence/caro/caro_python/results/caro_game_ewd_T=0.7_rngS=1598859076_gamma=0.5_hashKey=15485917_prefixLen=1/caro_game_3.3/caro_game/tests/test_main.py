"""Automated tests for the Caro game runtime and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify last move was placed by Player.X at correct position
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end in X_WON
    
    # Attempt to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row for 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column for 15x15 board
    
    # Test occupied cell
    game.move(7, 7)  # First move is valid
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell is now occupied


def test_canonical_nine_move_win() -> None:
    """Test the canonical nine-move horizontal X win sequence."""
    game = CaroGame()
    
    # Sequence that leads to horizontal X win on the ninth move
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins here
    ]
    
    # Play until 8th move, ensure no win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play 9th move, should win for X
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 8)
    
    # Now reset
    game.reset()
    
    # Should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # First player restored
    assert len(game.history()) == 0
    assert game.board()[7][7] is None  # Cell should be empty
    assert game.board()[7][8] is None  # Cell should be empty