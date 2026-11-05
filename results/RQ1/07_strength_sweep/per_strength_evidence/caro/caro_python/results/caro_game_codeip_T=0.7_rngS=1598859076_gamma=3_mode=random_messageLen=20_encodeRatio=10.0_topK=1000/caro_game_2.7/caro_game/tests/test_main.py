"""Automated tests for the Caro game main demo and core functionality.

This module verifies:
- Runtime wiring via Main.run_demo() returns a terminal game with X win after nine moves
- Validation precedence: GameOverError before any other checks
- Canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth
- Reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and produces expected outcome."""
    # Act
    final_game = run_demo()
    
    # Assert
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # O's turn would have been next


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    # Arrange
    game = CaroGame()
    
    # Make moves to end the game
    moves_to_win = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - Win for X
    ]
    for row, col in moves_to_win:
        game.move(row, col)
        
    # Verify game is won
    assert game.status() == Status.X_WON
    
    # Act & Assert: Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    # Arrange
    game = CaroGame()
    
    # Try to make an invalid move out-of-bounds (row -1)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make an invalid move out-of-bounds (column 15)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make an invalid move on an occupied cell
    # Make one valid move to occupy a cell
    game.move(0, 0) 
    # Now try to play at the same location
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence results in a win on the ninth move."""
    # Arrange
    game = CaroGame()
    
    # Sequence that leads to a horizontal win by X on the 9th move
    moves = [
        (7, 6),  # X plays at (7,6)
        (7, 7),  # O plays at (7,7)
        (7, 5),  # X plays at (7,5)
        (7, 8),  # O plays at (7,8)
        (7, 4),  # X plays at (7,4)
        (7, 9),  # O plays at (7,9)
        (7, 3),  # X plays at (7,3)
        (7, 10), # O plays at (7,10)
        (7, 2),  # X plays at (7,2) - This should win for X
    ]
    
    # Act & Assert: Check each move and verify state transitions
    # First eight moves don't create a win
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        
    # The ninth move should trigger a win
    game.move(moves[8][0], moves[8][1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that resetting the game returns to initial clean state."""
    # Arrange
    initial_game = CaroGame()
    # Make some moves to change the game state
    initial_game.move(0, 0) 
    initial_game.move(1, 1)
    # Now reset
    initial_game.reset()
    
    # Act & Assert: Verify reset brings game back to initial state
    assert initial_game.status() == Status.IN_PROGRESS
    assert initial_game.winner() is None
    assert initial_game.current_player() == Player.X  # First player restored
    assert len(initial_game.history()) == 0
    # Check board is cleared
    board_state = initial_game.board()
    assert all(cell is None for row in board_state for cell in row)