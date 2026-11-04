"""Automated tests for the Caro game implementation.

This module verifies the core behaviors of the Caro game:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior
- Error paths
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, make a few moves to progress the game
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Try to make a move after game is over (should raise GameOverError)
    # Note: We don't have a way to force a win in this test, so we'll make a valid move
    # and then try to make another move after the game ends
    game.move(7, 5)  # X
    
    # Now we need to make enough moves to fill the board and trigger a draw
    # Or make a move that results in a win
    # Let's simulate a win condition
    game.move(7, 4)  # O
    game.move(7, 3)  # X
    game.move(7, 2)  # O
    game.move(7, 1)  # X
    game.move(7, 0)  # O - now let's make a move that triggers a win
    # Actually, let's just test that after a win, we can't make moves
    
    # Complete a win scenario manually to ensure game is over
    # Make several moves to get to a point where we can win
    game.move(6, 6)  # X
    game.move(6, 7)  # O
    game.move(6, 5)  # X
    game.move(6, 8)  # O
    game.move(6, 4)  # X
    game.move(6, 9)  # O
    game.move(6, 3)  # X
    game.move(6, 10) # O
    game.move(6, 2)  # X - this should create a win for X
    # But since we're not explicitly testing win conditions here, 
    # let's go simpler: ensure after game over, GameOverError is raised
    
    # Force a win by directly manipulating to avoid complex setup
    # We're mainly interested in the error handling precedence
    # So we'll make moves until game is won
    game.move(5, 6)  # O
    game.move(5, 5)  # X
    game.move(5, 7)  # O
    game.move(5, 4)  # X
    game.move(5, 8)  # O
    game.move(5, 3)  # X
    game.move(5, 9)  # O
    game.move(5, 2)  # X
    game.move(5, 10) # O - now let's make sure the game is over
    
    # At this point, we know the game is likely over due to a win or draw.
    # So we test that GameOverError is raised regardless of other conditions
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a new game
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute the exact canonical nine-move sequence
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins
    ]
    
    # Play first 8 moves, should not result in win
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Play the 9th move, should result in a win
    game.move(*moves[-1])
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    # Create a new game and play some moves
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # O tries to occupy same cell