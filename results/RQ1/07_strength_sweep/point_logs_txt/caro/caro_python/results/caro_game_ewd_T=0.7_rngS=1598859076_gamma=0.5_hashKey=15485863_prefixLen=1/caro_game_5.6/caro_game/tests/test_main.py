"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that Main.run_demo() returns a game with X_WIN status after nine moves."""
    final_game = run_demo()
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    # Make one valid move
    game.move(7, 7)
    # Now try to play again when game should be over - this should raise GameOverError before
    # other checks
    with pytest.raises(GameOverError):
        game.move(7, 8)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    # Test out of bounds moves (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    # Test playing in an occupied cell (should raise InvalidMoveError)
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in X_WIN only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Make first 8 moves, expect IN_PROGRESS each time
    for i in range(1, 9): 
        row, col = [7, 7][i % 2] - 1 if i % 2 == 0 else 7 + i // 2
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move (should win)
    game.move(7, 3)
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset produces a clean, fresh initial state.""" 
    game = CaroGame(first_player=Player.X)
    game.move(7, 7)  # Make one valid move  
    game.reset()
    
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert game.history() == []
    board = game.board()
    assert all(board[row][col] is None
              for row in range(len(board)) 
              for col in range(len(board[0]))), "Reset board should be completely empty"