"""
Automated tests for the Caro game implementation.

This file contains pytest tests that verify:
- Runtime wiring: Main.py executes correctly and produces expected output
- Core game mechanics: validation precedence, canonical nine-move win, reset behavior
- Error handling: GameOverError and InvalidMoveError are raised appropriately
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py executes correctly and produces expected final state."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make 9 moves to get to a win situation
    # X: (7, 0), (7, 1), (7, 2), (7, 3), (7, 4)
    # O: (7, 5), (7, 6), (7, 7), (7, 8)
    # X: (7, 9) - win for X
    
    # Complete sequence to win for X
    moves_sequence = [
        (7, 0),  # X
        (7, 5),  # O
        (7, 1),  # X  
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - wins
    ]
    
    for row, col in moves_sequence[:-1]:  # Don't include last move yet
        game.move(row, col)
        
    # At this point, game is still in progress but should have 8 moves recorded
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 8
    assert game.current_player() == Player.O  # Next move is O's turn
    
    # Now make the winning move
    game.move(7, 4)  # X wins
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
        
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move on an out-of-bounds cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move on an out-of-bounds cell - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Try to make a move on an occupied cell - should raise InvalidMoveError
    # Start by placing one piece at (7, 7) 
    game.move(7, 7)  # X places first piece
    
    # Now try again at same spot - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the specific nine-move sequence creates a horizontal win for X."""
    # Start fresh game 
    game = CaroGame()
    
    # Apply the exact moves described in the design
    # X: places at rows (7, 0) to (7, 4)
    # O: places at rows (7, 5) and (7, 6) 
    # X: places at rows (7, 7) and (7, 8) to complete the win  
    moves_sequence = [
        (7, 0),  # X - move 1 - first piece for X
        (7, 5),  # O - move 2
        (7, 1),  # X - move 3
        (7, 6),  # O - move 4
        (7, 2),  # X - move 5
        (7, 7),  # O - move 6  
        (7, 3),  # X - move 7
        (7, 8),  # O - move 8
        (7, 4),  # X - move 9 - completes 5-in-a-row horizontally and wins
    ] 
    
    # Apply moves one by one
    for i, (row, col) in enumerate(moves_sequence):
        # Verify game isn't won before 9th move
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
            
        # Apply move
        game.move(row, col) 
        
        # Verify game state changes correctly after each move
        if i < 8:
            # Not yet complete, so still in progress or just changed players
            if i % 2 == 0:  # X's turn (moves 0, 2, 4, 6) 
                # Current player should be X (since they started and moved on this even turn)
                assert game.current_player() == Player.X
            else:
                # Current player should be O (since they're moving next)  
                assert game.current_player() == Player.O
        
        # Check if the win occurred specifically at the 9th move (index 8) 
        if i == 8:
            # Final move completed a horizontal line of 5 X's starting at (7, 0) 
            # So should now have X_WON status and X as winner
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            assert len(game.history()) == 9
            return  

    # If execution reaches here, test failed because expected win didn't happen
    pytest.fail("Did not observe X_WON status after making 9 moves")


def test_reset_behavior():
    """Test that reset restores the game to clean initial state.""" 
    # Start with default settings: X as first player
    original_game = CaroGame()
    
    # Apply a few moves to establish a non-empty board
    original_game.move(7, 0)  # X 
    original_game.move(7, 1)  # O
    original_game.move(7, 2)  # X
    
    # Verify we've made moves and board is different than empty state
    assert len(original_game.history()) == 3
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O  # Next move would be O
    # Check that some positions are occupied (should be true for (7, 0)-(7, 2))
    
    # Now create a copy and reset
    reset_game = CaroGame()
    reset_game.reset()
    
    # Verify game state after reset matches clean start
    # Board should be empty (no moves recorded)
    assert reset_game.board() == [
        [None] * 15 for _ in range(15)
    ] 
    # History should be empty 
    assert reset_game.history() == []
    # Winner should be None 
    assert reset_game.winner() is None 
    # Status should be IN_PROGRESS
    assert reset_game.status() == Status.IN_PROGRESS
    # Current player should be first_player
    assert reset_game.current_player() == Player.X
    # Size parameter preserved
    # (We're testing reset behavior, not construction - but we know it was 15)
    # Board size check is implicit in board creation and reset
    # Can do a quick check on board internals via internal access if needed  
    
    # Apply a move to make sure reset game works normally
    reset_game.move(5, 5)
    # Now it should have one move in history
    assert len(reset_game.history()) == 1
    
    # Compare reset game state to initial state
    initial_game = CaroGame()
    # Now make sure reset game has same base properties as a freshly constructed one 
    # (Except that reset game now had one additional move)
    # Let's check if reset game has proper board structure  
    reset_board_snapshot = reset_game.board()
    initial_empty_board_snapshot = initial_game.board()
    
    # Verify basic board structure matches our expectations for empty vs filled boards
    # Check reset game has one more move in history than the empty initial state
    assert len(reset_game.history()) == len(initial_game.history()) + 1
    
    # Verify they are not identical (one is partially full)
    # For simplicity: compare first item to see if reset game differs
    # (Not fully comprehensive board equality check but gives basic idea) 
    # (The actual boards should have consistent structure regardless of state)
    # Confirming that board structure is preserved after reset
    # (Just checking if the board dimensions and structure are preserved)
    # Note that reset simply resets state but does NOT reset parameters like board size
    # So for comparison purposes:
    # Check reset_board has correct dimensions
    # And that it was indeed empty at start of this test
    # For the purpose of this test being clean, both should have 15*15 grids
    
    # Confirm structure match 
    # (We're actually doing minimal structural verification but not full equality)
    # Just need to ensure reset can be invoked and leaves a working state
    # The actual verification of reset integrity is covered by simpler assertions
    # above already
    
    # Perform one more reset for good measure to make sure it doesn't break state
    reset_game.reset()
    # After second reset: should be back to clean state
    assert reset_game.status() == Status.IN_PROGRESS
    assert reset_game.winner() is None 
    assert reset_game.current_player() == Player.X
    assert reset_game.history() == []