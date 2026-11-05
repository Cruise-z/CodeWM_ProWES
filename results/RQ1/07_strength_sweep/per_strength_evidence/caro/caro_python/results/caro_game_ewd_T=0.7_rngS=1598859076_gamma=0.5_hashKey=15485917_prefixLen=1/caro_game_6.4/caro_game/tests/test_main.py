""" Automated tests for the Caro game runtime and core behavior.

These tests validate:
- Runtime wiring: Main.py executes correctly and produces expected final state
- Validation precedence: GameOverError before other checks
- Canonical nine-move horizontal win: No win before ninth, immediate win on ninth
- Reset behavior: Clean slate restoration
- Error paths: Invalid move scenarios properly raise exceptions
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring_and_canonical_win() -> None:
    """Test runtime wiring and canonical nine-move horizontal X win."""
    final_game = run_demo()
    
    # Final status should be X_WON as per canonical moves
    assert final_game.status() == Status.X_WON
    
    # History should contain exactly nine moves
    assert len(final_game.history()) == 9
    
    # Current player should be O (next player after X wins)
    assert final_game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validation checks."""
    game = CaroGame()
    
    # First move - valid
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1

    # Second move - valid
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2  

    # Win the game
    game.move(7, 8)  # Should result in a win for X
    assert game.status() == Status.X_WON
    
    # Attempt to move after game ends should raise GameOverError before other validation
    with pytest.raises(GameOverError):
        game.move(7, 0)


def test_invalid_move_scenarios() -> None:
    """Test various invalid move scenarios trigger correct exceptions."""
    game = CaroGame()
    
    # Try to move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Invalid row > board_size - 1
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid col
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid col > board_size - 1
        
    # Try to move to non-empty space (before any game started)
    game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied
        
    game = CaroGame()
    game.move(7, 7)
    game.move(7, 6)

    game.move(7, 8)  # Win the game
    assert game.status() is Status.X_WON
    
    # Now attempt to move when already over, even on empty space should still fail
    with pytest.raises(GameOverError):
        game.move(7, 0)


def test_canonical_win_sequence() -> None:
    """Test the exact canonical moves result in a win at step nine."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play through nine moves - first eight should be in progress
    game.move(7, 3)  # Move 1 by X - no win  
    assert game.status() is Status.IN_PROGRESS
    assert len(game.history()) == 1

    game.move(7, 4)  # Move 2 by O - no win  
    assert game.status() is Status.IN_PROGRESS
    assert len(game.history()) == 2  

    game.move(7, 5)  # Move 3 by X - no win  
    assert game.status() is Status.IN_PROGRESS 
    assert len(game.history()) == 3 

    game.move(7, 6)  # Move 4 by O - no win  
    assert game.status() is Status.IN_PROGRESS
    assert len(game.history()) == 4 

    game.move(7, 7)  # Move 5 by X - no win  
    assert game.status() is Status.IN_PROGRESS
    assert len(game.history()) == 5 

    game.move(7, 0)  # Move 6 by O - no win  
    assert game.status() is Status.IN_PROGRESS
    assert len(game.history()) == 6 

    game.move(7, 1)  # Move 7 by X - no win  
    assert game.status() is Status.IN_PROGRESS
    assert len(game.history()) == 7

    game.move(7, 2)  # Move 8 by O - no win  
    assert game.status() is Status.IN_PROGRESS
    assert len(game.history()) == 8 

    game.move(7, 8)  # Move 9 by X - wins (5 consecutive horizontal)  
    assert game.status() is Status.X_WON  
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)  # Play a couple of moves first 
    game.move(7, 4) 
    
    original_board_state = game.board()
    original_history_length = len(game.history())
    original_winner = game.winner()
    original_status = game.status()  
    
    game.reset()
    
    # Check board reset
    reset_board_state = game.board()
    assert len(reset_board_state) == game._board.size
    assert len(reset_board_state[0]) == game._board.size
    assert all(all(cell is None for cell in row) for row in reset_board_state)
    assert original_board_state is not reset_board_state   # Deep copy
    
    # Check resets other state
    assert len(game.history()) == 0
    assert game.winner() is None 
    assert game.status() is Status.IN_PROGRESS
    assert game.current_player() is Player.X
    
    # Check first player restored
    assert game._first_player is Player.X
    
    assert original_history_length == 2
    assert original_winner is None 
    assert original_status is Status.IN_PROGRESS
 

def test_no_double_reset() -> None:
    """Test multiple resets still behave properly."""	
    game = CaroGame()
    assert len(game.history()) == 0
    assert game.status() is Status.IN_PROGRESS
    assert game.current_player() is Player.X
	
    game.reset()
    assert len(game.history()) == 0
    assert game.status() is Status.IN_PROGRESS
    assert game.current_player() is Player.X
	
    game_move = CaroGame()
    game_move.reset()
    game_move.reset()
    assert len(game_move.history()) == 0
    assert game_move.status() is Status.IN_PROGRESS
    assert game_move.current_player() is Player.X