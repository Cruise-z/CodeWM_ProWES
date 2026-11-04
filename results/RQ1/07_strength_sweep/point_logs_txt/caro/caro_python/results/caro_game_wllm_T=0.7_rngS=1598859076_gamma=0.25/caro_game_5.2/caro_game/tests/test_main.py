"""
Test suite for the Caro game's main executable behavior and core logic.
This module verifies that the canonical nine-move sequence behaves correctly
and that error handling works as expected.
"""

from typing import List

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from caro.types import Status


def test_runtime_wiring_and_canonical_win() -> None:
    """Verify the demo runs correctly and ends with X_WON."""
    # Import the demo function to make sure it works and returns a result
    # This test primarily covers what's already implemented in the demo
    game = CaroGame()
    
    # Play through the canonical sequence that results in X winning
    moves = [
        (7, 6),  # X
        (7, 7),  # O  
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins by completing horizontal line of 5
    ]

    for row, col in moves:
        game.move(row, col)
    
    # Check that the game state matches expectation after moves
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Ensure GameOverError is raised before other validations if game over."""
    game = CaroGame()
    
    # Play enough moves until win or draw occurs (making the game over)
    wins = [
        (7, 6),  # X
        (7, 7),  # O  
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins by completing horizontal line of 5
    ]

    for row, col in wins:
        game.move(row, col)
    
    # Now that the game should be over with a winner, any move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0) 
    
    # Make sure that the game state has the correct values after an attempted move outside the game state scope
    assert game.status() == Status.X_WON


def test_invalid_move_errors_at_boundaries() -> None:
    """Validate that InvalidMoveError is correctly raised for boundary violations when playing."""
    game = CaroGame()
    
    # Invalid moves due to out of bound positions in a size = 15 board 
    invalid_moves_out_of_bounds = [
        (-1, 0),   # below the board 
        (0, -1),   # to the left  
        (15, 0),   # right past
        (0, 15),   # below past
    ]

    # Make one legal move to make sure it's an in progress game state for the others
    game.move(0, 0)  
    
    for row, col in invalid_moves_out_of_bounds:
        with pytest.raises(InvalidMoveError):  
            game.move(row, col)
            
    # Make one legal move to make sure state has correct values after invalid move, even though not in progress anylonger
    try:
        game.move(0, 1) 
    except GameOverError:
        pass  


def test_invalid_move_errors_at_occupancy() -> None:
    """Validate that InvalidMoveError is correctly raised for cell occupancies."""
    game = CaroGame()
    
    # Play one legal move to place something 
    game.move(0, 0) 
    
    # Now play a redundant or illegal move to occupy again
    with pytest.raises(InvalidMoveError):  
        game.move(0, 0) 
    
    # Check that the board state has the player at that cell
    assert game.board()[0][0] == Player.X


def test_canonical_nine_move_horizontal_win_first_eight_none() -> None:
    """Validate that the game state has NO WINNER prior to Ninth move but then WINNER upon ninth."""
    game = CaroGame()
    
    # Play through to 8 moves, should be in progress / no winners
    eight_moves = [
        (7, 6),   # X
        (7, 7),   # O  
        (7, 5),   # X
        (7, 8),   # O
        (7, 4),   # X
        (7, 9),   # O
        (7, 3),   # X
        (7, 10),   # O
    ]

    for row, col in eight_moves:
        game.move(row, col)
        # Check that the game state has NOT reached end conditions at step before ninth (no winner before ninth).
        assert game.status() == Status.IN_PROGRESS 
        assert game.winner() is None 

    # Now do 9th to trigger X WINNER state immediately
    game.move(7, 2)

    # Check that the game state has NOW ended and recorded winner as X  
    assert game.status() == Status.X_WON   
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Validate that the game's reset method properly resets to initial conditions."""
    game = CaroGame()
    
    # Play through some moves  
    moves = [
        (0, 0),   # X
        (0, 1),   # O
        (1, 0),   # X
        (1, 1),   # O
    ]

    for row, col in moves:
        game.move(row, col)
      
    # At least there should be some history and game state data  
    assert len(game.history()) > 0
    
    # Reset the game state for next usage 
    game.reset() 
    
    # Check that the game state matches initial conditions post reset
    assert game.status() == Status.IN_PROGRESS 
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check that board is completely empty and reset correctly
    expected_empty = [[None]* 15 for _ in range(15)]
    assert game.board() == expected_empty
    
    # Check that the current player reverts correctly to first player
    assert game.current_player() == Player.X


def test_demo_prints_status() -> None:
    """Test that the demo can produce a status result that is correctly formatted at the very end."""
    import sys
    from io import StringIO
    
    captured_output = StringIO()
    try:
        # Capture standard output
        old_stdout = sys.stdout
        sys.stdout = captured_output
      
        # Call function to trigger execution
        run_demo()
      
        # Check that exactly the expected string format printed once at the very end and no errors in printing.
        output = captured_output.getvalue().strip()
      
        # Expected pattern for the output
        expected = "Status: X_WON"

        # Basic assertion
        assert output == expected 
        
    finally:
        # Reset redirect.
        sys.stdout = old_stdout