"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and results in X_WIN."""
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Verify that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify that the last move (7, 11) was indeed played by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence():
    """Test that GameOverError is raised before other validations on finished games."""
    game = run_demo() # Creates game with X win after 9 moves
    
    # At this point the game should be over with X_WIN status
    assert game.status() == Status.X_WON
    
    # Attempts to play should raise GameOverError before other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out of bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15) # Out of upper bound column
    
    # Test move on already occupied cell (should raise InvalidMoveError)
    game.move(7, 7) # Valid first move by X
    with pytest.raises(InvalidMoveError):
        game.move(7, 7) # Invalid, occupied cell
    
    # Test game continues correctly after a failed move attempt (no change in state)
    assert game.current_player() == Player.O
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_reset_behavior():
    """Test that reset brings the game back to an initial clean state.""" 
    game = run_demo() # Start and complete a canonical game to establish state
    
    # Reset the game to clear board and history
    game.reset()
    
    # Board should be completely empty
    board_snapshot = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[row])):
            assert board_snapshot[row][col] is None

    # History should be cleared
    assert len(game.history()) == 0
    
    # Current player should be restored to first player
    assert game.current_player() == Player.X
    
    # Game status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None