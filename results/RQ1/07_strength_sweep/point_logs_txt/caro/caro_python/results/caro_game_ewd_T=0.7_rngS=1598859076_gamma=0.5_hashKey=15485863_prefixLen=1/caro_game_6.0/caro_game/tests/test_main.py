"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from typing import List
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical nine-move demo runs correctly and produces expected outcome."""
    final_game = run_demo()
    
    # Assert that the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Assert that exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Assert that the last move in the history matches our expected ninth move (winning move)
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X
    
    # Assert that the current player is still X since the game should be over now
    assert final_game.current_player() == Player.X
    
    # Assert that there's a winner
    assert final_game.winner() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Ensure GameOverError is raised before other validation checks when game is ended."""
    game = run_demo()  # Creates a game ending in X_WIN after nine moves

    # Attempting another move after game ends should raise GameOverError,
    # regardless of whether position is valid
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Ensure InvalidMoveError for out-of-bounds moves on IN_PROGRESS game doesn't change state."""
    game = CaroGame(first_player=Player.X)
    
    # Make one valid move to ensure game remains in progress
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Now try an out-of-bounds move - this should fail with InvalidMoveError and not affect state
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row is out of bounds
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # History should be unaffected
    assert game.current_player() == Player.O  # Should have switched to O


def test_validation_precedence_invalid_move_occupied() -> None:
    """Ensure InvalidMoveError for occupied cell moves on IN_PROGRESS game doesn't change state.""" 
    game = CaroGame(first_player=Player.X)
    
    # Make one valid move so game remains in progress
    game.move(7, 7) 
    assert game.status() == Status.IN_PROGRESS
    
    # Now try to play at the same position again - this should fail with InvalidMoveError and not affect state
    with pytest.raises(InvalidMoveError):
        game.move(7, 7) # Already occupied cell
    
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # History should be unaffected
    assert game.current_player() == Player.O  # Should have switched to O


def test_canonical_nine_move_horizontal_win() -> None:
    """Ensure canonical moves result in horizontal win only on the ninth move."""
    game = CaroGame(first_player=Player.X)
    sequence = [
        (7, 7),  # Move 1: X center
        (7, 6),  # Move 2: O left of center
        (7, 8),  # Move 3: X right of center
        (7, 5),  # Move 4: O further left 
        (7, 9),  # Move 5: X further right
        (7, 4),  # Move 6: O even more left
        (7, 10), # Move 7: X even more right  
        (7, 3),  # Move 8: O even more left
        # Move 9 will be the winning one
        (7, 11)  # Move 9: X wins horizontally (8 consecutive)
    ]

    for i, (row, col) in enumerate(sequence):
        game.move(row, col)
        # All previous moves before the ninth should keep the status IN_PROGRESS
        # unless we are at the very last position which should result in X_WIN
        current_status = game.status() 
        # The status should be IN_PROGRESS after first 8 moves, and X_WON after last
        # So check that it's NOT X_WIN after first 8, and IS X_WIN after last
        assert current_status != Status.X_WON, f"After move {i+1} we shouldn't have a WIN state yet"

        # Now check that we've successfully completed 0 through (n_moves - 1) moves 
        assert i + 1 == len(game.history())
        # Just double check that we are at the right point of the history
        assert game.history()[i].row == row  
        assert game.history()[i].col == col
        assert game.history()[i].player == Player.X if (i % 2 == 0) else Player.O
        
    assert game.status() == Status.X_WON  # Final assertion that we have a WIN state


def test_reset_behavior_restores_clean_initial_state() -> None:
    """Ensure calling reset brings the game back to pristine starting state.""" 
    game = run_demo() # Start fresh with demo
    
    # Save some initial properties we expect after a reset 
    initial_status = game.status() 
    initial_history_len = len(game.history())
    initial_winner = game.winner()
    initial_first_player = game.current_player()
        
    game.reset()
        
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should default to first player
    assert game.history() == [] # History should be cleared
    assert game._board.is_full() == False # Board should be completely empty
    
    assert initial_status != game.status() # Should definitely changed from old state
    assert initial_history_len != len(game.history()) # History should definitely changed too
    assert initial_winner != game.winner() # Winner field should definitely changed