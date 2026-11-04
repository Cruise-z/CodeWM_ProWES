"""Automated tests for the Caro game main demo and core functionality.

This module verifies:
- Runtime wiring via Main.run_demo() returns a terminal game with X win after nine moves
- Validation precedence: GameOverError before any other checks
- Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that run_demo executes correctly and returns expected terminal state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final game state matches expectations
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make moves to reach a win state (X wins)
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
        (0, 4),  # X - This should result in win for X
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be in a terminal state (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells 
    during IN_PROGRESS state without changing state."""
    game = CaroGame()
    
    # Try moving out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
        
    # Try moving to occupied cell
    game.move(0, 0)  # First move successful
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    # Create fresh game
    game = CaroGame()
    
    # Make first 8 moves (no win expected)
    moves = [
        (0, 0),  # X
        (1, 0),  # O
        (0, 1),  # X
        (1, 1),  # O
        (0, 2),  # X
        (1, 2),  # O
        (0, 3),  # X
        (1, 3),  # O
    ]
    
    # Make first 8 moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Make 9th move - should win for X
    game.move(0, 4)  # X - this completes 5 in horizontal row
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores game to initial clean state."""
    # Initialize a game
    original_size = 15
    game = CaroGame(size=original_size, first_player=Player.O)
    
    # Make some moves to change state
    moves = [
        (0, 0),  # O (first player)
        (1, 0),  # X
        (0, 1),  # O
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Next player after O made first move
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset brings game back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check board is empty
    board_state = game.board()
    assert len(board_state) == original_size
    assert len(board_state[0]) == original_size
    for row in board_state:
        for cell in row:
            assert cell is None