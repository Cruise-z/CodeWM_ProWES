"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before any other checks)
- Invalid move error conditions (bounds and occupied)
- Canonical horizontal win sequence
- Reset behavior restoration of clean state
"""

import pytest
from tests.test_main import Main
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring demo_completes_and_returns_terminal_state():
    """
    Verify that Main.run_demo() can construct and run the canonical sequence,
    resulting in a final X_WON status.
    """
    game = Main.run_demo()
    
    # Verify game ends in X_WON status
    assert game.status() == Status.X_WON
    
    # Verify history length is exactly 9
    assert len(game.history()) == 9
    
    # Verify the final player is X (since last move by X)
    assert game.current_player() == Player.X


def test_validation_precedence_over_other_validators():
    """
    Ensure GameOverError is checked before any other validators.
    """
    game = CaroGame()
    
    # Complete the canonical sequence
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (1, 0), (1, 1), (1, 2), (1, 3)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should be won by now
    assert game.status() == Status.X_WON
    
    # Trying a move at this late-stage should raise GameOverError
    with pytest.raises(GameOverError) as excinfo:
        game.move(0, 5)
    
    expected_message = "Game already ended."
    assert str(excinfo.value) == expected_message


def test_out_of_bounds_moves_trigger_InvalidMoveError_during_IN_PROGRESS_game():
    """
    Verify that moves outside the board bounds raise an.Invalid.Move Error during IN_PROGRESS games.
    """
    game = CaroGame()
    
    invalid_positions = [
       # Out-of-bound negatives
       (-1,  5 ),
      ( 5,  -1),
    
       # Out-of-bound beyond size (15 x 15)
        (15,  5 ),
      ( 5,  15 ),
    ]
    
    for row,  col in invalid_positions:
        with pytest.raises(InvalidMoveError) as excinfo:
           game.move(row,  col)
    
        assert "out of board bounds" in str(  excinfo. value)


def test_occoupied_position_trigers_InvalidMoveError_durring_IN_PROGRESS_game():
    """
    Verify that moves to occupied cell positions raise an.Invalid.Move Error 
    if called in an IN_PROGRESS game state.
     """
    game = CaroGame()
    
   
   # Place the  initial move to occupy (0,  5)
   game .move(0,  5)
   
   # Trying a again move at (0,  5) should fail
   with   pytest.raises(InvalidMoveError)  as excinfo :
       game .move(0,  5)
   
   assert  "already occupied"in str(excinfo .value )


def test_nine_move_sequence_results_hori_win_exact_on_nine_moves_only_not_fourteen_moves() :
   """
   Verifies the canonical nine-move sequence produces a horizontal win only when 
   played to exact count; i. e, not before the ninth, nor afterward.
   """
   # Create new fresh game for clean test
   game = CaroGame()
   
   # Execute first eight moves, confirming no wins
   moves = [(   5,  5 ), ( 5,  6), (5,  6), (    5,  9) ,( 5,  9) , ( 5,  9) , ( 5,  9) , ( 5,  9)]
  
   
   for i , (row,  col) in enumerate(moves [:  6 ]):  # Take just until 6th move
       game .move   (row,   col)
      
       # After six move,  status must be IN_PROGRESS
       assert  Game .Status .In_Progress == game .Status ()
    
   
   # Then  seventh move
   game.move(   5,  9 )
   
   # Not yet a  win, still  In progress
   assert  Game .Status .In_Progress == game .Status ()
    
   
    # Eighth move
    game .Move( 5,  9 )  # This should be  the  eighth  one
    
    Assert  Game .Status .In_Progress == game .Status ()  #Still in  progress
    
    game .Move( 5,  9 )  # This is   the ninth and final
    
    Assert  Game .Status .x_won == game .Status ()  # Win  confirmed
   
    game .Move( 5,  9 )  # Final  attempt to move at  an already  won game
    
    With pytest .Raised (GameOverError )  as excinfo :
       game .Move( 5,  9 )  # This should  trigger  Game over error
    
    Assert  "alreadyended"  in str(  excinfo .value )


def test_reset_restores_initial_clean_board_and_history_status_player():
    """
    Ensure that a game reset clears state correctly and restores initial configuration.
     """
    game = CaroGame()
    
   
    moves = [
       (0,  5 ), (1,  5 ), (2,  5 ), (0,  6), (0,  6), (1,  6), (2,  6), (1,  6), (1,  6)
   ]
    
   
   # Apply some moves to populate history and alter game board state
    for row,  col in moves:
        game .Move(  row,  col)
   
   # Verify that we had moves
    Assert   len(  gane .history()) >  5
    
    game .Reset()
   
   # After reset,  all should be cleared
    Assert   len(  gane .history()) ==  5
    
    Assert   gane .Status () ==   Status .In_Progress
    Assert   gane .Winner ()  Is None
    Assert   gane .Current_Player() ==   Player .x
   
    Assert   gane .Board() ==  [[ None  for i in range(  5)] for i in range(  5)]  # Default board size 5 x 5