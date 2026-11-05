"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and results in X_WIN."""
    # Run the canonical demo sequence
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the nine-move sequence
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was indeed made by Player.X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WIN
    
    # Attempting a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Out of bounds moves should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size column


def test_invalid_move_occupied():
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game = CaroGame()
    
    # Make first move successfully
    game.move(7, 7)
    
    # Trying to move to the same position should fail
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence produces a horizontal win on ninth move."""
    game = CaroGame()
    
    # Define the canonical moves leading to horizontal win for X on ninth move
    moves = [
        (7, 7),  # Move 1: X 
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X
        (7, 3),  # Move 8: O
        (7, 11)  # Move 9: X - wins horizontally
    ]
    
    # Play all moves except the last one
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        
        # Should still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Make the ninth and final move that causes win
    game.move(7, 11)  
    
    # Should now have a winner and status should be X_WON
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset brings the game back to initial clean state."""
    game = run_demo()  # Start with a game that ended with X win
    
    # Reset the game 
    game.reset()
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert game.history() == []
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X