"""Test suite for the Caro game main execution and core behavior."""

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
    
    # Verify the last move was made by X
    assert game.history()[-1].player == Player.X
    
    # Verify board reflects the final state
    board_state = game.board()
    assert board_state[7][8] == Player.X  # Last move
    assert board_state[7][7] == Player.O  # Previous move
    assert board_state[7][0] == Player.X  # First move in winning sequence


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should end in X_WON after 9 moves
    
    # Attempting to make another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    # Test occupied cell move
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite
    
    # Game state should remain unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # The moves that lead to a horizontal win for X
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - this completes the 5-in-a-row
    ]
    
    # Execute moves one by one and verify intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # For first 8 moves, game should still be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
            
        # On 9th move, X should win
        if i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
    
    # Final verification
    assert len(game.history()) == 9
    assert game.history()[-1].player == Player.X
    assert game.history()[-1].row == 7
    assert game.history()[-1].col == 8


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with canonical sequence
    game = run_demo()
    
    # Verify it's in a finished state
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1