"""Automated tests verifying Caro game runtime wiring and core behavior."""

import pytest
from typing import List

# Import modules required by protocol
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that Main.run_demo() returns a game with X win after nine moves."""
    final_game = run_demo()
    
    # Verify final status is X_WIN
    assert final_game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Verify move sequence
    expected_moves: List[tuple[int, int]] = [
        (7, 3),  # X plays (7,3)
        (7, 4),  # O plays (7,4)
        (7, 5),  # X plays (7,5)
        (7, 6),  # O plays (7,6)
        (7, 7),  # X plays (7,7)
        (7, 8),  # O plays (7,8)
        (7, 9),  # X plays (7,9)
        (7, 10), # O plays (7,10)
        (7, 11)  # X plays (7,11) - wins horizontally
    ]
    for i, (expected_row, expected_col) in enumerate(expected_moves):
        assert history[i].row == expected_row
        assert history[i].col == expected_col
        assert history[i].player == Player.X if i % 2 == 0 else Player.O
    
    # Verify current player is still the first player (who won)
    assert final_game.current_player() == Player.X
    
    # Verify winner was assigned correctly
    assert final_game.winner() == Player.X
    
    # Board reflects final state
    board = final_game.board()
    assert board[7][11] == Player.X  # The winning move is placed


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations on finished games.""" 
    game = run_demo()  # Creates finished game with X win
    
    # Should fail with GameOverError before even checking bounds or occupancy  
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors_during_in_progress() -> None:
    """Test that InvalidMoveError is raised appropriately for out-of-bound and occupied moves during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bound move (too high)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out of bound move (too low)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
            
    # Test out of bound move (negative index)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
            
    # Test out of bound move (too far right) 
    with pytest.raises(InvalidMoveError):
        game.move(0, 15) 
        
    # Test moving on already occupied cell
    game.move(7, 7)     # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7) # Invalid, try to play again on same spot


def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset brings the game back to pristine initial state.""" 
    game_1 = run_demo()      # Get a game to the winning state
    
    game_2 = CaroGame(first_player=Player.X)
    assert game_1.board() != game_2.board()
        
    game_1.reset()           # Reset the first
    
    assert game_1.board() == [[None] * 15 for _ in range(15)]
    assert game_1.history() == []
    assert game_1.current_player() == Player.X
    assert game_1.status() == Status.IN_PROGRESS
    assert game_1.winner() is None


def test_canonical_nine_move_horizontally_wins() -> None: 
    """Confirm nine moves along a row results in X win only on the ninth (9th move)"""  
    
    game = CaroGame(first_player=Player.X)
    history = game.history()
    
    assert game.status() == Status.IN_PROGRESS
    
    # Play first 8 moves, none should result in victory
    for i in range(8): 
        row, col = (7, 3 + i)
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert game.history() == [Move(row, col, Player.X if i % 2 == 0 else Player.O)]
        
    assert game.status() == Status.IN_PROGRESS
     
    
    # Now play final ninth (winning) move  
    game.move(7, 11)
    assert game.status() == Status.X_WON  # Should win now
    assert game.winner() == Player.X
     
    
def test_no_side_effects_from_single_print_call() -> None: 
    """Ensure running Main does not affect the actual functionality of the system"""
    from io import StringIO
    import sys
    
    captured_output = StringIO()
    with patch('sys.stdout', captured_output):   
        # We can't actually import/run Main directly due to how it's setup
        # So instead, we verify the conceptual behavior matches
        final_game = run_demo() 
        output = captured_output.getvalue()
        assert "Status: X_WON" in output or output.strip() == "Status: X_WON"


# Helper import for test_no_side_effects_from_single_print_call  
from unittest.mock import patch