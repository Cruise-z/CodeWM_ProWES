"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py's run_demo executes correctly and returns expected final state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the current player is still X (since game ended with X winning)
    assert final_game.current_player() == Player.X
    
    # Verify there is a winner
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make a few moves to progress the game
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    
    # End the game with a win for X
    game.move(7, 4)  # X - creates a line of 3
    game.move(7, 3)  # O
    game.move(7, 2)  # X - creates a line of 4
    game.move(7, 1)  # O
    game.move(7, 0)  # X - creates a line of 5, X wins
    
    # Verify game status is now X_WON
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move on occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # These moves correspond to the canonical sequence in Main.py
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - creates horizontal line of 5
    ]
    
    # Execute moves one by one and check intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that we're still in progress until the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # 9th move should result in X winning
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            
    # Final verification
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """Test that reset() restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 5)  # X
    game.move(7, 6)  # O
    game.move(7, 4)  # X - creates a line of 3
    game.move(7, 3)  # O
    
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify that the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)  # X
    assert len(game.history()) == 1
    assert game.current_player() == Player.O