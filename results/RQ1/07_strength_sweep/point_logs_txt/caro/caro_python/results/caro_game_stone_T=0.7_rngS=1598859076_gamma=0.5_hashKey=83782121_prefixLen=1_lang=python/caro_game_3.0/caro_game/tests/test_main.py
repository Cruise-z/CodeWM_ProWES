"""Test cases for the Caro game implementation.

This file contains protocol-level tests that verify:
- Runtime wiring and basic demo execution
- Core game mechanics like validation precedence
- Canonical nine-move horizontal win scenario
- Reset behavior and error conditions
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and reaches expected state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state is a win for X
    assert final_game.status() == Status.X_WON
    
    # Verify the board has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until win
    game = CaroGame()
    
    # Play the canonical sequence to get X win
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_moves_during_game() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during gameplay."""
    game = CaroGame()
    
    # Try to make a move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move on an already occupied cell
    # First make a valid move
    game.move(0, 0)
    # Then try to overwrite it
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)
        
    # Try to make a move with out-of-bounds column
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Verify game state remains unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win() -> None:
    """Test the exact nine-move sequence leads to X win on ninth move."""
    # Start fresh game
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # The sequence from requirements
    moves = [
        (7, 0),  # X
        (7, 1),  # O  
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - should create horizontal win
    ]
    
    # Check each move doesn't cause premature win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        
        # Should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
    
    # Now make the winning move
    game.move(7, 8)
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Player O should not have played


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    # Start with demo sequence
    game = CaroGame()
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Default first player
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(0, 0)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O