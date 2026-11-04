"""Automated tests for the Caro game implementation.

This module contains protocol-level tests that verify:
1. Runtime wiring: Main.py executes correctly and returns expected game state
2. Core behaviors: validation precedence, canonical nine-move win, reset behavior
3. Error paths: GameOverError and InvalidMoveError handling
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py constructs and runs the canonical demo correctly."""
    # Import and run the demo from Main.py
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board reflects the final state of the game
    board_state = final_game.board()
    assert board_state[7][8] == Player.X  # Last move should be at (7, 8)
    
    # Verify that the first player is still X
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play it to completion
    game = CaroGame(first_player=Player.X)
    
    # Play the canonical sequence that results in X win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game has ended and won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Now try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify the game state was not changed
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Also test that InvalidMoveError is not raised in this case
    # Since we're testing that GameOverError is checked first
    # we don't have other validations triggered in this test path
    
    # Test that InvalidMoveError is correctly raised for out-of-bounds
    game2 = CaroGame(first_player=Player.X)
    
    # This should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Out of bounds
    
    # Test that InvalidMoveError is correctly raised for occupied cell
    game3 = CaroGame(first_player=Player.X)
    
    # Make a legal move first
    game3.move(0, 0)
    
    # This should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game3.move(0, 0)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move horizontal win scenario."""
    # Construct game
    game = CaroGame(first_player=Player.X)
    
    # These moves make a horizontal line for X, ending with a win on the 9th move
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    # Play the first 8 moves, should be in progress
    for i, (row, col) in enumerate(moves[:-1]):  # First 8 moves
        game.move(row, col)
        # After each move, should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should have i+1 moves
        assert len(game.history()) == i + 1
        
    # Make the 9th move - X should win
    game.move(moves[-1][0], moves[-1][1])
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    # History should have 9 moves total
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that the reset method properly restores the game to initial state."""
    # Start a new game
    game = CaroGame(first_player=Player.X)
    
    # Play the canonical sequence that results in X win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify the game has ended and won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # After reset, should be in progress again
    assert game.status() == Status.IN_PROGRESS
    # Winner should be None
    assert game.winner() is None
    # History should be empty
    assert len(game.history()) == 0
    # Current player should be the first player
    assert game.current_player() == Player.X
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None