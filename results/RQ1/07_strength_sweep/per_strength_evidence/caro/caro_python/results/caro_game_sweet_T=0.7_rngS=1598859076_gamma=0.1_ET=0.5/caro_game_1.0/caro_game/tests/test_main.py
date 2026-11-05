"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board shows a win for X
    board_state = game.board()
    # Check that the winning line (horizontal) is properly marked
    for col in range(1, 6):  # Columns 1 through 5 (0-indexed)
        assert board_state[7][col] == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 5)
    
    # Try to make another move while game is still in progress - should work
    game.move(7, 6)
    
    # Try to make a move after game has ended - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 7)
    
    # Reset the game
    game.reset()
    
    # Try to make an out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Out of bounds
    
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    game.move(7, 5)
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Already occupied


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Sequence that should result in a horizontal win for X on the 9th move
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 4),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 2),  # X
        (7, 9),  # O
        (7, 1),  # X - should win here
    ]
    
    # Execute moves one by one and check intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress until the 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # The 9th move should result in a win for X
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 5)
    game.move(7, 6)
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None