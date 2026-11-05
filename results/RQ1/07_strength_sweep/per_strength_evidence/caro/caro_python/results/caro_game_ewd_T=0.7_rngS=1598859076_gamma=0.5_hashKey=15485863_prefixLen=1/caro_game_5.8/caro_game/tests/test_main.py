"""Automated tests verifying the runtime wiring and core game behaviors."""

import pytest
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win():
    """Test that the canonical demo runs correctly and produces expected outcome."""
    final_game = run_demo()
    
    # Verify final status is X_WON as expected from the canonical moves
    assert final_game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves 
    assert len(final_game.history()) == 9
    
    # Verify current player is still X since game ended
    assert final_game.current_player() == Player.X
    
    # Verify winner is Player.X
    assert final_game.winner() == Player.X
    
    # Verify that a fresh game starts in correct initial state
    fresh_game = CaroGame(first_player=Player.X)
    assert fresh_game.status() == Status.IN_PROGRESS
    assert fresh_game.current_player() == Player.X
    assert fresh_game.winner() is None
    assert len(fresh_game.history()) == 0
    assert fresh_game.board() == [[None] * 15 for _ in range(15)]


def test_validation_precedence():
    """Test that GameOverError is raised before other validations during IN_PROGRESS."""
    game = run_demo()  # Finish the canonical game to get to terminal state
    
    # Should now throw GameOverError for any subsequent move attempts 
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError occurs appropriately for out of bound or occupied cells."""
    game = CaroGame(first_player=Player.X)
    
    # Test out of bound move - this should fail
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    with pytest.raises(InvalidMoveError):
        game.move(16, 16)

    # Test moving to occupied cell
    game.move(7, 7) # Make first move successfully
    with pytest.raises(InvalidMoveError):
        game.move(7, 7) # Try to re-place at same spot


def test_reset_behavior():
    """Test that reset cleans the board and restores game to pristine start state.""" 
    game = run_demo() # Get to terminal state
    
    game.reset() # Reset the finished game  
    
    # Board must be completely empty
    assert all(all(cell is None for cell in row) for row in game.board())
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Current state indicators go back to start state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should default to first player
  

def test_canonical_nine_move_horizontal_win():
    """Ensure nine moves result in horizontal win only on the ninth (canonical pattern)."""
    game = CaroGame(first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
    
    # Play first 8 moves (no winners yet)
    for i in range(1, 9): # Using 1-based for readability, first move is (7,7) 
        row = 7  # Always use middle
        col = 7 + i if i % 2 == 0 else 7 - i  # Alternate around 7
        
        # Alternate between players and check each step
        current = game.current_player()
        game.move(row, col)

        # Should remain in progress after first 8 moves 
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert game.current_player() == Player.O if current == Player.X else Player.X
    
        
    # Now play final ninth winning move - place X in position that creates 5 horizontal stones 
    game.move(7, 11) # From canonical moves: (7,11) makes 9 in horizontal row 
    
    assert game.status() == Status.X_WON  # Should win now
    assert game.winner() == Player.X
    assert game.current_player() == Player.X  # Still x due to logic not toggling after win


# Extra tests to ensure game mechanics behave properly under edge case scenarios  
def test_game_not_over_after_reset_still_accepts_move():
    """Ensure after a game finishes and is reset, it can accept new moves still."""
    game = run_demo() # Finish a game to terminal state
    
    assert game.status() == Status.X_WON  # Should originally finish as X win 
    
    game.reset() # Reset to pristine
    
    assert game.status() == Status.IN_PROGRESS # Should now begin again
    
    game.move(7, 7) # Make first move successfully
    
    assert game.status() == Status.IN_PROGRESS # Still not over after first move