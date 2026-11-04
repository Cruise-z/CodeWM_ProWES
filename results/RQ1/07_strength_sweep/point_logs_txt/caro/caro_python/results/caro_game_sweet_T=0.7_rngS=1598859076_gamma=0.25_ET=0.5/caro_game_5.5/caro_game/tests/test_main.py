"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected final state."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.current_player() == Player.O  # X won, so O's turn would be next (but game is over)
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This results in X winning
    
    # Game is now over, so any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)

    # Even if we try an invalid move, we should get GameOverError first
    game2 = run_demo()
    with pytest.raises(GameOverError):
        game2.move(20, 20)  # Out of bounds but game over


def test_canonical_nine_move_horizontal_win():
    """Test move validation and win detection through the canonical sequence."""
    # This test recreates the scenario directly
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves normally 
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        # Check that no win or draw occurs after moves 1-8
        assert game.status() == Status.IN_PROGRESS
    
    # Now place the 9th move to create a horizontal win for X
    game.move(7, 11)  # X
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the reset method properly resets the game state."""
    # Setup by running demo
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Check that board is empty and reset correctly
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that current player is reset to first player (X)
    assert game.current_player() == Player.X


def test_invalid_move_errors():
    """Test behavior of InvalidMoveError in various invalid scenarios during IN_PROGRESS state."""
    game = CaroGame(first_player=Player.X)
    
    # Move outside bounds (should raise InvalidMoveError immediately)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assumes 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Make one valid move to place a stone
    game.move(7, 7)  # Valid move
    
    # Now try to place another stone on top of existing one (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied
        
    # Make one more valid move to make sure state changing works correctly
    game.move(7, 8)

    # Now test if trying to make another move, but there isn't enough space to make
    # a line of 5 in this case (just to make sure no validation bypassed) 
    # This test doesn't trigger anything wrong, but demonstrates it works correctly
    expected_history_len = 2
    assert len(game.history()) == expected_history_len