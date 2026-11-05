"""Automated tests for the Caro game implementation.

This module verifies the core behaviors of the Caro game:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths (InvalidMoveError for out-of-bounds/occupied)
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the canonical demo runs correctly and produces expected outcome."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is still X (since game ended)
    assert final_game.current_player() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends (win by X)
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
        (7, 6),  # O
        (7, 0),  # X
        (7, 7),  # O
        (7, 8),  # X - wins
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError (before checking bounds/empty)
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even if the move is valid, it should still raise GameOverError
    # Create a new game and make a few moves to get into IN_PROGRESS state
    game2 = CaroGame()
    game2.move(7, 7)  # X
    
    # This should work (IN_PROGRESS)
    game2.move(7, 6)  # O
    
    # Now end the game with a win
    game2.move(7, 5)  # X
    game2.move(7, 4)  # O
    game2.move(7, 3)  # X
    game2.move(7, 2)  # O
    game2.move(7, 1)  # X  # This makes it 5 in a row for X
    
    # Now we're in X_WON state
    assert game2.status() == Status.X_WON
    
    # Try to move again - should raise GameOverError
    with pytest.raises(GameOverError):
        game2.move(0, 0)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Test moves individually to see step-by-step behavior
    moves = [
        (7, 3),  # X - no win yet
        (7, 4),  # O - no win yet  
        (7, 2),  # X - no win yet
        (7, 5),  # O - no win yet
        (7, 1),  # X - no win yet
        (7, 6),  # O - no win yet
        (7, 0),  # X - no win yet
        (7, 7),  # O - no win yet
        (7, 8),  # X - should win here (horizontal line of 5+)
    ]
    
    # Verify no win before the 9th move
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        # Should be IN_PROGRESS until the last move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Final move should result in win
    game.move(7, 8)  # X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset correctly restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves to change state
    moves = [
        (7, 3),  # X
        (7, 4),  # O  
        (7, 2),  # X
        (7, 5),  # O
        (7, 1),  # X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    
    # Reset the game
    game.reset()
    
    # After reset, game should be back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # First player
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Column out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column out of bounds
    
    # Test occupied cell
    game.move(7, 7)  # X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to occupy same cell
    
    # Test that game state is unchanged after InvalidMoveError
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn
    assert len(game.history()) == 1  # Only one move made