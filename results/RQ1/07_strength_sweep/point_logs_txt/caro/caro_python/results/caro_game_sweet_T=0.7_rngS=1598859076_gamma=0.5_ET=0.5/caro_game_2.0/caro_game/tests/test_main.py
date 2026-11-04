"""Automated tests for the Caro game runtime and core behaviors."""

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
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = game.board()
    # Check that the winning line (row 7, cols 0-8) is all Player.X
    for col in range(9):
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to win the game
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(5, 0)
    game.move(7, 2)
    game.move(4, 0)
    game.move(7, 3)
    game.move(3, 0)
    game.move(7, 4)  # This should win for X
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Even though (7, 5) is in bounds and empty, it should still fail due to GameOverError
    # Check that the game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Occupied cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    game = CaroGame()
    
    # First 8 moves should not result in a win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), (7, 5), (7, 6), (7, 7)]
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Check the board state after 8 moves
    board_state = game.board()
    for i in range(8):
        assert board_state[7][i] == Player.X
    assert board_state[7][8] is None
    
    # Ninth move should result in a win
    game.move(7, 8)  # This completes a line of 5
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    
    # Verify that the game has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Board should be empty
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None