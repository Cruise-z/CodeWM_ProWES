"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game through
protocol-level tests that ensure runtime wiring, core rules, and
error handling work as expected.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo and capture the final game state
    final_game = run_demo()
    
    # Verify the game status is X_WON as expected from the canonical sequence
    assert final_game.status() == Status.X_WON
    
    # Verify the board reflects the final state (horizontal win for X)
    board_state = final_game.board()
    assert board_state[7][2] == Player.X  # The winning move
    assert board_state[7][3] == Player.X
    assert board_state[7][4] == Player.X
    assert board_state[7][5] == Player.X
    assert board_state[7][6] == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify last move in history is the winning move
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 2
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame(first_player=Player.X)
    
    # First move should be valid
    game.move(7, 7)
    
    # Game over error should be raised immediately if we try to move after game ends
    # We'll simulate a win condition to trigger game over
    # Make moves to put X in winning position
    game.move(7, 6)
    game.move(7, 5)
    game.move(7, 4)
    game.move(7, 3)
    
    # This move should cause X to win
    game.move(7, 2)
    
    # Now game should be over with X_WON
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Reset the game to test InvalidMoveError conditions
    game.reset()
    
    # Try to make an invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try another invalid move (out of bounds)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try yet another invalid move (occupied cell)
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the exact sequence from the demo
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins
    ]
    
    # Play the first 8 moves, checking that game remains in progress
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        # After each move, verify the board shows the correct placement
        board = game.board()
        if i % 2 == 0:  # X's turn
            assert board[row][col] == Player.X
        else:  # O's turn
            assert board[row][col] == Player.O
            
    # Make the winning move
    game.move(7, 2)
    
    # The game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history is complete
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Perform some moves to change the state
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 5)
    
    # Verify game is no longer in initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Should be O's turn
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify all aspects of reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Should be X's turn again
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can make moves again
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert game.history()[0].player == Player.X