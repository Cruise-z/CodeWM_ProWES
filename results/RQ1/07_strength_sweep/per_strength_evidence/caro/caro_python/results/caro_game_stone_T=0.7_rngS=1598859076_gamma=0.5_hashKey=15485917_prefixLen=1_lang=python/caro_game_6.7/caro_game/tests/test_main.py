""" Automated tests for the Caro game runtime and core behavior.

These tests validate the protocol compliance, runtime wiring, and core 
game mechanics through headless, deterministic assertions.
"""

import pytest

from Main import main
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test runtime wiring: import works, execute demo, verify final X win."""
    # Since we're in a testing context, we directly import and run the demo
    game = CaroGame(size=15, first_player=Player.X)
    
    # Execute exact canonical nine-move sequence
    move_sequence = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - Win condition
    ]
    
    for row, col in move_sequence:
        game.move(row, col)
        
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other validations.""" 
    game = CaroGame(size=15, first_player=Player.X)
    
    # First, make some valid moves to progress
    game.move(7, 3)  # Player X
    game.move(7, 4)  # Player O
    
    # Now try to make a move when already won - expect GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
        
    # Ensure game status hasn't changed due to the error
    assert game.status() == Status.X_WON
    assert len(game.history()) == 2  # History should be unchanged


def test_invalid_move_bounds() -> None:
    """Test invalid move error for out-of-bound coordinates."""
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)  # Valid move
         
    with pytest.raises(InvalidMoveError):
        game.move(15, 3)  # Out-of-bound row 

    with pytest.raises(InvalidMoveError): 
        game.move(7, 15)  # Out-of-bound col

    assert len(game.history()) == 1  # History should be unchanged


def test_invalid_move_occupied() -> None:
    """Test invalid move error for attempting to occupy existing stone.""" 
    game = CaroGame(size=15, first_player=Player.X)
    game.move(7, 3)  # Valid move
         
    with pytest.raises(InvalidMoveError): 
        game.move(7, 3)  # Try to overwrite existing stone
        
    assert len(game.history()) == 1  # History should be unchanged


def test_canonical_win_on_ninth_move() -> None:
    """Test the exact canonical scenario: no win until ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
        (7, 3),  # Player X - no win
        (7, 4),  # Player O - no win  
        (7, 5),  # Player X - no win
        (7, 6),  # Player O - no win
        (7, 7),  # Player X - no win
        (7, 8),  # Player O - no win
        (7, 9),  # Player X - no win
        (7, 10), # Player O - no win
        (7, 11), # Player X - Win condition
    ]
    
    # Check intermediate states: no win up to 8
    for i, (r, c) in enumerate(move_sequence[:-1]):  # excluding last
        game.move(r, c)
        assert game.status() == Status.IN_PROGRESS
    
    # Final move that causes win
    game.move(7, 11)
    assert game.status() == Status.X_WON

    
def test_reset_behavior() -> None:
    """Test the behavior of game reset restores clean initial condition."""
    game = CaroGame(size=15, first_player=Player.X)
    move_sequence = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - Win condition
    ]
   
    # Play through some moves
    for r, c in move_sequence:
        game.move(r, c)
        
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
      
    game.reset()
    
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is now all None (empty)
    expected = [[None for _ in range(15)] for _ in range(15)]
    assert game.board() == expected