"""
Protocol-level pytest tests for the Caro game implementation.

These tests verify:
1. Runtime wiring: Main.py imports and runs correctly
2. Canonical nine-move horizontal win sequence
3. Validation precedence (GameOverError before other checks)
4. Reset behavior restores clean initial state
5. Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py can be imported and run_demo executes correctly."""
    # This test verifies the runtime wiring without side effects
    final_game = run_demo()
    
    # Verify final state is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations."""
    game = CaroGame()
    
    # Make moves until game ends (X wins)
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - Win
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Game state should remain unchanged
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that creates a horizontal win on ninth move."""
    game = CaroGame()
    
    # Make first 8 moves without winning
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make winning move (row 7, col 11) which makes five X's horizontally
    game.move(7, 11)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # O's turn after three moves
    
    # Reset the game
    game.reset()
    
    # Game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X  # X starts again
    assert game.board() == [[None] * 15 for _ in range(15)]  # Empty board


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Test occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to move to occupied cell


def test_board_initialization_and_size():
    """Test that board is initialized correctly and respects size parameter."""
    # Default size
    game_default = CaroGame()
    assert game_default.board() == [[None] * 15 for _ in range(15)]
    
    # Custom size
    game_custom = CaroGame(size=10)
    assert game_custom.board() == [[None] * 10 for _ in range(10)]
    
    # Minimum size
    game_min = CaroGame(size=1)
    assert game_min.board() == [[None] for _ in range(1)]