"""
Tests for the Caro game's Main.py module and its core functionalities.

This file contains pytest tests that verify:
- Runtime wiring: Main can be imported and runs the demo correctly
- Canonical nine-move sequence results in X_WIN
- Proper validation precedence (GameOverError before other checks)
- Invalid move detection for out-of-bounds and occupied cells
- Reset functionality restores game to initial state
- Correct GameOverError is thrown after game ends
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that importing and running Main produces expected final state."""
    # Import and execute demo
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify exactly 9 moves have been made
    assert len(game.history()) == 9
    
    # Verify winner is Player X
    assert game.winner() == Player.X
    
    # Verify current player is still X (since the game ended)
    assert game.current_player() == Player.X
    
    
def test_validation_precedenceGameOverBeforeOtherChecks():
    """Test that GameOverError is raised before any other validation checks."""
    # Start a game and play until it ends
    game = CaroGame()
    # Play 9 moves to get X to win
    for i, (row, col) in enumerate([
        (7, 5), (7, 6), (7, 7), (7, 8),
        (7, 9), (7, 10), (7, 11), (7, 12), (7, 13)
    ]):
        game.move(row, col)
        
    # At this point, Game should be won
    assert game.status() == Status.X_WON
    
    # Try to make a move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(1, 1)
        
    # The game state should not have changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_validation_precedenceOutOfBounds():
    """Test that InvalidMoveError is properly raised for out-of-bounds move on an IN_PROGRESS game.""" 
    # Start a game
    game = CaroGame()
    
    # Try to make an illegal, out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Row 15 is out of bounds on 15 x 15 board
        
    # Also try negative index
    with pytest.raises(InvalidMoveError): 
        game.move(-1, 5)
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    

def test_validation_precedenceOccupied():
    """Test that InvalidMoveError is properly raised for occupied cells during IN_PROGRESS."""
    # Start a game
    game = CaroGame()
    
    # Make first move to get into play
    game.move(5, 5)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    
    # Try to make a move on an already occupied space
    with pytest.raises(InvalidMoveError): 
        game.move(5, 5)  # Already filled
    
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    

def test_canonical_horizontal_win():
    """Test the exact nine-step sequence leads to X_WIN only at step 9."""
    # Start fresh game
    game = CaroGame()
    
    # These 9 moves make a horizontal line with X
    move_sequence = [
        (7, 5),
        (7, 6),
        (7, 7),
        (7, 8),
        (7, 9),
        (7, 10),
        (7, 11),
        (7, 12),
        (7, 13)
    ]
        
    # Check each move along sequence
    for idx, (row, col) in enumerate(move_sequence):
        # For first 8 moves, should stay as IN_PROGRESS
        if idx < 8:
            assert game.status() == Status.IN_PROGRESS
            game.move(row, col)
            assert game.status() == Status.IN_PROGRESS
        # On 9th move, should result in win for X
        else:
            game.move(row, col)
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            return  

    
def test_game_reset():
    """Test that reset() clears and resets game state correctly."""
    # Start a game
    original_game = CaroGame()
    
    # Apply moves to make a game state
    original_game.move(5, 5)
    original_game.move(6, 5)
    original_game.move(6, 7)
    original_game.move(6, 9)
    original_game.move(6, 11)
    original_game.move(6, 13)
    original_game.move(6, 14)
    original_game.move(5, 14)
    original_game.move(5, 13)
    # Last one causes X Win
    
    # Save before resetting
    pre_state_BOARD = original_game.board()
    pre_state_HISTORY = original_game.history()
    pre_state_WINNER = original_game.winner()
    pre_state_CURPLAYER = original_game.current_player()
        
    # Now call reset
    original_game.reset()

    # Check reset values
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert original_game.current_player() == Player.X  # Default for reset
    assert len(original_game.history()) == 0

    # Board check
    empty_BOARD = [[None]*15 for _ in range(15)]
    assert original_game.board() == empty_BOARD

    # Verify we didn't have any alias issues
    assert pre_state_BOARD != empty_BOARD
    assert pre_state_HISTORY != [] 
    assert pre_state_WINNER == Player.X
    assert pre_state_CURPLAYER == Player.X
    assert pre_state_CURPLAYER != Player.O
    assert pre_state_CURPLAYER == original_game.current_player()
    

def test_game_over_after_reset():
    """Test that after reset, GameOverError is properly caught when playing after end.""" 
    # Start and reset a game
    g = CaroGame()
    g.reset()

    # Try to make a move - should succeed since game is now IN_PROGRESS
    g.move(5, 5)
    assert g.status() == Status.IN_PROGRESS

    # Now play enough moves to get to win or draw
    g.move(6, 5)
    g.move(6, 7)
    g.move(6, 9)
    g.move(6, 11)
    g.move(6, 13)
    g.move(6, 14)
    g.move(5, 14)
    g.move(5, 13)
    # Final one causes X Win
    
    # Verify game is now won
    assert g.status() == Status.X_WON
    
    # Try to make a move again - should raise GameOverError
    with pytest.raises(GameOverError): 
        g.move(1, 1)
        
    # The state remains won
    assert g.status() == Status.X_WON
    assert g.current_player() == Player.X  # Still last player, not changed due to game end
    assert g.history()[len(g.history())-1].player == Player.X  # Last player in the list is still who caused win
    assert g.history()[len(g.history())-1].row == 5
    assert g.history()[len(g.history())-1].col == 13