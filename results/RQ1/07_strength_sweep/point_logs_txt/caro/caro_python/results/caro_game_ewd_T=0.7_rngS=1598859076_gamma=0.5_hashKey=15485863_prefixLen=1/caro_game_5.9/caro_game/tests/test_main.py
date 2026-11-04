"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and results in X_WIN."""
    final_game = run_demo()
    
    # Assert that the final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Assert that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Assert that the last move was indeed the winning one
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8
    

def test_validation_precedence():
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should result in X_WON after 9 moves

    # Attempting a move after game over should immediately raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column
    
    # Test move on occupied cell (should raise InvalidMoveError)
    game.move(7, 7)  # Make first move successfully
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Try to reoccupy same spot


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence results in horizontal win on ninth move."""
    game = CaroGame(first_player=Player.X)
    
    # Make first 8 moves without a win
    for i in range(8):
        row, col = (7, i)
        game.move(row, col)
        # Should always still be in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
    # Make 9th move which should result in X win horizontally at (7, 8)
    game.move(7, 8) 
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset brings the game back to an initial clean state.""" 
    game = run_demo()  # Start and complete the canonical game

    # Reset the game 
    game.reset()
    
    # Board should be completely empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None

    # History should be cleared
    assert game.history() == []
    
    # Current player should be the first player
    assert game.current_player() == Player.X
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None