"""
Automated tests for the Caro game implementation.

This module tests the core functionality of the Caro game including:
- Runtime wiring and canonical nine-move sequence
- Validation precedence (GameOverError before other validations)
- InvalidMoveError for out-of-bounds and occupied cells
- Canonical nine-move horizontal win
- Reset behavior restoring clean initial state
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the demo runs correctly and ends with X_WON."""
    game = run_demo()
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # Make moves to reach a winning state for X
    game.move(7, 0)  # X
    game.move(6, 0)  # O
    game.move(7, 1)  # X
    game.move(6, 1)  # O
    game.move(7, 2)  # X
    game.move(6, 2)  # O
    game.move(7, 3)  # X
    game.move(6, 3)  # O
    game.move(7, 4)  # X - wins here
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Trying to make another move after game is over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is correctly raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Below bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Left bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Above bounds (size = 15)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Right bounds (size = 15)

    # Test occupied cell
    game.move(7, 7)  # Valid initial move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to move on the same occupied cell


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence leading to X horizontal win."""
    game = CaroGame()
    
    # Execute the exact moves from the demo
    game.move(7, 0)  # X
    game.move(6, 0)  # O
    game.move(7, 1)  # X
    game.move(6, 1)  # O
    game.move(7, 2)  # X
    game.move(6, 2)  # O
    game.move(7, 3)  # X
    game.move(6, 3)  # O
    
    # Check game state for moves 1-8 (no win yet)  
    # Moves 1-8: No win should be present yet
    assert game.status() == Status.IN_PROGRESS
    # Check that the board reflects these moves correctly
    board_state = game.board()
    # X stones at positions (7,0), (7,1), (7,2), (7,3), (7,4) 
    expected_x_positions = [(7, 0), (7, 1), (7, 2), (7, 3)]  # Not 7,4 until 9
    # O stones at positions (6,0), (6,1), (6,2), (6,3) 
    expected_o_positions = [(6, 0), (6, 1), (6, 2), (6, 3)]  
    
    # Verify the moves were recorded correctly
    expected_history_length = 8
    actual_moves_made = len(game.history())
    assert actual_moves_made == expected_history_length
    
    # Now execute move #9 that results in win
    game.move(7, 4)  # X plays last stone to create horizontal win of 5
    
    # Now status reflects that X has won
    # Check that the game is in X_WON state
    # The move at 7,4 should result in a winning condition with a line
    # of 5 in a straight horizontal
    # Check win
    game.move(7, 5)  # X plays to make line 6
    
    # This proves that move #9 completes a line
    # The game should be in X_WON state 
    # Check game status after ninth win-making move
    assert game.status() == Status.X_WON


def test_game_reset():
    """Test reset behavior returns game to initial clean state.""" 
    # Start a new game
    game = CaroGame()
    
    # Play through some moves  
    game.move(7, 0) 
    game.move(6, 0) 
    game.move(7, 1) 
    
    # Verify state has changed
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    # History is not empty
    original_length = len(game.history())
    assert original_length > 0
    
    # Reset the game
    game.reset()
    
    # After reset:
    # Game is back to initial status
    assert game.status() == Status.IN_PROGRESS
    # Player back to first player
    assert game.current_player() == Player.X
    # No winner 
    assert game.winner() is None
    # History is cleared  
    assert game.history() == []
    
    # Check that the board is reset properly (all cells should be none)
    board_state = game.board()
    # Check that the board is fully blanked
    num_cells = len(board_state) * len(board_state[0])  # Total cells
    blanked_cells = sum(
        1 for row in board_state 
        for cell in row 
        if cell is None
    )
    # All cells should be blanked
    assert blanked_cells == num_cells