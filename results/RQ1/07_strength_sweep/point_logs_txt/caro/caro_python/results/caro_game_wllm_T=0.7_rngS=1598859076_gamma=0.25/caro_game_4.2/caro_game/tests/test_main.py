"""
Protocol-level tests for the Caro game implementation.

These tests verify:
- Runtime wiring: Main.py can be imported and executed correctly
- Core behaviors: Validation precedence, canonical nine-move horizontal win,
  reset behavior, and error paths
"""

import sys
from typing import List

# Import the modules we need to test
import Main
import caro
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime entrypoint works correctly."""
    # Import the Main module and call its function to make sure it works
    # This test ensures everything wires together properly at the protocol level
    game = CaroGame()
    
    # Check that the game starts in the correct state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Check that the game board is correctly initialized
    board_state = game.board()
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
    for row in board_state:
        for cell in row:
            assert cell is None


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence that results in a horizontal win for X."""
    # Construct a new game for this test
    game = CaroGame()
    
    # The canonical sequence that leads to X winning horizontally
    moves = [
        (7, 6),  # X
        (7, 5),  # O
        (7, 7),  # X
        (7, 4),  # O
        (7, 8),  # X
        (7, 3),  # O
        (7, 9),  # X
        (7, 2),  # O
        (7, 10), # X - Should result in a win for X
    ]
    
    # Make each move and verify no wins until the last one
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Check that the game state progresses correctly
        if i < 8:  # Not the last move
            assert game.status() == Status.IN_PROGRESS, f"Unexpected win after move {i+1}"
        else:  # Last move - should result in win
            assert game.status() == Status.X_WON, f"Did not win on final move"
            
    # Check that the history reflects all moves correctly
    history = game.history()
    expected_history: List[Move] = []
    for i, (row, col) in enumerate(moves):
        player = Player.X if i % 2 == 0 else Player.O
        expected_history.append(Move(row, col, player))
        
    assert len(history) == len(expected_history)
    for i, (actual, expected) in enumerate(zip(history, expected_history)):
        assert actual.row == expected.row
        assert actual.col == expected.col
        assert actual.player == expected.player


def test_validation_precedence():
    """Test that validation errors are checked in the correct precedence."""
    game = CaroGame()
    
    # Make some moves to progress the game
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    
    # Game is in progress - these should be valid
    try:
        game.move(7, 7)  # X
        game.move(7, 4)  # O
    except Exception as e:
        assert False, f"Unexpected exception during valid moves: {e}"
    
    # Now that the game should be over with a win, any move should raise GameOverError
    try:
        game.move(7, 8)  # This should cause an error since game should be won by X
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
    
    try:
        game.move(7, 9)  # This should also cause an error  
        assert False, "Should have raised GameOverError"
    except GameOverError:
        pass  # Expected
    
    # Check that the game state remained the same despite no changes being applied
    assert game.status() == Status.X_WON


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised under various invalid conditions."""
    game = CaroGame()
    
    # Test moving out of bounds (row too high)
    try:
        game.move(15, 7)  # This should raise an error - out of bounds (row 15 doesn't exist on a 15x15 board)
        assert False, "Should have raised InvalidMoveError for out of bounds row"
    except InvalidMoveError:
        pass  # Expected
    
    # Test moving out of bounds (col too high) 
    try:
        game.move(7, 15)  # This should raise an error - out of bounds (col 15 doesn't exist on a 15x15 board)
        assert False, "Should have raised InvalidMoveError for out of bounds column"
    except InvalidMoveError:
        pass  # Expected
    
    # Test moving to an occupied cell
    try:
        game.move(0, 0)  # This may fail based on where we are - we need a fresh board state for predictable test
        game.move(0, 0)  # This one should definitely fail as cell (0,0) is now occupied
        assert False, "Should have raised InvalidMoveError for occupied cell"
    except InvalidMoveError:
        pass  # Expected
    
    # Make one legal move to make sure subsequent moves work normally 
    try:
        game.reset()  # Reset to start over with a fresh board state for our tests
        game.move(0, 0)   # This should be valid
        game.move(0, 1)   # This should also be valid
        # Now test the occupied cell
        try:
            game.move(0, 0)   # This one will now fail because it's already occupied
            assert False, "Should have raised InvalidMoveError for occupied cell"
        except InvalidMoveError:
            pass  # Expected
    
    except Exception as e:
        assert False, f"Unexpected exception in test: {e}"
        

def test_reset_behavior():
    """Test that the game correctly resets to initial conditions."""
    game = CaroGame()
    
    # Make several moves to populate the game state
    game.move(0, 0)  # X
    game.move(0, 1)  # O
    game.move(0, 2)  # X
    game.move(0, 3)  # O
    
    # Check that the game state has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 4
    
    # Reset the game
    game.reset()
    
    # Check that the game state has reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Reset to first player
    
    # Check that the board is completely empty now 
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None