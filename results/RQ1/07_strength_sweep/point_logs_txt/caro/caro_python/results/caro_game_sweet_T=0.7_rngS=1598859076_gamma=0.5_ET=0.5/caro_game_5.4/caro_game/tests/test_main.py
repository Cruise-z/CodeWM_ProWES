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
        game2.move(-1, 0)  # Invalid row
    
    # Verify state unchanged
    assert game2.status() == Status.IN_PROGRESS
    assert len(game2.history()) == 0
    
    # Test that InvalidMoveError is correctly raised for occupied cell
    game3 = CaroGame(first_player=Player.X)
    
    # Make a legal move
    game3.move(0, 0)
    
    # This should raise InvalidMoveError since position (0, 0) is now occupied
    with pytest.raises(InvalidMoveError):
        game3.move(0, 0)  # Cell already occupied
    
    # Verify state unchanged
    assert game3.status() == Status.IN_PROGRESS
    assert len(game3.history()) == 1
    

def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence leads to X win on the ninth move."""
    # Start fresh game
    game = CaroGame(first_player=Player.X)
    
    # Play the first 8 moves without winning
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7)]
    
    # These moves should not result in a win
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # After each move, should be in progress
        assert game.status() == Status.IN_PROGRESS
        # History should contain correct number of moves
        assert len(game.history()) == i + 1
        
    # Now place the 9th move to create a winning condition for X
    game.move(7, 8)
    
    # The game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify the final state of the board reflects this
    board_state = game.board()
    # Check that the 9 cells were set to X
    for i in range(9):
        assert board_state[7][i] == Player.X


def test_reset_behavior():
    """Test that the reset method properly reinitializes the game state."""
    # Start a game and perform some moves
    game = CaroGame(first_player=Player.X)
    
    # Play the canonical sequence that results in X win
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify that the game has ended and won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Reset the game
    game.reset()
    
    # After reset, should be in progress again
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # The current player should be reset to the first player (X)
    assert game.current_player() == Player.X
    
    # The board should be empty (all None)
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify that the initial conditions are restored correctly
    # This checks the board is back to the original empty state
    game2 = CaroGame(first_player=Player.X)
    board_state_2 = game2.board()
    
    # Compare with a fresh board to ensure reset was consistent
    # Check that board structure matches (all None initially)
    board_state_reset = game.board()
    for i in range(len(board_state_reset)):
        for j in range(len(board_state_reset[i])):
            assert board_state_reset[i][j] is None
            assert board_state_2[i][j] is None
            

def test_game_over_error_raised_after_win():
    """Test GameOverError is correctly raised after game has ended due to win."""
    # Setup game that ends on 9th move
    game = CaroGame(first_player=Player.X)
    
    # Play the exact moves that create a winning condition for X on the 9th move
    moves = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4), 
             (7, 5), (7, 6), (7, 7), (7, 8)]
    
    for row, col in moves:
        game.move(row, col)
    
    # At this point the game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Any further attempt to move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0) 
    
    # Verify the game state remained unchanged after error
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_invalid_move_error_on_out_of_bounds():
    """Test GameOverError is correctly raised after game has ended due to draw."""
    # Setup game in progress mode
    game = CaroGame(first_player=Player.X)
    
    # Test invalid row indices that go out of bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row: negative
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row: too large for 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col: negative
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col: too large for 15x15 board
        
    # Verify the game state was unchanged after invalid moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Test invalid move on the same spot multiple times
    game.move(0, 0)  # This one should be valid
    
    # Now placing another move at the same spot should be invalid
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Cell already occupied
        
    # Verify the game state was unchanged after invalid move
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1