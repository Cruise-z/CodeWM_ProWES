"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert final_game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the board state reflects the moves
    board_state = final_game.board()
    # Check that the winning move was made by X at (7, 10)
    assert board_state[7][10] == Player.X


def test_validation_precedence() -> None:
    """Test that validation precedence is correctly enforced."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 5)
    
    # Try to make another move - should work
    game.move(7, 6)
    
    # Now, try to make a move after game is over - should raise GameOverError
    # Complete a win condition for X
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 4)  # This completes a line of 5 for X
    # At this point, game should be in X_WON state
    
    # Try to make another move after game is over - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(6, 6)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during IN_PROGRESS games."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 5)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)  # Row out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)  # Col out of bounds
    
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)  # Col out of bounds
    
    # Test occupied cell move
    game.move(7, 5)  # Make a valid move first
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Try to move to the same cell


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # The sequence is designed to produce a horizontal win for Player X on the ninth move
    game = CaroGame()
    
    # Moves in the sequence
    moves = [
        (7, 5),  # First move by X
        (7, 6),  # Second move by X
        (7, 7),  # Third move by X
        (7, 8),  # Fourth move by X
        (7, 9),  # Fifth move by X
        (7, 4),  # Sixth move by X (completing line of 5)
        (6, 5),  # Seventh move by O
        (6, 6),  # Eighth move by O
        (7, 10), # Ninth move by X (winning move)
    ]
    
    # Execute the moves and check state transitions
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # After first 5 moves, no win should occur
        if i < 5:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # After 6 moves, still no win (6th move completes line but not win)
        elif i == 5:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # After 7 moves, still no win (7th move by O)
        elif i == 6:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # After 8 moves, still no win (8th move by O)
        elif i == 7:
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
        
        # After 9 moves, X should have won (9th move completes win)
        elif i == 8:
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that the reset method properly restores the game to its initial state."""
    # Start with a fresh game
    original_game = CaroGame()
    
    # Make some moves
    original_game.move(7, 5)
    original_game.move(7, 6)
    
    # Verify state before reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.O  # X went first, so O is current now
    assert len(original_game.history()) == 2
    assert original_game.winner() is None
    
    # Reset the game
    original_game.reset()
    
    # Verify state after reset
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.current_player() == Player.X  # Should be back to first player
    assert len(original_game.history()) == 0
    assert original_game.winner() is None
    
    # Board should be empty
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None