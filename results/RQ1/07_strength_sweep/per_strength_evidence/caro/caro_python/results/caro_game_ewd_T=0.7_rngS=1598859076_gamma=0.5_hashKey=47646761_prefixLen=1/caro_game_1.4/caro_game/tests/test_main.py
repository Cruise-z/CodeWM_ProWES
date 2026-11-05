"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.X
    assert len(game.history()) == 9
    # Verify the last move in history is the winning move
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 10


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    # Out of bounds
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)
    
    # Occupied cell
    new_game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make the first four moves (X plays four in a row)
    moves_x = [(7, 6), (7, 7), (7, 8), (7, 9)]
    for row, col in moves_x:
        game.move(row, col)
        # Should not win yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Fifth move by X (should not yet win)
    game.move(7, 10)
    # Should still be in progress since no five in a row yet
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Make O's moves
    moves_o = [(6, 6), (8, 6)]
    for row, col in moves_o:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Sixth move by X (still no win)
    game.move(6, 10)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Seventh move by O (still no win)
    game.move(8, 10)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Eighth move by X (still no win)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Ninth and final move by O (should create a win for X)
    game.move(7, 11)  # This should be a winning move for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # Board should be reset to default size
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
    
    # Can make a move after reset
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X
    assert game.history()[0].row == 0
    assert game.history()[0].col == 0