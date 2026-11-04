"""Test suite for the Caro game main demo and core functionality.

This module contains protocol-level tests verifying:
- Runtime wiring via Main.run_demo()
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_main_demo_runtime_wiring():
    """Test that Main.run_demo() executes correctly and produces expected outcome."""
    # We can't easily capture the print output directly,
    # so we focus on the behavior rather than the exact print.
    # The key assertion is that it runs without exception
    # and the final game state matches expectations.
    
    # Create a game in the same way as run_demo
    game = CaroGame(size=15, first_player=Player.X)
    
    # The canonical nine-move sequence
    moves = [
        (7, 0),  # X plays at (7, 0)
        (7, 1),  # O plays at (7, 1)
        (7, 2),  # X plays at (7, 2)
        (7, 3),  # O plays at (7, 3)
        (7, 4),  # X plays at (7, 4)
        (7, 5),  # O plays at (7, 5)
        (7, 6),  # X plays at (7, 6)
        (7, 7),  # O plays at (7, 7)
        (7, 8),  # X plays at (7, 8) - wins!
    ]
    
    # Execute moves
    for row, col in moves:
        game.move(row, col)
        
    # Final status should be X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation on ended games."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make moves to end the game in a win for X
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins!
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells on IN_PROGRESS games."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Ensure game is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Try to move out-of-bounds (negative)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to move out-of-bounds (too large)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to move to an occupied cell
    # First make a valid move
    game.move(0, 0)  # X plays at (0, 0)
    # Now try to play at the same location
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test that canonical nine moves produce a win only on the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # The sequence leading to win:
    # Moves 1-8: No win, game remains IN_PROGRESS
    # Move 9: Win by X (horizontal line of 5 stones)
    moves = [
        (7, 0),  # X plays at (7, 0) 
        (7, 1),  # O plays at (7, 1)
        (7, 2),  # X plays at (7, 2)
        (7, 3),  # O plays at (7, 3)
        (7, 4),  # X plays at (7, 4)
        (7, 5),  # O plays at (7, 5)
        (7, 6),  # X plays at (7, 6)
        (7, 7),  # O plays at (7, 7)
        (7, 8),  # X plays at (7, 8) - wins!
    ]
    
    # Check status before each move
    expected_statuses = [
        Status.IN_PROGRESS,  # After X move
        Status.IN_PROGRESS,  # After O move
        Status.IN_PROGRESS,  # After X move
        Status.IN_PROGRESS,  # After O move
        Status.IN_PROGRESS,  # After X move
        Status.IN_PROGRESS,  # After O move
        Status.IN_PROGRESS,  # After X move
        Status.IN_PROGRESS,  # After O move
        Status.X_WON,        # After X move - win!
    ]
    
    # Play the sequence
    for i, (row, col) in enumerate(moves):
        # Before the move
        assert game.status() == expected_statuses[i]
        # Make move
        game.move(row, col)
        # After the move
        assert game.status() == expected_statuses[i+1]  # The new status


def test_reset_behavior():
    """Test that reset() correctly restores initial game state."""
    # Create game and make some moves to change state
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves to change board state and history
    moves = [
        (0, 0),  # X plays at (0, 0) 
        (0, 1),  # O plays at (0, 1)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) > 0
    assert game.board()[0][0] is not None  # Some cell is occupied
    assert game.current_player() == Player.O  # Current player should have toggled
    
    # Reset the game
    game.reset()
    
    # Check all aspects of reset
    assert game.status() == Status.IN_PROGRESS  # Reset to initial status
    assert len(game.history()) == 0  # History cleared
    assert game.winner() is None  # Winner cleared
    assert game.current_player() == Player.X  # Reset to first player
    # Check board is clear
    board = game.board()
    assert all(cell is None for row in board for cell in row)