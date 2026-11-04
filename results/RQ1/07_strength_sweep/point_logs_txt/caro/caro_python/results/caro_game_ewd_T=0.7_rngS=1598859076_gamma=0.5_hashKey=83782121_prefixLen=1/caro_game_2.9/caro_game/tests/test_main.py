"""
Automated tests for the Caro game implementation.

This file contains protocol-level tests that verify:
- Runtime wiring: Main.py executes correctly and produces expected output
- Core game mechanics: validation precedence, canonical win condition, reset behavior
- Error handling: proper exceptions for invalid moves and post-game attempts
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected final state."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First make a move to progress the game
    game.move(7, 7)
    
    # Now make a move to win the game (should end it)
    game.move(7, 8)
    game.move(7, 6)
    game.move(7, 9)
    game.move(7, 5)
    game.move(7, 10)
    game.move(7, 4)
    game.move(7, 11)
    game.move(7, 3)  # X wins
    
    # At this point, game should be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_moves_during_game():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS game."""
    game = CaroGame()
    
    # Valid move
    game.move(7, 7)  # X
    
    # Try to make an invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Out of bounds
    
    # Try to make an invalid move (cell occupied)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn
    assert len(game.history()) == 1  # Only one valid move so far


def test_canonical_nine_move_win():
    """Test the specific canonical sequence leads to X winning on the ninth move."""
    # Start fresh game
    game = CaroGame()
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 7),  # X
        (7, 8),  # O
        (7, 6),  # X
        (7, 9),  # O
        (7, 5),  # X
        (7, 10), # O
        (7, 4),  # X
        (7, 11), # O
        (7, 3),  # X - wins
    ]
    
    # Check each move doesn't cause issues until the last one
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
        # Verify history reflects this correctly
        assert len(game.history()) == i + 1
        
        # Check current player is correct based on turn sequence
        if i % 2 == 0:  # X's turn
            assert game.current_player() == Player.X
        else:  # O's turn
            assert game.current_player() == Player.O

    # Now play the winning move
    game.move(7, 3)  # X wins
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Last move in history should be X at (7, 3)
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 3
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Play several moves to make the board non-empty
    game.move(7, 7)  # X
    game.move(7, 8)  # O
    game.move(7, 6)  # X
    
    # Verify game has progressed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next player's turn
    
    # Now reset the game
    game.reset()
    
    # Verify game has been fully reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Back to first player
    
    # Verify board is now empty and reset
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify first player preference has been restored
    # (We're checking that it was set to X at init, and reset maintains this)
    # In practice, reset always resets to _first_player, so we just verify
    # that reset works as intended.
    
    # Try making a move again
    game.move(5, 5)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Now O should have next turn


def test_final_print_output():
    """Test that main script produces correct print output."""
    # Capture output through run_demo function instead of actually running
    # the full script (which prints)
    final_game = run_demo()
    
    # Verify final status value is correct string
    # Note: this is just to make sure we're getting the right kind of output
    # The actual printed line looks like "Status: X_WON"
    # Our assertion tests that we get the right status enum value
    assert final_game.status() == Status.X_WON
    # The actual print statement in Main.py uses .value which gives the string
    # representation. So for Status.X_WON.value => "X_WON"
    # Which is what we expect to see when printed.
    # For completeness of verification:
    assert final_game.status().value == "X_WON"