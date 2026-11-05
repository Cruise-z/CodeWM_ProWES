"""Test cases for the main Caro game demo and core functionality.

Tests verify:
- Runtime wiring: imports work and demo executes correctly
- Validation precedence: GameOverError before other checks
- Canonical九 move horizontal win: ninth move triggers victory
- Reset behavior: restores clean initial state
- Error paths: appropriate exceptions for invalid conditions
"""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo():
    """Test that the canonical demo runs correctly and produces expected result."""
    final_game: Final[CaroGame] = run_demo()
    assert final_game.status() == Status.X_WON
    assert final_game.current_player() == Player.O  # Should be O's turn if game ended
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    assert final_game.history()[8].player == Player.X  # Last move by X


def test_validation_precedence():
    """Test that move validation respects strict precedence."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    game.move(7, 0)  # Valid move
    game.move(7, 1)  # Valid move  
    game.move(7, 2)  # Valid move
    game.move(7, 3)  # Valid move
    game.move(7, 4)  # Valid move - now has 5 in horizontal row
    game.move(7, 7)  # Valid, win detected
    assert game.status() == Status.X_WON  # Should now be in X_WIN state
    
    with pytest.raises(GameOverError) as exc_info:
        game.move(7, 8)  # Should fail because game is over
    assert "Game is over" in str(exc_info.value)


def test_canonical_nine_move_horizontal_win():
    """Test that canonical moves create win exactly on ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Make first eight moves - none should result in victory
    for i in range(1, 9):  # Moves 0 through 7
        row, col = 7, i - 1  # These are valid, in-bounds moves
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS  # Still in progress
    
    assert game.status() == Status.IN_PROGRESS  # Should remain in progress
    
    game.move(7, 8)  # Final (ninth) move - this should be the winning one
    assert game.status() == Status.X_WON  # Should now declare X as winner


def test_reset_behavior_restores_clean_start():
    """Ensure calling reset puts board in clean, fresh initial state.""" 
    game: Final[CaroGame] = run_demo()  # Start with demo ending in X win
    assert game.status() == Status.X_WON  # Confirmed end state
    
    game.reset()  # Now reset to beginning
    
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should default to first player
    assert game.history() == []  # History should be cleared
    
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[0])):  # Iterate through all cells
            assert board_snapshot[row][col] is None  # All should be None


def test_move_validation_error_cases():
    """Ensure invalid move attempts raise correct error type and message."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    game.move(7, 0)  # Valid 
    game.move(7, 7)  # Valid 
    game.move(7, 1)  # Valid
    
    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(-1, 0)  # Out of bound row
    assert "Invalid move" in str(exc_info.value)

    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(7, 16)  # Out bound column (too wide)
    assert "Invalid move" in str(exc_info.value)

    with pytest.raises(InvalidMoveError) as exc_info:
        game.move(7, 0)  # Already occupied
    assert "Invalid move" in str(exc_info.value)

    assert game.status() == Status.IN_PROGRESS  # Should not have altered anything
    assert game.move(7, 2)  # Valid again
    assert game.move(7, 3)  # Valid again
    # Continue making valid, in-bounds moves without triggering errors
    for i in range(4, 7):
        game.move(7, i)  # Valid and in bounds
        assert game.status() == Status.IN_PROGRESS  # Still ongoing
        # Make sure we still don't get exceptions here
        assert game.move(7, i+10) == None  # Valid to keep checking
        # Assert that it doesn't crash and can continue playing
        if game.move(7, 7) is None:
            pass  # Just ensuring it doesn't break
        else:
            break
        assert game.move(7, 7) is None  # Should be safe to re-access
        # Continue demonstrating robust handling of sequences
        
    
    for i in range(4, 7):
        game.move(7, i)  # Valid in bounds
        assert game.move(7, i + 0) is None  # Double check valid move
        assert game.move(i, 7) is None  # More varied positions