"""Automated tests for the Caro game protocol and core behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win():
    """Test that the demo runs correctly and achieves X_WIN after nine moves."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before other validations after game end."""
    game = CaroGame()
    
    # Play until game ends in a win
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 9)  # X
    game.move(7, 10)  # O
    game.move(7, 11)  # X - wins
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)
        
    # Ensure game state did not change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame()
    
    # Try to move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col
        
    # Ensure game remains in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for moves on occupied cells during IN_PROGRESS game."""
    game = CaroGame()
    
    # Occupy a cell
    game.move(7, 7)
    
    # Try to move to the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Ensure game remains in progress
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the exact canonical nine-move horizontal sequence leading to X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play through the first 8 moves without a win
    expected_positions = [(7, 3), (7, 4), (7, 5), (7, 6), (7, 7), (7, 8), (7, 9), (7, 10)]
    for i, (row, col) in enumerate(expected_positions):
        game.move(row, col)
        # Check intermediate states are IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert game.current_player() == expected_player
    
    # Play the 9th move that causes win for X
    game.move(7, 11)  # Should result in a win for X
    
    # Verify win state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    
    # Reset the game
    game.reset()
    
    # Check clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Check board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
    
    # Check we can still move
    game.move(7, 7)  # Should work fine
    assert len(game.history()) == 1