"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()
    
    # Game should be in X_WON status now
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for various invalid conditions."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move raises InvalidMoveError
    # Make one valid move to occupy a cell
    game.move(7, 7)
    
    # Now try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Game state should be unchanged after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Should be O's turn since X just moved


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    game = CaroGame()
    
    # Make first 8 moves, should be in progress
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
    ]
    
    # Play first 8 moves, should be in progress
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Check that the board state reflects these moves correctly
    board_state = game.board()
    assert board_state[7][6] == Player.X
    assert board_state[7][7] == Player.O
    assert board_state[7][5] == Player.X
    assert board_state[7][8] == Player.O
    assert board_state[7][4] == Player.X
    assert board_state[7][9] == Player.O
    assert board_state[7][3] == Player.X
    assert board_state[7][10] == Player.O
    
    # Make the ninth move, which should result in a win for X
    game.move(7, 2)  # This should create a horizontal win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Check that the history has the correct number of moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    # Create a game and play a few moves
    game = CaroGame()
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    
    # Verify game state prior to reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 2
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify that the game state has been properly reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be reset to first player
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.board()[7][7] is None
    assert game.board()[7][8] is None