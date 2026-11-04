"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns a terminal game state."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the game is no longer in progress
    assert final_game.status() != Status.IN_PROGRESS
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9


def test_validation_precedence():
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move to put us in progress
    game.move(7, 5)
    
    # Try to make another move - this should work
    game.move(7, 6)
    
    # Now, try to make a move when game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 7)
    
    # Reset the game to test further conditions
    game.reset()
    
    # Try out-of-bounds move - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try move outside board bounds - should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # 15 is out of bounds for 15x15 board
        
    # Try move on occupied cell - should raise InvalidMoveError
    game.move(7, 5)
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Cell already occupied


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Make moves 1 through 8
    moves = [
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X
        (7, 4),  # O
    ]
    
    # Make first 8 moves, ensuring no wins yet
    for row, col in moves:
        game.move(row, col)
        # After 8 moves, game should still be in progress
        assert game.status() == Status.IN_PROGRESS
    
    # Make the ninth move to complete a horizontal win for X
    game.move(7, 12)  # X - this should win
    
    # Verify the win has occurred and winner is X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Make several moves
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    
    # Store original state
    original_board = game.board()
    original_history = game.history()
    original_status = game.status()
    original_winner = game.winner()
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    reset_board = game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game state is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # Verify we're back to first player
    assert game.current_player() == game._first_player
    
    # Verify that board state has truly changed
    assert reset_board != original_board
    assert game.history() != original_history
    assert game.status() != original_status
    assert game.winner() != original_winner