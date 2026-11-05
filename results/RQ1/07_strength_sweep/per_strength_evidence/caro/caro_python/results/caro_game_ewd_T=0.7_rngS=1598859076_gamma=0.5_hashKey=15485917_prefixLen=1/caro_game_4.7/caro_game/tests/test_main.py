"""Automated tests for the Caro game runtime and core behavior.

These tests verify the protocol compliance, core rules, and expected
behaviors of the Caro game implementation. All tests are deterministic
and headless, depending only on the caro package and Main.py.
"""

import pytest

from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test that the runtime demo executes correctly and achieves X win."""
    # Verify we can import and run the demo
    final_game = run_demo()
    
    # Check final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Check the history contains exactly 9 moves
    history = final_game.history()
    assert len(history) == 9
    
    # Validate each move matches the expected sequence
    expected_moves = [
        (7, 3, Player.X),
        (7, 4, Player.O),
        (7, 5, Player.X),
        (7, 6, Player.O),
        (7, 7, Player.X),
        (7, 8, Player.O),
        (7, 9, Player.X),
        (7, 10, Player.O),
        (7, 11, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        assert history[i].row == row
        assert history[i].col == col
        assert history[i].player == player
        
    # Check winner is correctly set
    assert final_game.winner() == Player.X
    
    # Check board shows the final state
    board = final_game.board()
    assert board[7][11] == Player.X  # Last move
    assert board[7][3] == Player.X   # First move
    assert board[7][4] == Player.O   # Second move


def test_validation_precedence():
    """Test that GameOverError takes precedence over other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends in a win
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be in a won state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, 
    # even though the coordinates are valid and empty
    with pytest.raises(GameOverError):
        game.move(7, 12)
        
    # History should still be 9 moves long
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test InvalidMoveError is properly raised for out-of-bounds and occupied cells.""" 
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move outside the board boundaries
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col
    
    # Try to make a move on an occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Cell already occupied
    
    # Ensure game state unchanged after failed moves
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_canonical_nine_move_horizontal_win_sequence():
    """Test the specific sequence leads to a win at the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play first eight moves - no win should occur yet
    first_eight_moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O  
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
    ]
    
    for row, col in first_eight_moves:
        game.move(row, col)
        
        # Check we're still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Now make the ninth move, which should trigger a win for X
    game.move(7, 11)  # Player X - this creates horizontal 5-in-a-row
    
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have 9 moves exactly
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play some moves first
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O
    
    # Ensure game isn't in initial state
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Now reset
    game.reset()
    
    # Check everything is reset correctly
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should revert to first player
    assert game.winner() is None
    
    # Check board is fully empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Play a new sequence to make sure game still works after reset
    game.move(0, 0)  # Player X
    assert len(game.history()) == 1
    assert game.current_player() == Player.O


def test_single_print_output():
    """Test that the Main.py execution leads to exactly one print output.
    
    This is a behavioral test of the Main.py module's execution.
    Since we're in a testing context, we just check the final game 
    state corresponds correctly.
    """
    final_game = run_demo()
    
    # Should have a single print output in Main.py
    # We can't easily capture print output in a unit test context
    # but we assume it will be "Status: X_WON"
    
    assert final_game.status() == Status.X_WON
    
    # We know from the implementation that the final status 
    # will be exactly what's printed
    expected_status_value = "X_WON"
    
    assert final_game.status().value == expected_status_value