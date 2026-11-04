"""Test suite for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime wiring works correctly and returns expected final state."""
    game = run_demo()
    
    # Verify the game is in the expected final state
    assert game.status() == Status.X_WON
    # Verify the winner is X
    assert game.winner() == Player.X
    # Verify the board shows a horizontal win
    board = game.board()
    # Check that the winning row (7) has 9 X stones
    row_7 = board[7]
    assert all(cell == Player.X for cell in row_7[:9])
    # Verify the rest of the board is mostly empty
    for i in range(15):
        for j in range(15):
            if i != 7 or j >= 9:
                assert board[i][j] is None


def test_validation_precedence_game_over_error() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play moves until game is won
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test InvalidMoveError for out-of-bounds moves in an IN_PROGRESS game."""
    game = CaroGame()
    
    # Attempt to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row (out of range)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col (out of range)
    
    # Game should remain in IN_PROGRESS state
    assert game.status() == Status.IN_PROGRESS


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test InvalidMoveError for occupied cell moves in an IN_PROGRESS game."""
    game = CaroGame()
    
    # Make a move to occupy a cell
    game.move(7, 7)
    
    # Attempt to make a move on an already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Game should remain in IN_PROGRESS state
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win behavior."""
    game = CaroGame()
    
    # Play the first eight moves without a win
    for i in range(8):
        game.move(7, i)
    
    # After the 8th move, game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    
    # Play the 9th move which should create a horizontal win for X
    game.move(7, 8)
    
    # Game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the board shows 9 X stones in a horizontal line
    board = game.board()
    for i in range(9):
        assert board[7][i] == Player.X
    for i in range(9, 15):
        assert board[7][i] is None


def test_reset_behavior() -> None:
    """Test that the reset method properly resets game to initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Play several moves to change state
    moves = [(0, 0), (1, 1), (2, 2)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game is in progress and changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Player O started, so X should be current
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Game should be reset to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # First player should be restored
    assert game.winner() is None
    assert len(game.history()) == 0
    board = game.board()
    # All cells should be None (empty)
    for i in range(15):
        for j in range(15):
            assert board[i][j] is None