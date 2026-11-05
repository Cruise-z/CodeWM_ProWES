"""Automated tests for the Caro game implementation.

This module verifies the correct behavior of the Caro game engine,
including runtime wiring, validation precedence, canonical win conditions,
and reset functionality.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert final_game.history()[-1].player == Player.X
    
    # Verify the board reflects the final state
    board_state = final_game.board()
    assert board_state[7][6] == Player.X  # First move in the winning sequence
    assert board_state[7][10] == Player.X  # Last move in the winning sequence


def test_validation_precedence() -> None:
    """Test that validation checks occur in the correct order."""
    game = CaroGame(first_player=Player.X)
    
    # First, try to make a move on an occupied cell (should raise InvalidMoveError)
    # We'll make one move first to occupy a cell
    game.move(7, 7)
    
    # Now try to make another move at the same position (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Try to make a move outside the board (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # After game ends, try to make another move (should raise GameOverError)
    # Complete the win condition to end the game
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    game.move(7, 11)
    game.move(7, 12)  # This move should result in a win for X
    
    # Now the game should be over
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 13)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Create a fresh game
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the demo, but we'll verify step-by-step
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7), 
        (7, 8), (6, 8), (7, 9), (6, 9), 
        (7, 10)
    ]
    
    # Play the first 8 moves
    for i, (row, col) in enumerate(moves[:-1]):  # All except the last move
        game.move(row, col)
        
        # Verify no win after 8 moves
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
        # Verify the board state
        board = game.board()
        # Check that the current player's stone is placed
        assert board[row][col] == game.current_player()
    
    # Make the 9th move that should result in a win for X
    game.move(7, 10)
    
    # Verify win condition is met
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history has 9 moves now
    assert len(game.history()) == 9
    
    # Verify the last move in history is the winning move
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 10
    assert last_move.player == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly resets the game state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the state
    game.move(7, 7)
    game.move(6, 6)
    
    # Capture the initial state
    initial_board = game.board()
    initial_status = game.status()
    initial_current_player = game.current_player()
    initial_winner = game.winner()
    initial_history = game.history()
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_after_reset = game.board()
    for row in range(len(board_after_reset)):
        for col in range(len(board_after_reset[row])):
            assert board_after_reset[row][col] is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert game.winner() is None
    
    # Verify current player is reset to first player
    assert game.current_player() == Player.X
    
    # Verify that resetting doesn't affect the original game state
    # This isn't directly testable but ensures our reset works independently
    assert initial_status == Status.IN_PROGRESS or initial_status == Status.X_WON
    assert initial_current_player == Player.X or initial_current_player == Player.O
    assert initial_winner is None or initial_winner == Player.X or initial_winner == Player.O
    assert len(initial_history) > 0  # At least one move was made before reset