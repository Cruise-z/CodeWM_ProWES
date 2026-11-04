"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify the board state reflects the final configuration
    board_state = game.board()
    expected_row = 7
    expected_columns = [1, 2, 3, 4, 5]
    
    for col in expected_columns:
        assert board_state[expected_row][col] == Player.X


def test_validation_precedence():
    """Test that validation precedence is correctly enforced: GameOverError before other checks."""
    game = run_demo()  # This should end in X_WON after 9 moves
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Create a fresh game to test invalid moves during play
    fresh_game = CaroGame()
    
    # Move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        fresh_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        fresh_game.move(15, 0)  # Assuming 15x15 board
    
    # Move on occupied cell should raise InvalidMoveError
    fresh_game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        fresh_game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    game = run_demo()
    
    # Verify final status
    assert game.status() == Status.X_WON
    
    # Verify the winning move was the 9th
    assert len(game.history()) == 9
    assert game.history()[-1].player == Player.X
    
    # Verify the actual winning row
    winning_move = game.history()[-1]
    assert winning_move.row == 7
    assert winning_move.col == 1  # Last move in the horizontal sequence
    
    # Verify the board indeed has 5 X's in a row at row 7
    board_state = game.board()
    
    # Check that 5 consecutive X's exist starting from col 1
    for i in range(5):  # Columns 1 through 5
        assert board_state[7][1 + i] == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    # Start with a fresh game
    game = CaroGame()
    
    # Make several moves to put the game in a non-initial state
    game.move(7, 7)
    game.move(7, 6)
    
    # Reset the game
    game.reset()
    
    # After reset, state should reflect initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Current player should be set to first player (X)
    assert game.current_player() == Player.X
    
    # Board should be entirely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None