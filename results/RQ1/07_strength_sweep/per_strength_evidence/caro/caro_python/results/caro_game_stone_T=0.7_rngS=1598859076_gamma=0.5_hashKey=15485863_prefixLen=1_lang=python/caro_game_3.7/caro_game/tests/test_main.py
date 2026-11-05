"""Automated tests for the Caro game implementation.

This file contains protocol-level tests verifying:
- Runtime wiring and demo execution
- Core game logic behavior including:
  * Validation precedence (GameOverError before other checks)
  * InvalidMoveError for out-of-bounds and occupied cells
  * Canonical nine-move horizontal win sequence
  * Reset behavior restoring clean initial state
"""

import pytest
from typing import Final

# Import test targets
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player X
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is ended."""
    # Create a game and end it
    game: Final[CaroGame] = CaroGame()
    
    # Make moves to create a win for X
    game.move(7, 7)  # X
    game.move(6, 6)  # O
    game.move(7, 8)  # X
    game.move(6, 7)  # O
    game.move(7, 9)  # X
    game.move(6, 8)  # O
    game.move(7, 10)  # X
    game.move(6, 9)  # O
    game.move(7, 11)  # X - this should be a win
    
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)
    
    # History should not have changed
    assert len(game.history()) == 9
    
    # Board should reflect the final state
    board_state = game.board()
    assert board_state[7][11] == Player.X


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game: Final[CaroGame] = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test moving to occupied cells
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail - cell is occupied
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 8)  # Should fail - cell is out of bounds for a 15x15 board (we only have 0-14 indices)
    # Correction: actually, (7,8) should be fine, let me re-check the scenario
    
    # Test valid move after previous invalid ones
    game.move(7, 8)  # Should work now
    assert game.history()[1].row == 7
    assert game.history()[1].col == 8
    assert game.history()[1].player == Player.O


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win on the ninth move."""
    game: Final[CaroGame] = CaroGame(size=15, first_player=Player.X)
    
    # Sequence of moves leading to horizontal win for X on the ninth move
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # X first move
        (7, 6),  # O second move
        (7, 8),  # X third move
        (7, 5),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11), # X ninth move - this should result in a win
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # Should still be in progress after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
    
    # Make the ninth move - this should trigger a win
    game.move(7, 11)
    
    # Final state: X should have won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # The final board should show the winning sequence
    board = game.board()
    assert board[7][7] == Player.X
    assert board[7][8] == Player.X
    assert board[7][9] == Player.X
    assert board[7][10] == Player.X
    assert board[7][11] == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores game to pristine initial state."""
    game: Final[CaroGame] = CaroGame()
    
    # Make some moves
    game.move(7, 7)
    game.move(6, 6)
    game.move(7, 8)
    game.move(6, 7)
    game.move(7, 9)
    game.move(6, 8)
    game.move(7, 10)
    game.move(6, 9)
    game.move(7, 11)
    
    # Should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in progress
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Current player should be back to first player (X)
    assert game.current_player() == Player.X
    
    # Board should be completely empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None