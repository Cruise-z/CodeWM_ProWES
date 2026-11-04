"""
Tests for the Caro game main entrypoint and core functionalities.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- The canonical nine-move sequence results in X_WIN
- Validation precedence: GameOverError before other checks
- Invalid move detection for out-of-bounds and occupied cells
- Reset functionality restores game to initial state
- Proper error raising for invalid moves and post-game attempts
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime wiring works and demonstrates X_WIN after nine moves."""
    # Import and execute the main demo function
    demo_game = run_demo()
    
    # Verify final status is X_WON
    assert demo_game.status() == Status.X_WON
    
    # Verify exactly nine moves were made
    assert len(demo_game.history()) == 9
    
    # Verify the winner is Player X
    assert demo_game.winner() == Player.X


def test_validation_precedenceGameOverError_first():
    """Test that GameOverError is raised before any other validation checks."""
    # Start a game and play until it ends
    game = CaroGame()
    # Play the first move to get into progress state
    game.move(7, 0)
    # Now play the full sequence to win
    for i in range(1, 9):
        if i % 2 == 1:
            game.move(7, i)  # Player O moves
        else:
            game.move(7, i)  # Player X moves
    
    # At this point, player X should have won, so game is over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)


def test_validation_precedence_invalid_moves():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    # Start a game
    game = CaroGame()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds
    
    # Try to make a move on an already occupied space - should raise InvalidMoveError
    # Make first move
    game.move(7, 0)
    # Try to make same move again - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)
        
    # Confirm the board hasn't changed
    assert game.board()[7][0] == Player.X
    assert game.board()[7][1] is None
    
    # Confirm the state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    

def test_canonical_win_behavior():
    """Test the exact nine-move sequence leads to win only at ninth move."""
    # Start a game
    game = CaroGame()
    
    # Verify game is in initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0

    # Sequentially make moves 1-8 and verify no win
    for i in range(1, 9):
        if i % 2 == 1:
            game.move(7, i)  # Player O moves
        else:
            game.move(7, i)  # Player X moves
        
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i
    
    # Now make ninth move - should result in win
    # Note: This is the exact sequence from main.py
    game.move(7, 8)  # Player X at (7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify history details
    hist = game.history()
    assert hist[0].row == 7 and hist[0].col == 0 and hist[0].player == Player.X
    assert hist[8].row == 7 and hist[8].col == 8 and hist[8].player == Player.X

    
def test_reset_behavior():
    """Test that reset restores the board to initial clean state."""
    # Start a game and play through a few turns
    game = CaroGame()
    game.move(7, 0)  # X move
    game.move(7, 1)  # O move
    game.move(7, 2)  # X move
    # Verify game is in process
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Next is O
    assert game.board()[7][0] == Player.X
    assert game.board()[7][1] == Player.O
    assert game.board()[7][2] == Player.X

    # Now call reset
    game.reset()

    # Verify game is now back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Back to X as first player
    assert game.winner() is None
    # Verify entire board is cleared
    for row in range(15):
        for col in range(15):
            assert game.board()[row][col] is None