"""Automated tests verifying the runtime wiring and core behaviors of the Caro game.

This module ensures that:
- The canonical nine-move demo runs correctly and produces expected outcomes
- Validation precedence works as specified (GameOverError before other checks)
- InvalidMoveError is properly raised for out-of-bounds and occupied cells
- The canonical nine-move horizontal win sequence works correctly
- Reset behavior properly restores the initial game state
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and results in X_WIN."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Verify the final player was X (since X won)
    assert final_game.current_player() == Player.O  # O's turn would come next if game continued


def test_validation_precedenceGameOverError() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends (win for X)
    moves = [
        (7, 7),  # Move 1: X plays at center
        (7, 6),  # Move 2: O plays left of X
        (7, 8),  # Move 3: X plays right of center
        (7, 5),  # Move 4: O plays further left
        (7, 9),  # Move 5: X plays further right
        (7, 4),  # Move 6: O plays even further left
        (7, 10), # Move 7: X plays even further right
        (7, 3),  # Move 8: O plays leftmost position
        (7, 11)  # Move 9: X plays one spot right of previous, creating a 5-in-a-row
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point the game should be over with X_WIN
    assert game.status() == Status.X_WON
    
    # Try to make another move - this should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Play a move to get into IN_PROGRESS state
    game.move(7, 7)  # X plays at center
    assert game.status() == Status.IN_PROGRESS
    
    # Test out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 7)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Beyond board size row
        
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Beyond board size column
    
    # Test move on occupied cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied by previous move


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact canonical nine-move sequence leading to horizontal X win."""
    game = CaroGame()
    
    # The canonical moves leading to horizontal win for X on the ninth move
    moves = [
        (7, 7),  # Move 1: X plays at center
        (7, 6),  # Move 2: O plays left of X
        (7, 8),  # Move 3: X plays right of center
        (7, 5),  # Move 4: O plays further left
        (7, 9),  # Move 5: X plays further right
        (7, 4),  # Move 6: O plays even further left
        (7, 10), # Move 7: X plays even further right
        (7, 3),  # Move 8: O plays leftmost position
        (7, 11)  # Move 9: X plays one spot right of previous, creating a 5-in-a-row
    ]
    
    # Play first 8 moves, checking that no win occurs
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        # Ensure that history increases with each move
        assert len(game.history()) == i + 1
    
    # Make the ninth move - this should result in X_WIN
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset properly restores the initial game state."""
    game = CaroGame()
    
    # Play a few moves to change the state
    game.move(7, 7)  # X plays at center
    game.move(7, 6)  # O plays left of X
    game.move(7, 8)  # X plays right of center
    
    # Verify game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    
    # Reset the game
    game.reset()
    
    # Verify that game state is back to initial
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Verify that the board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None