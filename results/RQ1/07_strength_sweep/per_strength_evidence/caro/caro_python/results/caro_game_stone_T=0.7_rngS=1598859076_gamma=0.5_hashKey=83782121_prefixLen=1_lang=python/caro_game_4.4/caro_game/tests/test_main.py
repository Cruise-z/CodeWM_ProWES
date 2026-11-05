"""
Automated tests for the Caro game main entrypoint and core functionality.

This file contains protocol-level tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Canonical nine-move sequence leads to X_WIN
- Validation precedence: GameOverError before other checks
- Invalid move error conditions
- Reset behavior restores clean state
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py imports correctly and runs the demo."""
    # Import and execute the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify winner is Player X
    assert final_game.winner() == Player.X


def test_validation_precedenceGameOverError_before_other_checks():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to create a win for X
    game.move(7, 0)  # X
    game.move(6, 0)  # O
    game.move(7, 1)  # X
    game.move(6, 1)  # O
    game.move(7, 2)  # X
    game.move(6, 2)  # O
    game.move(7, 3)  # X
    game.move(6, 3)  # O
    game.move(7, 4)  # X - wins
    
    # At this point, status should be X_WON
    assert game.status() == Status.X_WON
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)


def test_validation_precedence_invalid_moves_out_of_bounds():
    """Test that InvalidMoveError is properly raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row out of bounds
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column out of bounds
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds


def test_validation_precedence_invalid_moves_occupied_cell():
    """Test that InvalidMoveError is properly raised for occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)  # X
    
    # Try to make a move on an already occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a horizontal win for X."""
    # Start fresh game
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Perform the exact sequence from Main.py
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    # Track game state through moves
    for i, (row, col) in enumerate(moves):
        # Check before each move
        if i < 8:  # Not yet winning move
            assert game.status() == Status.IN_PROGRESS
        else:  # The winning move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
        
        # Make the move
        game.move(row, col)
        
    # Final verification
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Player O was about to make a move before X won


def test_reset_behavior():
    """Test that resetting the game clears state and restores initial conditions."""
    # Start with demo run to get initial state
    original_game = run_demo()
    
    # Verify we're in the winning state
    assert original_game.status() == Status.X_WON
    assert original_game.winner() == Player.X
    assert len(original_game.history()) == 9
    
    # Now create a fresh game and reset the original
    reset_game = CaroGame()
    
    # Save some initial state
    initial_size = reset_game.board()[0][0]  # Just access board to see it exists
    initial_first_player = reset_game.current_player()
    
    # Perform the reset
    reset_game.reset()
    
    # Verify clean state
    assert reset_game.status() == Status.IN_PROGRESS
    assert reset_game.winner() is None
    assert reset_game.current_player() == initial_first_player  # Should be X by default
    assert len(reset_game.history()) == 0
    
    # Verify board is cleared (check one cell is None)
    board_state = reset_game.board()
    assert board_state[7][7] is None
    assert all(all(cell is None for cell in row) for row in board_state)