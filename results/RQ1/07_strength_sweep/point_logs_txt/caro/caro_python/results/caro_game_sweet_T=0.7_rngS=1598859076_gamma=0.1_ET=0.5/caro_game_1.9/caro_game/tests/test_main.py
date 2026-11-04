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
    assert board_state[7][2] == Player.X  # Last move position
    assert board_state[7][6] == Player.X  # First move position
    assert board_state[7][5] == Player.X  # Third move position
    assert board_state[7][4] == Player.X  # Fifth move position
    assert board_state[7][3] == Player.X  # Seventh move position


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and making a move that's out of bounds should raise InvalidMoveError
    new_game = CaroGame()
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)  # Out of bounds row
    
    with pytest.raises(InvalidMoveError):
        new_game.move(0, -1)  # Out of bounds col
    
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)  # Out of bounds row (assuming 15x15 board)
    
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 15)  # Out of bounds col (assuming 15x15 board)
    
    # Making a move on an occupied cell should raise InvalidMoveError
    new_game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game for this test
    game = CaroGame()
    
    # Position the first five X's horizontally to set up the win
    positions = [(7, 6), (7, 5), (7, 4), (7, 3), (7, 2)]
    for row, col in positions:
        game.move(row, col)
        # Should not win before 5th move
        assert game.status() == Status.IN_PROGRESS
    
    # Make O's moves to block or continue the pattern
    game.move(6, 6)  # O at (6,6)
    game.move(6, 5)  # O at (6,5)
    game.move(6, 4)  # O at (6,4)
    
    # Continue with X moves
    game.move(7, 1)  # X at (7,1) - not enough to win yet
    assert game.status() == Status.IN_PROGRESS
    
    # Last move: X completes the horizontal line of 5
    game.move(7, 0)  # X at (7,0) - now X wins!
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    game = CaroGame()
    
    # Make some moves
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Reset the game
    game.reset()
    
    # State should be back to initial conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Current player should be the first player
    assert game.current_player() == Player.X
    
    # History should be empty
    assert game.history() == []
    
    # The game should be playable again
    game.move(0, 0)  # This should succeed
    assert game.status() == Status.IN_PROGRESS