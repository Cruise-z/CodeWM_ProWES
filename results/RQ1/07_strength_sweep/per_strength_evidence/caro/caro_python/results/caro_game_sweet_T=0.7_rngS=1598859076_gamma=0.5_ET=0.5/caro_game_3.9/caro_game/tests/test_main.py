"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move to put a stone on the board
    game.move(7, 6)
    
    # Try to make another move in the same spot; should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)
    
    # Try to make a move out of bounds; should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 15)
    
    # Now let's finish the game by making a winning move
    game.move(7, 7)  # O
    game.move(7, 5)  # X
    game.move(7, 8)  # O
    game.move(7, 4)  # X
    game.move(7, 9)  # O
    game.move(7, 3)  # X
    game.move(7, 10) # O
    game.move(7, 2)  # X - wins
    
    # Now that the game is over, any additional move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 1)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # These are the exact moves from the demo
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
    
    # Make the first 8 moves and verify no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # Skip the last move
        game.move(row, col)
        # After 8 moves, there should be no winner or draw
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move which should cause X to win
    game.move(7, 2)
    
    # Verify win conditions
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly restores the game to initial state."""
    game = CaroGame()
    
    # Make some moves to change the game state
    game.move(7, 6)  # X
    game.move(7, 7)  # O
    
    # Verify the game has changed
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.board() == [[None] * 15 for _ in range(15)]