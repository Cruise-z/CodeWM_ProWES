""" Automated tests for the Caro game demonstrating runtime wiring and core behavior.

These tests cover:
- Basic runtime wiring through Main.py and caro package
- Canonical nine-move horizontal X win scenario
- Validation precedence (GameOverError before other checks)
- Error handling for InvalidMoveError on out-of-bounds/occupied
- Reset behavior restoration to initial clean state
- Game status assertions based on final game outcome
"""

import pytest
from caro import CaroGame, Player, Status, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring_and_canonical_win():
    """Test runtime bootstrapping and canonical nine-move horizontal X win."""
    # Execute the demo which performs 9 moves and ends with X victory
    final_game = run_demo()
    
    # Validate game status after the demo
    assert final_game.status() == Status.X_WON
    
    # Validate the history contains exactly nine moves with correct player alternation
    history = final_game.history()
    assert len(history) == 9
    
    expected_players = [Player.X, Player.O] * 4 + [Player.X]
    assert [move.player for move in history] == expected_players
    assert [move.row for move in history] == [7] * 9


def test_validation_precedence():
    """Test move validations follow strict order: GameOverError before others."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 4)  # First move valid
    
    # Try to move when already won (should raise GameOverError before checking bounds)
    with pytest.raises(GameOverError):
        game.move(100, 100)  # Invalid coordinates, but should be irrelevant

    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 4)  # First move valid
    
    with pytest.raises(GameOverError):
        game.move(7, 4)  # Occupied cell (after previous move), but should be irrelevant

def test_invalid_move_handling():
    """Test various error conditions raise InvalidMoveError appropriately during IN_PROGRESS games."""

    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 4)  # Valid first move - no state corruption expected

    # Out-of-bound moves trigger InvalidMoveError immediately 
    with pytest.raises(InvalidMoveError):
        game.move(-1, 4)  # Invalid row index
          
    with pytest.raises(InvalidMoveError): 
        game.move(7, 30)  # Invalid column index  

    with pytest.raises(InvalidMoveError): 
        game.move(15, 4)  # Invalid row index  

    with pytest.raises(InvalidMoveError): 
        game.move(7, -1)  # Invalid column index  

    game = CaroGame(size=5, first_player=Player.X)

    game.move(1, 0)  # Valid move
    game.move(1, 3)  # Valid move
          
    with pytest.raises(InvalidMoveError): 
        game.move(1, 0)  # Occupied cell

    
def test_canonical_win_on_ninth_move():
    """Test the exact move pattern that creates X victory on the eighth move."""
    game = CaroGame(size=15, first_player=Player.X)
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 4)  # Move #1 - player X
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 3)  # Move #2 - player O  
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 5)  # Move #3 - player X
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 2)  # Move #4 - player O 
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 6)  # Move #5 - player X
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 1)  # Move #6 - player O  
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 7)  # Move #7 - player X
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 0)  # Move #8 - player O  
    assert game.status() == Status.IN_PROGRESS
          
    game.move(7, 8)  # Move #9 - player X wins!
    assert game.status() == Status.X_WON

    
def test_reset_behavior():
    """Test the reset functionality restores clean initial game properties."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 4)  # Perform a couple steps
          
    game.reset()  
    assert game.status() == Status.IN_PROGRESS
          
    assert len(game.history()) == 0
          
    assert game.current_player() == Player.X
    
    assert game.winner() is None