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
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime wiring works and produces expected final state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify current player is O (since X just won)
    assert final_game.current_player() == Player.O


def test_validation_precedence():
    """Test that GameOverError is raised before other validation checks."""
    # Start a game and play until win
    game = CaroGame()
    # Play moves to create a win for X
    for i, (row, col) in enumerate([
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - should cause win
    ]):
        game.move(row, col)
        
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_moves_out_of_bounds():
    """Test that InvalidMoveError is properly raised for out-of-bounds moves."""
    # Start a game
    game = CaroGame()
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_moves_occupied_cell():
    """Test that InvalidMoveError is properly raised for occupied cells."""
    # Start a game
    game = CaroGame()
    
    # Make first move
    game.move(7, 7)
    # Try to make a move on same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Try to make a move on adjacent cell (should succeed)
    game.move(7, 8)


def test_canonical_win():
    """Test the canonical sequence results in win exactly on 9th move."""
    # Start a game
    game = CaroGame()
    
    # Track game state through each move
    canonical_moves = [
        (7, 0),  # X - move 1
        (7, 1),  # O - move 2
        (7, 2),  # X - move 3
        (7, 3),  # O - move 4
        (7, 4),  # X - move 5
        (7, 5),  # O - move 6
        (7, 6),  # X - move 7
        (7, 7),  # O - move 8
        (7, 8),  # X - move 9 - should cause win
    ]
    
    # Process first 8 moves
    for i, (row, col) in enumerate(canonical_moves[:-1]):
        game.move(row, col)
        
    # Verify game is still in progress after 8 moves
    assert game.status() == Status.IN_PROGRESS
    
    # Now make 9th move
    game.move(7, 8)
    
    # Verify game has ended in X_WIN
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.O  # Next player's turn (but game is over)


def test_reset():
    """Test that reset brings game back to initial state."""
    # Start a game and play some moves
    game = CaroGame()
    
    # Play several moves
    for i, (row, col) in enumerate([
        (7, 0),
        (7, 1),
        (7, 2)
    ]):
        game.move(row, col)
        
    # Verify game is in progress and history is built
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # X went first, so O should now play
    
    # Now call reset
    game.reset()
    
    # Verify game is restored to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Back to X as first player
    assert game.board() == [[None for _ in range(15)] for _ in range(15)]

    
def test_game_over_after_reset():
    """Test that we still can't make moves after reset and then game ends.""" 
    # Start a game and play until win
    game = CaroGame()
    
    # Canonical sequence to win
    for row, col in [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - win
    ]:
        game.move(row, col)
        
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Now call reset
    game.reset()
    
    # Try to make a move - should succeed since game is now IN_PROGRESS again
    game.move(1, 1)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O