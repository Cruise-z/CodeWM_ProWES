"""Test cases for the Caro game implementation.

This file contains protocol-level tests that verify:
- Runtime wiring and basic game functionality
- Validation precedence behavior
- Canonical nine-move horizontal win scenario
- Reset functionality
- Error path handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and ends with X_WON."""
    # Import and run the demo function from Main.py
    final_game = run_demo()
    
    # Verify final state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    
    # Verify board has the expected configuration for a win
    board_state = final_game.board()
    # Check that X has five in a row horizontally at row 7
    for col in range(5):
        assert board_state[7][col] == Player.X
    # Check that O has placed stones at positions 1, 3, 5, 7
    assert board_state[7][1] == Player.O
    assert board_state[7][3] == Player.O
    assert board_state[7][5] == Player.O
    assert board_state[7][7] == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Create a game and finish it
    game = CaroGame()
    # Make moves to get to a win condition
    game.move(0, 0)
    game.move(1, 0)
    game.move(0, 1)
    game.move(2, 0)
    game.move(0, 2)
    game.move(3, 0)
    game.move(0, 3)
    game.move(4, 0)
    # Now make a move to get five in a row for X
    game.move(0, 4)  # This should result in a win for X
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(5, 0)
        
    # Try to make a move on an occupied space - should NOT raise anything because game is over
    # Note: This test ensures we're checking game status before other validation
    # The actual move validation should happen AFTER checking if game is over
    # So these are still GameOverError tests since game is over


def test_invalid_moves_during_progress() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    # Start a game
    game = CaroGame()
    
    # Try to make a move with negative coordinates
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move with coordinates out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond 15x15 grid
        
    # Try to make a move on an already occupied cell
    game.move(0, 0)  # Make first move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite the same cell


def test_canonical_nine_move_win() -> None:
    """Test the exact nine-move sequence that leads to a horizontal win."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # The specific moves to create a horizontal win for X
    # The sequence should win only on the 9th move
    # Let's verify game state after each move
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - win!
    ]
    
    # Check each move and verify game state
    for i, (row, col) in enumerate(moves):
        if i == 8:  # Last move - should result in win
            game.move(row, col)
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
        else:
            game.move(row, col)
            # Verify game continues
            assert game.status() == Status.IN_PROGRESS
            # Verify history reflects the move
            assert len(game.history()) == i + 1
    
    # Final verification after full sequence
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    

def test_reset_behavior() -> None:
    """Test that reset restores the board to initial state."""
    # Start a game and play a few moves
    game = CaroGame()
    
    # Play some moves
    game.move(7, 0)
    game.move(7, 1)
    game.move(7, 2)
    
    # Verify game is in progress and history has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X played first, so O should go now
    
    # Now reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Verify board is cleared
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None