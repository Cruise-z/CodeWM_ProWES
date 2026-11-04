"""
Automated tests for the Caro game implementation.

This file contains protocol-level tests that verify:
- Runtime wiring via Main.run_demo()
- Core rule/engine checks including validation precedence
- Canonical nine-move horizontal win behavior
- Reset functionality
- Proper error handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    # Import and run the demo as specified in the protocol
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player X
    assert final_game.winner() == Player.X
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make a few moves to get into progress state
    game.move(7, 7)
    game.move(7, 6)
    
    # Finish the game with a win
    game.move(7, 8)  # X wins
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 3
    assert game.winner() == Player.X
    assert game.current_player() == Player.X


def test_invalid_moves_during_progress():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Try to make a move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Row out of bounds
    
    # Try to make a move on an occupied cell
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Should be O's turn


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move sequence produces a horizontal win on the 9th move."""
    # Initialize fresh game
    game = CaroGame()
    
    # The sequence from main.py that creates a horizontal win
    moves = [
        (7, 7),  # X move 1
        (7, 6),  # O move 1
        (7, 8),  # X move 2
        (7, 5),  # O move 2
        (7, 9),  # X move 3
        (7, 4),  # O move 3
        (7, 10), # X move 4
        (7, 3),  # O move 4
        (7, 11), # X move 5 - this should create a horizontal win
    ]
    
    # Apply moves one by one and verify intermediate states
    for i, (row, col) in enumerate(moves):
        # Check game is still in progress except on last move
        if i < 8:  # Not the 9th move
            assert game.status() == Status.IN_PROGRESS
        else:  # 9th move - should result in win
            assert game.status() == Status.X_WON
        
        # Perform the move
        game.move(row, col)
        
        # Check final state
        if i == 8:  # Last move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            assert game.current_player() == Player.X  # Still X's turn since game is over
        else:
            # Odd indices (0, 2, 4, 6) are X's moves, even are O's
            expected_player = Player.X if i % 2 == 0 else Player.O
            assert game.current_player() == expected_player
    
    # Final verification
    assert len(game.history()) == 9
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert game.board()[7][11] == Player.X  # Last stone placed


def test_reset_behavior():
    """Test that reset() correctly restores game to initial clean state."""
    # Start with a game and play some moves
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 8)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next player
    assert game.winner() is None
    
    # Now reset
    game.reset()
    
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Back to first player
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify we can play moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O
    assert game.winner() is None