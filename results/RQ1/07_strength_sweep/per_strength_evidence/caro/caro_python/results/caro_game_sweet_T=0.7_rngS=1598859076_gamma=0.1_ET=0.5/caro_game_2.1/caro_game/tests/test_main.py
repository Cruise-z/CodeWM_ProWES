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
        new_game.move(-1, 0)  # Out of bounds
    
    # Making a move on an occupied cell should raise InvalidMoveError
    new_game.move(0, 0)  # First move should succeed
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Try to occupy same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Construct a fresh game for this test
    game = CaroGame()
    
    # These moves should create a horizontal 5-in-a-row for X on the 9th move
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - should create 5-in-a-row
    ]
    
    # Play first 8 moves, expecting no win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Play final move that creates win
    game.move(*moves[-1])
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores game to initial clean state."""
    # Create and play a game
    game = CaroGame()
    
    # Play some moves
    game.move(0, 0)
    game.move(1, 1)
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default first player
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Second player should be able to play
    game.move(0, 0)
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    
    # Reset again should work
    game.reset()
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X