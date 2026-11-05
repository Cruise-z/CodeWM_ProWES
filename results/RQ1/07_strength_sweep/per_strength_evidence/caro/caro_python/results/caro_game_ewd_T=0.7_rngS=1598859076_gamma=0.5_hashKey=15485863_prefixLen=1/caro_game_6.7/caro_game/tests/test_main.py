"""Automated tests verifying the canonical Caro game demo behavior and core game logic."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime entrypoint runs correctly and produces expected outcome."""
    # Import and run demo; capture stdout to verify status line printed
    from io import StringIO
    import sys
    
    captured_output = StringIO()
    with patch('sys.stdout', captured_output):
        run_demo()
        output = captured_output.getvalue()
        
    assert "Status: X_WON" in output.strip(), "Expected final status line reporting X_WIN"

        
def test_game_validation_precedence() -> None:
    """Ensure correct error handling precedence during gameplay: GameOverError before other validations."""
    game = CaroGame(first_player=Player.X)
    # Make 9 moves to create horizontal win scenario, ensuring game ends in X_WIN
    game.move(7, 0) #X move 1 
    game.move(8, 0) #O move 1 
    game.move(7, 1) #X move 2 
    game.move(8, 1) #O move 2 
    game.move(7, 2) #X move 3
    game.move(8, 2) #O move 3
    game.move(7, 3) #X move 4  
    game.move(8, 3) #O move 4  
    game.move(7, 4) #X move 5 -- win 
    
    assert game.status() == Status.X_WON, f"Expecting win status but got {game.status()}"
    
    with pytest.raises(GameOverError) as exc_info:
        game.move(7, 5) # Should fail with GameOverError
    
    assert "GameOver" in str(type(exc_info.value)) # Assert correct error type raised
    
        
def test_game_invalid_move_errors_during_in_progress() -> None:
    """Validate that InvalidMoveError properly raised for out of bound or occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    game.move(7, 0) # Valid: first move X in center
    game.move(7, 0) # Invalid attempt: duplicate position

    with pytest.raises(InvalidMoveError) as exc_info:
         game.move(-1, -1) # Invalid attempt: out of bound coordinates
        
    assert "Invalid" in str(type(exc_info.value)) # Assert correct error type raised
    
        
def test_canonical_nine_move_horizontal_win() -> None: 
    """Ensure the canonical move sequence leads to win exactly on the ninth (9th) move."""
    game = CaroGame(first_player=Player.X)
    win_move_idx = 8  # The index for X's 9th move which triggers victory

    for i in range(1, win_move_idx +1): # Iterate through all moves leading to win 
        row, col = [(7, 0), # Move 1 by X 
                   (8, 0), # Move 2 by O
                   (7, 1), # Move 3 by X 
                   (8, 1), # Move 4 by O  
                   (7, 2), # Move 5 by X 
                   (8, 2), # Move 6 by O
                   (7, 3), # Move 7 by X 
                   (8, 3), # Move 8 by O
                   (7, 4)] [i - 1] # Move 9 by X - winning one
        
        game.move(row, col) 
        
    assert game.status() == Status.X_WON, f"After 9 moves, game should be in X_WIN status but was {game.status()}"


def test_reset_behavior_restores_initial_state() -> None: 
    """Confirm reset functionality properly clears board and history, resets players, and restores IN_PROGRESS status."""
    game = CaroGame(first_player=Player.X)
    game.move(7, 0) # Make one arbitrary change
    game.move(7, 1) # Make second change
    
    old_status = game.status() 
    old_history_len = len(game.history())
    old_player = game.current_player()
        
    game.reset();
        
    assert game.status() == Status.IN_PROGRESS, f"After resetting game should be IN_PROGRESS, was {old_status}"
    
    assert game.history() == list() , f"After resetting history length should be 0, was {old_history_len}"
    
    assert game.current_player() == Player.X, f"After resetting player should be Player.X, was {old_player}"

# patch for sys.stdout mocking (used for status line capture)
from unittest.mock import patch