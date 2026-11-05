"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify all moves were made by Player.X
    for move in game.history():
        assert move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to make a move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Make first move
    game.move(7, 7)
    
    # Try to make another move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Make first eight moves (no win)
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7)]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move except the last, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make ninth move that should result in a win
    game.move(7, 8)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a game that has had moves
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
    
    # Board size should be preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15