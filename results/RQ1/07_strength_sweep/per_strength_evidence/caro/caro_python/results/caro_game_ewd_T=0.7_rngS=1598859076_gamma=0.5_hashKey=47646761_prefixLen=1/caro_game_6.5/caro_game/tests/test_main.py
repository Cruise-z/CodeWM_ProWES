"""
Test cases for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration of clean state
"""

import pytest
from tests.test_main import Main
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo correctly executes and reports X win after nine moves."""
    # Import the Main module to access its runtime behavior  
    import Main
    
    # Execute the canonical demo sequence
    game = Main.run_demo()
    
    # Verify the final outcome matches expected behavior: 
    # Game should be won by X (the first player)
    assert game.status() == Status.X_WON


def test_validation_precedence():
    """
    Test validation precedence rules:
    - GameOverError raised for moves when status != IN_PROGRESS
    - InvalidMoveError for out-of-bounds or occupied cell during IN_PROGRESS
    """
    game = CaroGame()
    
    # Verify that GameOverError takes precedence over any other checks 
    # After game end, any further move attempt throws GameOverError 
    moves_to_win = [
        (7, 6),   # X move 
        (7, 5),   # O move 
        (7, 8),   # X move 
        (7, 4),   # O move 
        (7, 9),   # X move 
        (7, 3),   # O move 
        (7, 10),  # X move 
        (7, 2),   # O move 
        (7, 11),  # X move 
    ]
    
    # Apply the canonical sequence that ends the match on the ninth move 
    for row, col in moves_to_win:
        game.move(row, col) 

    # After game completion status is no longer IN_PROGRESS
    # Therefore any additional moves should raise GameOverError immediately    
    with pytest.raises(GameOverError) as excinfo: 
        game.move(0, 0)
    
    assert str(excinfo.value) == "Game already ended."
   
    # Reset the board to begin the next validation check  
    game.reset() 
    
    # Validate out of bounds triggers InvalidMoveError 
    with pytest.raises(InvalidMoveError) as excinfo: 
        game.move(15, 5)  # Out-of-bound column index
        
    assert str(excinfo.value) == "Position out of board bounds."
   
    # Validate occupied cell triggers InvalidMoveError 
    game.move(0, 0)  # Place initial move 
    with pytest.raises(InvalidMoveError) as excinfo: 
        game.move(0, 0)  # Try placing again on the same spot
        
    assert str(excinfo.value) == "Position already occupied."


def test_canonical_nine_move_horizontal_win():
    """
    Verify the canonical nine-move sequence produces an immediate X win
    on the ninth (last) move. Before last move it shouldn't be a win.
    """
    game = CaroGame()
    
    moves_to_win = [
        (7, 6),   # X move 
        (7, 5),   # O move 
        (7, 8),   # X move 
        (7, 4),   # O move 
        (7, 9),   # X move 
        (7, 3),   # O move 
        (7, 10),  # X move 
        (7, 2),   # O move 
    ]
    
    # Apply first eight moves
    for row, col in moves_to_win:
        game.move(row, col) 
        
        # Verify game isn't won before final (ninth) step
        assert game.status() == Status.IN_PROGRESS

        # Verify current move is recorded properly in the history  
        history = game.history()
        assert len(history) >= 1
        assert isinstance(history[-1], Move)


    # Final move that creates five stones in a horizontal line  
    game.move(7, 11)
    
    # Verify the win condition was triggered correctly after last move  
    assert game.status() == Status.X_WON


def test_reset_behavior():
    """
    Verify reset cleans all board and game-state elements
    to their initial configuration. Board should be empty,
    game status back to in_progress and game reset to original state.
    """
    game = CaroGame()
    
    moves_to_win = [
        (0, 5),   # X move 
        (0, 6),   # O move 
    ] 
    
    # Apply some moves to modify the board and game 
    for row, col in moves_to_win:
        game.move(row, col) 

    
    original_status_before = game.status()
    
    game.reset() 
    
    expected_size = 15
    
    # Verify board properties after clean state 
    actual_board_config = game.board() 
    
    expected_initial_board_config = [[None for _ in range(expected_size)] for _ in range(expected_size)]  
    assert actual_board_config == expected_initial_board_config
    
    # History should be empty and status restored to in_progress  
    actual_game_history_length = len(game.history()) 
    actual_current_status  = game.status()
    
    expected_reset_status  = Status.IN_PROGRESS
    expected_reset_history_length = 0
    
    assert  actual_game_history_length  ==  expected_reset_history_length
    assert  actual_current_status      ==  expected_reset_status
    assert  game.winner()             is   None  # Winner should be reset to none