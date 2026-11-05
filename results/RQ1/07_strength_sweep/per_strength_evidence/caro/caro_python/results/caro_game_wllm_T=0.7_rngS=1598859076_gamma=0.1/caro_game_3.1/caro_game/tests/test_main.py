"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player X
    assert game.history()[-1].player == Player.X
    
    # Verify the board state reflects the final move
    board_state = game.board()
    assert board_state[7][2] == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make some valid moves to progress the game
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    
    # At this point, the game should still be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Try to make another move - should succeed
    game.move(7, 2)  # X - would win
    
    # Now the game is over (X won)
    assert game.status() == Status.X_WON
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 11)  # Should raise GameOverError
        
    # Reset the game
    game.reset()
    
    # Now try an invalid move on a fresh game (should still be IN_PROGRESS)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds - should raise InvalidMoveError
        
    # Reset again
    game.reset()
    
    # Try moving to an already occupied cell
    game.move(7, 6)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Already occupied - should raise InvalidMoveError


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    game = CaroGame()
    
    # The canonical sequence that leads to horizontal win
    moves = [
        (7, 6),   # X
        (7, 7),   # O
        (7, 5),   # X
        (7, 8),   # O
        (7, 4),   # X
        (7, 9),   # O
        (7, 3),   # X
        (7, 10),  # O
        (7, 2),   # X - last move completes 5 in a row horizontally
    ]
    
    # Make moves one by one and verify no wins until the last one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that the game state remains in progress until the final move
        if i < 8:  # All moves except the last one
            assert game.status() == Status.IN_PROGRESS
        else:  # Last move should result in a win
            assert game.status() == Status.X_WON
            
    # After the last move, verify the win details
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make a few moves
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            assert board_state[row][col] is None


def test_error_conditions() -> None:
    """Test various error conditions are properly raised."""
    game = CaroGame()
    
    # Test GameOverError when trying to move after game ends
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10)  # O
    game.move(7, 2)  # X - win
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    with pytest.raises(GameOverError):
        game.move(7, 11)  # Trying to move after game is over
        
    # Reset the game
    game.reset()
    
    # Test InvalidMoveError for out-of-bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column
        
    # Reset the game again
    game.reset()
    
    # Test InvalidMoveError for occupied cell
    game.move(7, 6)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Cell already occupied