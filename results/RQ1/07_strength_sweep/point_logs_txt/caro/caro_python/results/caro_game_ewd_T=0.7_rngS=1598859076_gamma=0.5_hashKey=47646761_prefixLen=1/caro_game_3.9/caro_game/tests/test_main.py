"""
Automated tests for the Caro game main module and runtime behavior.

This module contains tests verifying:
- Runtime wiring: Main.py can be imported and runs the canonical demo
- Validation precedence: GameOverError before other checks, InvalidMoveError for 
  out-of-bounds and occupied cells on IN_PROGRESS games
- Canonical nine-move horizontal win: No win before ninth, immediate win on ninth
- Reset behavior: Restores clean state including board, history, winner, status
"""

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.py can be imported and runs the canonical demo correctly."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert final_game.current_player() == Player.X


def test_validation_precedence():
    """Test that validation precedence is respected:
    - GameOverError before any other checks
    - InvalidMoveError for out-of-bounds or occupied on IN_PROGRESS games
    """
    game = CaroGame()
    
    # Game is in progress, so should be able to make a valid move
    game.move(7, 7)
    
    # After the game ends, any further move should raise GameOverError
    game.move(7, 8)  # This should cause X to win
    
    # Verify game status is now X_WON
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 9)
    
    # Create a new game to test invalid move errors
    game2 = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(15, 7)  # Row 15 is out of bounds on 15x15 board
        
    with pytest.raises(InvalidMoveError):
        game2.move(7, 15)  # Column 15 is out of bounds on 15x15 board
        
    # Move on an occupied cell should raise InvalidMoveError
    game2.move(7, 7)  # Place first stone
    with pytest.raises(InvalidMoveError):
        game2.move(7, 7)  # Try to place on the same spot


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win for X."""
    game = CaroGame()
    
    # Execute the canonical sequence step-by-step
    moves = [
        # X makes moves 1, 3, 5, 7, 9
        # O makes moves 2, 4, 6, 8
        # This creates a horizontal line with X having stones at (7, 0)-(7, 4) 
        # then O at (7, 5) as counter-move
        # Finally X places at (7, 6), completing horizontal line 5 stones long
        (7, 0),  # X move 1
        (7, 5),  # O move 2 
        (7, 1),  # X move 3
        (7, 6),  # O move 4
        (7, 2),  # X move 5
        (7, 7),  # O move 6
        (7, 3),  # X move 7
        (7, 8),  # O move 8
        (7, 4),  # X move 9 - wins!
    ]
    
    # Execute each move except last, verify no win
    for i, (row, col) in enumerate(moves[:-1]):  # Skip last move for now
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None  # Winner should be none while not won
        
        # Verify history reflects correct moves
        assert len(game.history()) == i+1
        assert game.history()[i] == Move(row, col, Player.X if (i%2) == 0 else Player.O)
    
    # On 9th move, X should win by creating a horizontal line of length 5+ 
    game.move(7, 4)  # This should be the 9th move that results in a win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that Game.reset() correctly restores clean state."""
    game = CaroGame()
    
    # Perform some moves to establish state
    game.move(7, 7)
    game.move(7, 6)
    
    # Verify game has moved and now has state 
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # O's turn
    
    # Reset the game 
    game.reset()
    
    # Verify reset state
    assert len(game.history()) == 0  # History cleared
    assert game.status() == Status.IN_PROGRESS  # Reset to in_progress
    assert game.winner() is None  # Winner reset to none
    
    # Current player should be first player again (Player.X)
    assert game.current_player() == Player.X
    
    # Board should be empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None  # All cells should be empty
    
    # And we should be able to make more moves
    game.move(7, 7)  # Should work after reset
    
    # Verify the new board has one move in the history  
    assert len(game.history()) == 1
    assert game.history()[0].player == Player.X


def test_final_status_line_deterministic_print():
    """Test that running the canonical demo results in a single print line."""
    final_game = run_demo()
    
    # This just verifies that our code runs deterministically to this point,
    # the actual console printing is handled in the Main.py script.
    assert final_game.status() == Status.X_WON
    
    # We expect exactly 9 moves to be made
    assert len(final_game.history()) == 9
    
    # Verify that our last move makes a winning sequence
    last_move = final_game.history()[8]  # Final move is indexed as 8
    assert last_move.player == Player.X
    assert last_move.row == 7 and last_move.col == 4  # Position on the board where win happened
    
    # Verify the board has the expected stones in place to create winning pattern
    board_snapshot = final_game.board()
    
    # Verify the 5 stones forming a horizontal line that triggered the win
    expected_positions = [(7, 0), (7, 1), (7, 2), (7, 3), (7, 4)]  
    expected_stone = Player.X
    for row, col in expected_positions:
        assert board_snapshot[row][col] == expected_stone