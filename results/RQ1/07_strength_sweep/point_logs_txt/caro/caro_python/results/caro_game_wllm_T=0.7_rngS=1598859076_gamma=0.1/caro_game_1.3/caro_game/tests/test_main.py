"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected terminal state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the final state
    board_state = game.board()
    assert board_state[0][8] == Player.X  # Last move
    assert board_state[0][0] == Player.X  # First move
    assert all(board_state[0][i] == Player.X for i in range(5))  # Five in a row


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state
    moves = [(0, 0), (1, 0), (0, 1), (1, 1), (0, 2), (1, 2), (0, 3), (1, 3), (0, 4)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # The game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell
    game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Make first eight moves (no win yet)
    moves = [(0, 0), (0, 1), (0, 2), (0, 3), (0, 4), (0, 5), (0, 6), (0, 7)]
    for row, col in moves:
        game.move(row, col)
        # After each move, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move that causes a win
    game.move(0, 8)  # This should create a horizontal line of 5
    assert game.status() == Status.X_WON
    
    # History should contain all 9 moves
    assert len(game.history()) == 9
    
    # Winner should be Player X
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset() restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify game state changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Game should now be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None