"""Test suite for the Caro game main module and canonical behavior."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_demo_runtime_wiring():
    """Test that the demo runs correctly and ends with X_WON status."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = run_demo()  # This results in X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board


def test_validation_precedence_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move to occupy a cell
    game.move(0, 0)
    
    # Trying to move to the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Positions from the canonical sequence that lead to X win horizontally
    positions = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 12), # O
        (7, 13), # X - should win here
    ]
    
    # Check status before each move, expecting IN_PROGRESS until last
    for i, (row, col) in enumerate(positions):
        # Check status before moving (except before first)
        if i > 0:
            # Verify no premature win until 9th move
            assert game.status() == Status.IN_PROGRESS
                
        # Make move
        game.move(row, col)
    
    # After 9 moves, should be in X_WON state
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that the game resets to initial clean state properly."""
    # Run canonical sequence 
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # Check that board is empty (all None)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Check that history is cleared
    assert game.history() == []
    
    # Check that status is reset to IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Check that winner is None
    assert game.winner() is None
    
    # Check that current player matches first player
    assert game.current_player() == Player.X