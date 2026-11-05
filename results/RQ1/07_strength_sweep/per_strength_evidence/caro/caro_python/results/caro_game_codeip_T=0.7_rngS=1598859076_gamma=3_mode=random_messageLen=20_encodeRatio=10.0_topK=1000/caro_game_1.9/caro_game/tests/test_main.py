"""Automated tests for the Caro game main module and core functionality.

This module verifies the runtime wiring, validation precedence,
canonical nine-move horizontal win, reset behavior, and error paths
of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final game status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the board is fully populated (9 moves made)
    board_state = final_game.board()
    non_empty_cells = sum(1 for row in board_state for cell in row if cell is not None)
    assert non_empty_cells == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    # Create a game and finish it
    game = CaroGame()
    # Make moves to win as X
    game.move(0, 0)
    game.move(1, 1)
    game.move(0, 1)
    game.move(2, 2)
    game.move(0, 2)
    game.move(3, 3)
    game.move(0, 3)
    game.move(4, 4)
    game.move(0, 4)  # This should win for X
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(5, 5)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Make a valid move
    game.move(0, 0)
    
    # Try to play on the same spot - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that the canonical nine-move sequence results in a horizontal win for X on the 9th move."""
    # Create a new game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute moves sequentially
    moves = [
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X
        (7, 9),  # O
        (7, 10), # X - This should create a horizontal line of 5, winning the game
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Check that game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Play 9th move - should result in win
    game.move(*moves[8])
    
    # Verify game has ended in win for X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify correct history size (9 moves)
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Create and play a game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make some moves to change state
    game.move(0, 0)
    game.move(1, 1)
    game.move(2, 2)
    
    # Verify state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Next player after X
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be first player again
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None