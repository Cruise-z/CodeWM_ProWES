"""Automated tests for the Caro game implementation.

This module verifies the core functionality of the Caro game including:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the board shows the correct pattern
    board_state = final_game.board()
    # Check that the winning line is properly placed
    for col in range(3, 8):  # Columns 3 through 7
        assert board_state[7][col] == Player.X
    
    # Verify no other cells are occupied in the winning row
    for col in range(3, 8):
        if col not in [3, 4, 5, 6, 7]:  # Only positions 3-7 should have X
            assert board_state[7][col] is None
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (game is over)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win condition
    moves_to_win = [
        (7, 3),  # X
        (6, 3),  # O  
        (7, 4),  # X
        (6, 4),  # O
        (7, 5),  # X
        (6, 5),  # O
        (7, 6),  # X
        (6, 6),  # O
        (7, 7),  # X - wins
    ]
    
    for row, col in moves_to_win:
        game.move(row, col)
    
    # After game ends, any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is valid, it should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 1)
    
    # Game should still be in X_WON state
    assert game.status() == Status.X_WON


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move raises InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Assuming 15x15 board
    
    # Test move on occupied cell raises InvalidMoveError
    game.move(0, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move on same cell
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start fresh game
    game = CaroGame()
    
    # Execute moves step-by-step to verify win detection
    moves = [
        (7, 3),  # X - no win yet
        (6, 3),  # O  
        (7, 4),  # X - no win yet
        (6, 4),  # O
        (7, 5),  # X - no win yet
        (6, 5),  # O
        (7, 6),  # X - no win yet
        (6, 6),  # O
        (7, 7),  # X - wins!
    ]
    
    # Check each move and status
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check intermediate statuses
        if i < 8:  # Before last move
            assert game.status() == Status.IN_PROGRESS
        else:  # After last move
            assert game.status() == Status.X_WON
    
    # Final board verification
    board_state = game.board()
    
    # Check X has won horizontally at row 7
    for col in range(3, 8):
        assert board_state[7][col] == Player.X
    
    # Verify no other cells in winning row are occupied
    for col in range(15):
        if col not in [3, 4, 5, 6, 7]:
            assert board_state[7][col] is None
    
    # Verify history has all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make several moves
    moves = [
        (7, 3),  # X
        (6, 3),  # O  
        (7, 4),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset conditions
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]
    
    # Verify we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1