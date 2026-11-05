"""
Protocol-level tests for the Caro game implementation.

This module verifies:
1. Runtime wiring: Main.py can be imported and run_demo() executes correctly
2. Core behaviors: validation precedence, canonical nine-move win, reset behavior,
   and proper error handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.py can be imported and run_demo executes successfully."""
    # This test ensures the demo runs without exceptions and returns a proper game state
    game = run_demo()
    
    # Verify final state matches expected outcome
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence produces X_WON on the ninth move."""
    # Construct fresh game for independent test
    game = CaroGame()
    
    # Execute the exact moves from the canonical sequence
    moves = [
        (7, 6),  # X plays at center-left
        (7, 7),  # O plays adjacent to X
        (7, 5),  # X plays leftward
        (7, 8),  # O plays adjacent to X
        (7, 4),  # X plays leftward
        (7, 9),  # O plays adjacent to X
        (7, 3),  # X plays leftward
        (7, 10), # O plays adjacent to X
        (7, 2)   # X plays leftward - wins with five-in-a-row (horizontal)
    ]
    
    # Verify no win before ninth move
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        # After 8 moves, should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History reflects previous moves
        assert len(game.history()) == i + 1
        
    # Make the ninth move which triggers win
    game.move(*moves[8])
    
    # Verify win condition is met
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History reflects exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final history contains the right moves and players
    expected_history = [
        Move(7, 6, Player.X),
        Move(7, 7, Player.O),
        Move(7, 5, Player.X),
        Move(7, 8, Player.O),
        Move(7, 4, Player.X),
        Move(7, 9, Player.O),
        Move(7, 3, Player.X),
        Move(7, 10, Player.O),
        Move(7, 2, Player.X)
    ]
    assert game.history() == expected_history


def test_validation_precedence():
    """Test that GameOverError is raised before other validations in IN_PROGRESS games."""
    game = CaroGame()
    
    # Play moves until win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2)   # X - wins
    ]
    
    # Execute all moves leading to win
    for row, col in moves[:-1]:  # Execute 8 moves, don't execute win move yet
        game.move(row, col)
    
    # Game is in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Execute the win move
    game.move(moves[-1][0], moves[-1][1])
    # Verify win
    assert game.status() == Status.X_WON
    
    # Now test that any move after game over raises GameOverError
    # This must be checked FIRST, even before bounds or emptiness checks
    with pytest.raises(GameOverError):
        game.move(0, 0)  # Any move after game is over should raise


def test_invalid_move_errors_during_progress():
    """Test invalid move errors during IN_PROGRESS game state - out of bounds and occupied."""
    game = CaroGame()
    
    # First, make one legal move to put the game in progress
    game.move(7, 7) 
    
    # Test out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Below row boundary
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Below column boundary
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Above row boundary (size = 15)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Above column boundary (size = 15)
    
    # Test occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied


def test_reset_behavior():
    """Test reset restores clean initial game state."""
    game = CaroGame()
    
    # Execute the canonical sequence (9 moves that result in win) 
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2)   # X - wins
    ]
    
    # Play all the moves  
    for row, col in moves:
        game.move(row, col)
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # Verify full reset conditions
    # Board should be empty (no occupied cells)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared  
    assert game.history() == []
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be cleared
    assert game.winner() is None
    
    # Current player should be restored to first player (Player.X)
    assert game.current_player() == Player.X


def test_game_over_after_reset():
    """Test GameOverError is still raised after reset for moves made after game end."""
    game = CaroGame()
    
    # Execute the win moves  
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2)   # X - wins
    ]
    
    # Play all the moves  
    for row, col in moves:
        game.move(row, col)
    
    # Game is over after moves  
    assert game.status() == Status.X_WON
    
    # Reset the game
    game.reset()
    
    # Game is back in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now test that a new series of moves works normally 
    game.move(0, 0)  # First legal move after reset
    
    # Game is still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make a second move
    game.move(0, 1) 
    
    # Game still in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Now win the game
    game.move(0, 2) 
    game.move(0, 3) 
    game.move(0, 4) 
    game.move(0, 5) 
    game.move(0, 6) 
    
    # This last play completes a line and should trigger X_WON
    game.move(0, 7) 
    assert game.status() == Status.X_WON
    
    # Any further moves should now trigger GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)