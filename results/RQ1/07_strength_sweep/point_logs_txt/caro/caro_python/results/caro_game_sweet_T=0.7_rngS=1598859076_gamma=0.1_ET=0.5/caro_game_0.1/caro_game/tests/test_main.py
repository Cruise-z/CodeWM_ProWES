"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = game.board()
    assert board_state[7][10] == Player.X  # The winning move


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in a completed game (X_WON)
    
    # Attempting to make a move on a finished game should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in a horizontal win on ninth move."""
    # Execute the demo to get the final game state
    game = run_demo()
    
    # Verify the game ended with X winning
    assert game.status() == Status.X_WON
    
    # Verify the sequence of moves matches expectations
    expected_moves = [
        (7, 6), (8, 6),  # O blocks
        (7, 7), (8, 7),  # O blocks  
        (7, 8), (8, 8),  # O blocks
        (7, 9), (8, 9),  # O blocks
        (7, 10),         # X wins
    ]
    
    actual_moves = [(move.row, move.col) for move in game.history()]
    assert actual_moves == expected_moves
    
    # Verify the winning player is X
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    original_game.move(7, 7)
    original_game.move(8, 8)
    
    # Store the initial state for comparison
    initial_board = original_game.board()
    initial_history = original_game.history()
    initial_status = original_game.status()
    initial_current_player = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # Verify reset restores clean initial state
    assert original_game.board() == initial_board  # Should be empty
    assert original_game.history() == []  # History should be cleared
    assert original_game.status() == Status.IN_PROGRESS  # Should be IN_PROGRESS
    assert original_game.current_player() == Player.X  # Should start with X again
    assert original_game.winner() is None  # No winner should be present