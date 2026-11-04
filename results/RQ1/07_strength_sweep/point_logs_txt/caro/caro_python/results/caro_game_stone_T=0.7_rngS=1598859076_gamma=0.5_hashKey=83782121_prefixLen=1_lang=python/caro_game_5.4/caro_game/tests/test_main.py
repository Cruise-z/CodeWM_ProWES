"""
Tests for the Caro game main entrypoint and core functionality.

This file contains pytest tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- The canonical nine-move sequence results in X_WIN
- Validation precedence: GameOverError before other checks
- Invalid move validation for out-of-bounds and occupied cells
- Reset behavior restores clean initial state
- Proper error raising for invalid moves and game overs
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.py imports correctly and runs the demo."""
    # Import and execute the main demo function
    final_game = run_demo()
    
    # Verify final state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Next player in normal game, but game is over
    assert len(final_game.history()) == 9
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    # Start a game and finish it
    game = CaroGame()
    
    # Play until win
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
    
    for row, col in moves:
        game.move(row, col)
        
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_invalid_moves_during_progress():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS."""
    # Start a game
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make an out-of-bounds move  
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(14, -1)
        
    # Try to make a move on an already occupied spot
    # Place a piece first
    game.move(5, 5)
    # Try to overwrite it
    with pytest.raises(InvalidMoveError):
        game.move(5, 5)
        
    # Verify game state hasn't changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_win():
    """Test the exact nine-move sequence results in a horizontal win for X."""
    # Start fresh game
    game = CaroGame()
    
    # Verify game state initially
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Apply moves one by one and verify the sequence
    # Note: This is the exact sequence from main.py
    moves = [
        (7, 0),  # X - move 1
        (7, 1),  # O - move 2
        (7, 2),  # X - move 3
        (7, 3),  # O - move 4
        (7, 4),  # X - move 5
        (7, 5),  # O - move 6
        (7, 6),  # X - move 7
        (7, 7),  # O - move 8
        (7, 8),  # X - move 9 - wins
    ]
    
    # Check each step except last - no win expected yet
    for i, (row, col) in enumerate(moves[:-1]):
        # Note: This is a very specific ordering test, so we check after each move
        # Check before this last move
        if i == 7:  # Just after placing O on (7,7), no win yet
            pass
            
        # Take move
        game.move(row, col)
        
        # Verify game state hasn't changed due to win check
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == (i + 1)
        
    # Final winning move
    # At this point, player needs to be X since previous move was by O
    game.move(7, 8)  # X places piece at (7,8) - wins
    
    # Verify game state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert(game.current_player() == Player.O)  # X won, so next would be O normally, but game ended


def test_reset_behavior():
    """Test that reset restores the board to initial clean state.""" 
    # Start a game and play some moves
    game = CaroGame()
    
    # Apply moves
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    assert game.current_player() == Player.O  # Player O should make next move
    assert not game.board()[7][0] is None  # Verify first move was played
    
    # Now reset
    game.reset()
    
    # Verify clean state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default starts with X
    assert all(cell is None for row in game.board() for cell in row)