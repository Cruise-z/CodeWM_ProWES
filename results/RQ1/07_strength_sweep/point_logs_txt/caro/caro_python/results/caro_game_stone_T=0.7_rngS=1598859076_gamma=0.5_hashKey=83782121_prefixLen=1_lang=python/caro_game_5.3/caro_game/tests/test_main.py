"""
Tests for the Caro game main entrypoint and core functionality.

This file contains protocol-level tests that verify:
- Runtime wiring: Main.py executes correctly and produces expected output
- Core rule behavior: Canonical nine-move sequence results in X_WIN
- Validation precedence: GameOverError raised before other checks
- Reset behavior: Game properly resets to initial state
- Error paths: Invalid moves raise appropriate exceptions
"""

import pytest
from typing import Any

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.py runtime wiring works as expected."""
    # Import and run the demo as Main.py does
    final_game = run_demo()
    
    # Verify final state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    # Verify final board has X at positions (7, 0) through (7, 8)
    board_state = final_game.board()
    for col in range(9):
        assert board_state[7][col] == Player.X
    # Verify other positions are empty
    for row in range(15):
        for col in range(15):
            if row != 7 or col < 0 or col > 8:
                assert board_state[row][col] is None


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    # Start a game
    game = CaroGame()
    
    # Complete moves until win
    moves = [
        (7, 0), (7, 1),
        (7, 2), (7, 3),
        (7, 4), (7, 5),
        (7, 6), (7, 7),
        (7, 8)  # X wins
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make a move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Try to make a move at an illegal location (should not get to bound check)
    # due to game being over
    with pytest.raises(GameOverError):
        game.move(20, 0)  # Out of bounds, but should raise GameOverError first
    
    # Verify game state didn't change
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_canonical_nine_move_win() -> None:
    """Test the exact nine-move sequence results in X_WIN."""
    # Start fresh game
    game = CaroGame()
    
    # Apply moves sequentially and verify intermediate steps
    # Note: The pattern is horizontal, so we're checking that 
    # no win happens before step 9, and only at step 9
    moves = [
        (7, 0),  # X plays at row 7, column 0
        (7, 1),  # O plays at row 7, column 1  
        (7, 2),  # X plays at row 7, column 2
        (7, 3),  # O plays at row 7, column 3
        (7, 4),  # X plays at row 7, column 4
        (7, 5),  # O plays at row 7, column 5
        (7, 6),  # X plays at row 7, column 6
        (7, 7),  # O plays at row 7, column 7
        (7, 8),  # X plays at row 7, column 8 - wins with horizontal line
    ]
    # Check each move doesn't cause premature win
    for idx, (row, col) in enumerate(moves[:-1]):  # Exclude last move
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        # Apply move
        game.move(row, col)
        
    # Final move - should result in win
    # Check game is still IN_PROGRESS before last move
    assert game.status() == Status.IN_PROGRESS
    # Apply winning move
    game.move(7, 8)
    # Verify game is now won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # Verify history is full
    assert len(game.history()) == 9
    # Verify final board has correct pattern
    board_state = game.board()
    for col in range(9):
        assert board_state[7][col] == Player.X


def test_reset_behavior() -> None:
    """Test that reset() returns game to clean state."""
    # Start a game and play some moves
    original_moves = [
        (7, 0), (7, 1),
        (7, 2), (7, 3),
    ]
    # Start fresh game
    game = CaroGame()
    for row, col in original_moves:
        game.move(row, col)
        
    # Verify game state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 4
    assert game.current_player() == Player.O  # X played first, so O's turn

    # Now call reset
    game.reset()

    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Restored
    
    # Verify board is cleared
    board_state = game.board()
    for row in range(15):
        for col in range(15):
            assert board_state[row][col] is None

    # Verify we can continue from start
    # Player X's next turn
    game.move(1, 1)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_out_of_bounds_move() -> None:
    """Test that making an out-of-bounds move raises InvalidMoveError."""
    # Start fresh game
    game = CaroGame()
    
    # Try to make an illegal move (out of bounds)
    with pytest.raises(InvalidMoveError):
        # Row -1 is out of bounds for a 15x15 grid (0-14)
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError): 
        # Column 15 is out of bounds for a 15x15 grid (0-14)
        game.move(0, 15)
        
    with pytest.raises(InvalidMoveError):
        # Row 15 is out of bounds
        game.move(15, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0

    
def test_occupied_cell_move() -> None:
    """Test that making a move on an already occupied cell raises InvalidMoveError.""" 
    # Start fresh game
    game = CaroGame()
        
    # Make first move
    game.move(7, 7)
    # Verify X has played
    assert game.current_player() == Player.O  # Next player's turn  
    
    # Try to make a move on same cell - should fail
    with pytest.raises(InvalidMoveError):
        # Try to overwrite X's spot
        game.move(7, 7)
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Still O's turn
    
    # Try another position that's also already occupied
    with pytest.raises(InvalidMoveError): 
        # Try to overwrite X's spot again
        game.move(1, 1)
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Still O's turn
    # Verify first move is still present
    board_state = game.board()
    assert board_state[7][7] == Player.X
    assert board_state[1][1] is None