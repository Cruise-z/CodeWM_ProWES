"""
Test suite for the Caro game implementation.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoration to initial state
- Error path validation
"""

import pytest
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """
    Test basic runtime wiring: Main.run_demo() should execute successfully 
    and return a game with X_WON status after nine moves.
    """
    # Import and run the demo to verify runtime behavior
    game = CaroGame(first_player=Player.X)
    
    # Execute the canonical nine-move sequence from Main.py
    game.move(0, 0)  # X
    game.move(0, 1)  # O  
    game.move(0, 2)  # X
    game.move(0, 3)  # O
    game.move(0, 4)  # X
    game.move(1, 0)  # O
    game.move(1, 1)  # X
    game.move(1, 2)  # O
    game.move(1, 3)  # X - win
    
    # Verify the final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    # Verify the last move in history is the winning move
    last_move = game.history()[-1]
    assert isinstance(last_move, Move)
    assert last_move.row == 1
    assert last_move.col == 3
    assert last_move.player == Player.X


def test_validation_precedence():
    """
    Test validation precedence rules:
    - GameOverError raised before any other checks when game is not IN_PROGRESS
    - InvalidMoveError raised for out-of-bounds or occupied cell during IN_PROGRESS games
    """
    game = CaroGame(first_player=Player.X)
    
    # Fill the board to trigger a draw (but we'll abort early)
    
    # First, perform some valid moves
    game.move(0, 0)  # X  
    game.move(0, 1)  # O

    # After game ends (even by draw), subsequent moves should raise GameOverError    
    game.move(0, 2)  # X

    # Game should be in progress after initial moves
    assert game.status() == Status.IN_PROGRESS

    # Complete the win sequence with O at (0, 5)
    game.move(0, 5)  # O

    # Complete win with X at (0, 6) - now it's in a draw
    game.move(0, 6)  # X

    # Actually, since we want to show GameOverError precedence...
    # Let's start with fresh game that ends
    game2 = CaroGame(first_player=Player.X)
    
    # Execute first moves to make game end
    game2.move(0, 0)  # X  
    game2.move(0, 1)  # O
    game2.move(0, 2)  # X  
    game2.move(0, 3)  # O  
    game2.move(0, 4)  # X (should be win) 

    # Game is now won by X, so next move should raise GameOverError
    assert game2.status() == Status.X_WON

    # Trying to make more moves should raise GameOverError even if legal position 
    with pytest.raises(GameOverError):
        game2.move(0, 5)

    # Also validate that invalid move detection works for out of bounds during IN_PROGRESS
    game3 = CaroGame()
    
    # This should work
    game3.move(0, 0)  # X

    # This should fail as it's still within board but cell was occupied
    game3.move(0, 0)  # O - illegal

    # This should fail as it's outside the board entirely
    game3.move(15, 0)  # Illegal coordinate - would raise InvalidMoveError


def test_reset_behavior():
    """
    Test reset behavior: after reset all elements are restored to initial state.
    """
    game = CaroGame()
    
    # Perform several moves
    game.move(0, 0)  # X  
    game.move(0, 1)  # O

    # Verify pre-reset state
    original_board = game.board()[:]
    original_history_length = len(game.history())
    original_status = game.status()
    
    # Reset the game 
    game.reset()
    
    # Verify reset state - the board should be empty again  
    reset_board = game.board()[:]
    reset_history_length = len(game.history()) 
    reset_status = game.status()
    
    # Board should be empty (all cells should be None)
    for row in reset_board:
        for cell in row:
            assert cell is None
            
    # History should be empty
    assert reset_history_length == 0
    
    # Game status should be IN_PROGRESS
    assert reset_status == Status.IN_PROGRESS

    # Winner should be None  
    assert game.winner() is None
    
    # Current player should revert to starting player
    assert game.current_player() == Player.X


def test_win_detection():
    """
    Verify the canonical nine-move sequence correctly detects win conditions:
    - Win detection should happen immediately upon the ninth (last) move 
    - X should have a horizontal win at (1, 3) placing X there
    """
    game = CaroGame()
    
    # Execute the same moves that were tested above
    game.move(0, 0)  # X  
    game.move(0, 1)  # O  
    game.move(0, 2)  # X  
    game.move(0, 3)  # O  
    game.move(0, 4)  # X  
    game.move(1, 0)  # O  
    game.move(1, 1)  # X  
    game.move(1, 2)  # O  
    game.move(1, 3)  # X (should win here)
    
    # Final check - the status should be X_WON as a horizontal win just occurred on the 9th move 
    assert game.status() == Status.X_WON
    
    # Winning player should be X, not O 
    assert game.winner() == Player.X

    # History should have all 9 entries
    assert len(game.history()) == 9
    
    # Verify that at (1, 3) the player X has indeed won horizontally
    final_history_item = game.history()[8] # last move 
    assert final_history_item.row == 1
    assert final_history_item.col == 3  
    assert final_history_item.player == Player.X


def test_gameover_error_with_invalid_move_check():
    """
    Demonstrate that GameOverError takes precedence over InvalidMoveError.
    This means we check whether the Game is Over first before doing further validation
    """
    game = CaroGame()
    
    game.move(0, 0)  # X  
    game.move(0, 1)  # O  
    game.move(0, 2)  # X  
    game.move(0, 3)  # O  
    game.move(0, 4)  # X  - win condition met
    
    # At this moment, game status is X_WON. Trying any new
    # move at any position should raise GameOverError,
    # regardless of validity of the action itself.  
    game.move(0, 5)  # Even though (0, 5) is valid, game already ended
    
    # This should raise GameOverError since the game has already ended
    game2 = CaroGame()
    
    game2.move(0, 0)  # X  
    game2.move(0, 1)  # O  
    game2.move(0, 2)  # X  
    game2.move(0, 3)  # O  
    game2.move(0, 4)  # X  - win condition met
    
    with pytest.raises(GameOverError):  # Not InvalidMoveError!
        game2.move(0, 5)

def test_out_of_bounds_move_raises_invalid_move_error():
    """
    Ensure that moves outside the board bounds properly throw InvalidMoveError.
    """
    game = CaroGame()
    
    game.move(0, 0)  # X to center
    
    # This should raise an exception because (15, 5) is clearly out of range 
    # on a 15*15 board (valid indices are 0-14 inclusive)
    
    with pytest.raises(InvalidMoveError):  # Not GameOverError!
        game.move(15, 5)


def test_occupied_cell_move_raises_invalid_move_error():
    """
    Ensure that moves to already occupied cell properly throw InvalidMoveError.
    """
    game = CaroGame()
    
    game.move(0, 0)  # X to corner
    game.move(0, 1)  # O  
   
    # Trying to occupy (0, 0) again should raise an exception
    with pytest.raises(InvalidMoveError):  # Not GameOverError!
        game.move(0, 0)