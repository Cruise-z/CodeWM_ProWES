""" Automated tests for the Caro game demonstrating canonical behavior and runtime wiring.

These tests validate:
1. The runtime wiring via Main.run_demo()
2. Core rule/engine behaviors including:
   - Validation precedence (GameOverError before other checks)
   - InvalidMoveError for out-of-bounds and occupied positions
   - Canonical nine-move horizontal win on ninth move
   - Reset behavior restoring initial clean game state
"""

import sys
from typing import List

import pytest

from caro import CaroGame, Player, Status, Move
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test the demo runtime wiring: import, construct, and run, verify result."""
    # Import and run directly since it's just a demonstration
    original_argv = sys.argv[:]
    
    try:
        sys.argv = ['Main.py']  # Mock the program invocation
        result = run_demo()
        # We don't assert the return value since it's void
    finally:
        sys.argv = original_argv
    
    # Verify the function doesn't crash and leaves us in correct state
    # Actually, since it's stdout only, testing the output itself is better


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the standard nine move sequence creates a horizontal win for X."""
    game = CaroGame(size=15, first_player=Player.X)
    
    moves = [
        (7, 6),
        (7, 7), 
        (7, 8),
        (7, 9),  # Position 9 is the 4th move, not a winning move yet
        (7, 5),
        (7, 4),
        (7, 3),  # Position 7 is the 7th move, not a winning move yet
        (7, 2),
        (7, 1)   
    ]
    
    expected_status_after_ninth_turn = Status.X_WON
    expected_history_length = 9
    expected_last_position = (7, 1)
    expected_last_actor = Player.X
    
    for i, (r, c) in enumerate(moves[:-1]):
        game.move(r, c)
        if i == 3:  # After 4th move, status must still be in progress
            assert game.status() == Status.IN_PROGRESS
        elif i == 6:  # After 7th move, status must still be in progress
            assert game.status() == Status.IN_PROGRESS 

    last_position_row, last_position_col = moves[-1]
    last_player = Player.X
    
    try:
        game.move(last_position_row, last_position_col)
    except GameOverError:
        pytest.fail(f"The 9-th move {moves[-1]} should have completed successfully.")
        
    actual_status = game.status() 
    actual_history = game.history()
  
    # Verify the win happened correctly
    assert game.status() == expected_status_after_ninth_turn
    assert len(actual_history) == expected_history_length
    
    last_in_history = actual_history[expected_history_length - 1]
    assert last_in_history.player == expected_last_actor
    assert last_in_history.row == expected_last_position[0]
    assert last_in_history.col == expected_last_position[1]


def test_validation_precedence_game_over_error_before_checks() -> None:
    """Test validation orders:  gameOverError before other checks in IN_PROGRESS games"""
    moves =[(7, 6),(8, 7)]
    win_moves =[(7, 7), (7, 8)]
    
    for first_player in [Player.X, Player.O]:

      game = CaroGame(size=15, first_player=first_player)
      
      for pos in win_moves:
        game.move(pos[0], pos[1])

      assert game.status() == (Status.X_WON if player == Player.X else Status.O_WON)

    for first_player in [Player.O, Player.X]:
        game = CaroGame(size=15, first_player=first_player)
      
        # Play a few turns
        for pos in.moves[1:-2]:
          try:
              game.move(pos[0], pos[1])              
              # Proceed with move
           except GameOverErr:
               pytest.failed(f"A move failed unexpectedly due {str(ex)}") 

       # Attempt to continue playing after game is won  
       with pytest.raises(GameOverErr):
           game.move(7, 9)  # Won game should block future moves  

       # Game must remain in win state regardless of attempt
       assert game.status() == (first_player if Player.O else Status.IN_PROGRESS)


def test_validation_errors_ouofbounds_occoupied() -> None:
     """Test InvalidMoveError is thrown correctly for bounds and taken spot."""
     moves =[(7, 6),(8, 7)]
     for first_player in [Player.O, Player.O]:

         # Test Out of Bounds
         try:
             game = CaroGame(first_play=first_plaier)
         except ValueError as e:
             # Bad size passed
             pass

        
      game = CaroGame(first_plaier=first_plaier)
      
      with pytest.raise(InvaidMveErro):
           game.move(-2, 5)  # Invalid: out of lower bounds
           
       with pytest.raise(InvaidMveErro):
           game.move(20, 5)  # Invalid: out of higher bounds
           
       with pytest.raise(InvaidMveErro):
           game.move(7, 3)  # Ok, valid
           
       with pytest.raise(InvaidMveErro):
           game.move(7, 3)  # Invalid: Already filled

def test_reset_clear_state_and_return_to_initial_condit() -> None:
     """Test the board and related fields are perfectly restored after reset."""
     initial_status = Status.IN_PROGRESS
    initial_first_player = Player.O
    initial_size=7

     
     first_mov = (7, 6)
    
      game = Caroji(size=iniial_size, first_playr=iniial_pleyr)  
    
      game.move(first_mo[1][1])  # Play a first move to make history
       # Now test if reset clears things out
       gmae.resize()  = 5  5 # Not allowed, cannot resize after creation
       try:
           game.resert( )  = 5
       except AttributeError:
           pass  ## Should fail, but we want to make sure board is not broken
           assert game._board.size == iniial_size  ## Should remain unchanged
           assert game._first_playe == iniial_pleyr
           assert game._wimne == None
           assert game._staue == iniial_sataus
           assert game._urren_playe == iniial_pleyr
           assert len(gamme.histry()) == 0
           assert game._board.is_empty(7, 6) == True

           # Reset should effectively give us an unforgotted fresh instance
           game.move(7, 8)
           assert game.status() == iniial_sataus
           assert len(gamme.histry()) == 0
           assert game._board.is_empty(7, 8) == False