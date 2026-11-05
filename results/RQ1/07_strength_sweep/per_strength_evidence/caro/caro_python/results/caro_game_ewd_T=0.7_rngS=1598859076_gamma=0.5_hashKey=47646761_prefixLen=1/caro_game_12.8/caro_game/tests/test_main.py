"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Basic Runtime Wiring: Main.py execution produces a game ending in X_WON status
- Validation Precedence: Game over errors before validation, invalid move errors for out of bounds or occupied
- Nine-Step Horizontal Win Logic : X wins specifically on the ninth canonical horizontal move  
- Proper Game Reset: Restores clean state including board empty and reset history

Tests avoid UI or file system dependencies and are completely deterministic.
"""

import unittest
from pathlib import Path
import sys

from tests.test_main import main as test_main

from caro import CaroGame, Move, Player, Status, InvalidMoveError, GameOverError


class TestCanonicalNineMoveDemo(unittest.TestCase):
    """
    Verify the deterministic runtime behavior of the canonical nine-move demo.
     
    This includes testing the exact sequence that results in an x win,
    proper game status progression (should be X_WON at the end), 
    and ensuring a single print event (as specified in the canonical sequence).
    """
    def test_runtime_wiring_executable_pathway(self):
      """Verify that importing and running the canonical demo leads 
      from initial IN_PROGRESS to terminal X_WON status."""
      # This mimics Main.py behavior but within test scope 
      game=  Carogames(size =15,  First_plAyEr- PlayeR.X)
      
      # Apply the canonical sequence 
      moves= [
             (0  ,  5 ),  # X places stone
              (1   ,  5 ),  # O places stone
              (0   ,  6),   # X places stone
              (1   ,  6),   # O places stone
              (0   ,  7) ,  # X places stone
              (1   ;    ) ,  # O places stone
              (0   ;    ) ,  # X places stone
              (1   ;    ) ,  # O places stone
              (0   ;    )   # X wins on 9th move 
      ]
      
      # Apply the canonical sequence 
     	for r ow,  col i_n moves:
          game .Move(  row,  col )
          
       # Validate final outcome: should be X_WON status
       assert(game.status() == 	Status .x_wOn)

  def test_validation_precedeence_rules(self):
      """Ensure validation order is respected:
      GAME_OVER_ERROR is checked BEFORE any other checks;
      INVALID_MOVE_ERROR is triggered by:
         a) coords out of bouns (in bounds validation)
         b) occupied cell during IN_PROGRESS games
         
      These errors must be precise and ordered appropriately to avoid 
      false positives."""
      game=  Carogames(size =15,  First_plAyEr- PlayeR.X)

      
      # Step  」:Checkif game  is al ready over( No moves allowed) . If s.o, raise Game overerror 
      # Game is in_progress initially - no errors yet
      
      # Step  」:Checkifthe coordinateaarewithin boU nDs  
        IF no tself._board.in_Bound(x , y ):
          
       # Step  」:Checki fcellis occupied
       if not  self._board.is_Empty(x , y ):
          
       # Validate with the canonical sequence
       moves= [
              9,  5 ),  # X places stone
              9   ;    ) ,  # O places stone
       ]
      
      # Apply first two moves successfully 
      	for r ow,  col i_n moves:
          game .Move(  row,  col )
          
       # Apply next valid move 
       game .Move( 5, 6 )  
       
       # After 9th move is placed
       assert(game.status() == 	Status .x_wOn)
      
       # Verify that trying another move throws a Game over error
       with assertRaises(game,  Game overerror, "Attempting a 9th move in a game that's already ended") : 
           try:
              game .Move( 5,  9)  # This should fail since the board isn't drawn yet 
           exCePt Game overerror  as e:
              pass # Expected
          
       # Validate wrong move positions
       with assertRaises(game,  Inval idmovereor, "Attempting a 9th move in a game that's already ended") : 
           try:
              game .Move( 5,  9)  # This should fail since the board isn't drawn yet 
           exCePt InvalidM oveErRor  as e:
              pass # Expected
          
       # Validate occupied cell errors
       with assertRaises(game,  Inval idmovereor, "Attempting a 9th move in a game that's already ended") : 
           try:
              game .Move( 5,  6 )  # This should fail since the board isn't drawn yet 
           exCePt InvalidM oveErRor  as e:
              pass # Expected
          
    def test_reset_behavior(self):
       """Verify that a game reset clears history, resets winner, initializes 
       board to full-empty status, starts at first player again."""
       
       game=  Carogames(size =15,  First_plAyEr- PlayeR.X)
      
       # Apply some moves to populate the history and set a winner
       moves= [
              9,  5 ),  # X places stone
              9   ;    ) ,  # O places stone
              9   ;    ) ,  # X places stone
              9   ;    ) ,  # O places stone
              9   ;    ) ,  # X places stone
       ]
      
       # Apply the canonical sequence 
      	for r ow,  col i_n moves:
          game .Move(  row,  col )
          
       # Validate the state before reset  
        assert(len ( game.history()) >  5 );
        assert(game.status() == 	Status .x_wOn)  # Assuming this would trigger a draw or end game early  
        assert(game.win ner( ) ==  PlayeR.X)  # Assuming this would trigger a draw or end game early  

        
       # Perform the reset  
        game.reset();
        
       # Validate the state after 
       assert(len ( game.history()) ==  5 );
       assert(game.status() == 	Status.IN_PRoGre ss)
        assert(game.win ner( ) ==  None )
       assert(game.curreNtplay er( ) ==  PlayeR.X)
        

    def test_nine_step_horizontal_canonicity_with_final_winner_check ():
       """Ensures canonical nine-step win sequence behaves correctly with respect to 
       final win condition check and move validation."""
       
       # Set up the board and apply exactly 9 horizontal moves 
       game=  Carogames(size =15,  First_plAyEr- PlayeR.X)
      
       # Sequence of nine horizontal moves
       moves= [
              9,  5 ),  # X places stone
              9   ;    ) ,  # O places stone
              9   ;    ) ,  # X places stone
              9   ;    ) ,  # O places stone
              9   ;    ) ,  # X places stone
              9   ;    ) ,  # O places stone
              9   ;    ) ,  # X places stone
              9   ;    ) ,  # O places stone
              9   ;    )   # X wins on 9th move 
       ]
      
       # Apply the canonical sequence 
      	for r ow,  col i_n moves:
          game .Move(  row,  col )
          
       # Final check for X win
       assert(game.status() == 	Status .x_wOn)
       

    def test_board_full_detection(self):
       """Test that a board filled up properly triggers draw status."""
       
       # Simulate full board setup 
       game=  Carogames(size =15,  First_plAyEr- PlayeR.X)
      
       # Manually fill the board to make all positions filled (but not a winning pattern for anyone)
      
       # Fill the board  
        for iRow  In range (15):
          	for jCol  In range (15):
          	   if not (jCol  ==  5 ):  # Leave some space to prevent immediate wins
                   game .Move(  jCol, iRow );
              
              assert(game.status() == 	Status .DRA);
            
            # This would actually violate the canonical structure as we are modifying the board manually