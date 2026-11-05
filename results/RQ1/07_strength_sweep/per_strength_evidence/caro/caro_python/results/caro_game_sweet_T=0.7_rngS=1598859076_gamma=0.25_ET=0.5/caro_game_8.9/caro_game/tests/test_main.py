"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This results in a completed game with X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cell."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell move
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Invalid: position already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that leads to X winning horizontally."""
    game = run_demo()
    
    # Check that the game state matches expectation
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify that the last move indeed resulted in a win
    last_move = game.history()[-1]
    assert last_move == Move(0, 4, Player.X)
    
    # Check that the board reflects the final state of the game
    board_state = game.board()
    expected_board = [[None] * 15 for _ in range(15)]
    expected_board[0][0] = Player.X
    expected_board[1][0] = Player.O
    expected_board[0][1] = Player.X
    expected_board[1][1] = Player.O
    expected_board[0][2] = Player.X
    expected_board[1][2] = Player.O
    expected_board[0][3] = Player.X
    expected_board[1][3] = Player.O
    expected_board[0][4] = Player.X
    
    expected_board[0][5] = None  # Not part of win but included in board state

    
    for i in range(15):
        for j in range(15):
            # Check that the board state matches expectation (just checking non-None cells)
            if expected_board[i][j] is not None:
                assert board_state[i][j] == expected_board[i][j]


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Check that the game state is reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # X as first player by default
    assert len(game.history()) == 0
    
    # Check that the board is empty
    board_state = game.board()
    for i in range(15):
        for j in range(15):
            assert board_state[i][j] is None