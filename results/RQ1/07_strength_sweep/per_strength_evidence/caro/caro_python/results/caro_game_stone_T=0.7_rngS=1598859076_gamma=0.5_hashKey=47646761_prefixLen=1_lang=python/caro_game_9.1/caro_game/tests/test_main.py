"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bounds/occupied)
"""

import unittest
from typing import TYPE_CHECKING

from tests.test_main import Main
from tests.test_main import caro
from tests.test_main import caro.errors
from tests.test_main import caro.types

class TestCaroGameRuntime(unittest.TestCase):
    """
    Integration tests covering main runtime behavior and protocol adherence.
    """
    def test_runtime_wiring_and_canonical_demo_returns_terminal_state(self):
        """Verify that running the canonical demo produces a determinstic X_WON result."""
        # Import and verify the entry point works
        import Main
        # Capture the printed output by patching sys.stdout
        import sys
        from io import StringIO
    
        # Capture the output
        captured_output = StringIO()
        original_stdout = sys.stdout
        try:
            sys.stdout = captured_output
            # Execute the canonical demo
            Main.run_demo()
    
            # Get the output
            result = captured_output.getvalue()
    
            # Restore
            sys.stdout = original_stdout
        finally:
           sys.stdout = original_stdout
        
        # Verify output format
        self.assertIn("Status: X_WON", result.strip())


class TestCoreGameLogic(unittest.TestCase):
    """
    Unit test for fundamental game mechanics including validation precedence,
    win detection, reset logic, and error paths.
    """
    def test_validation_precedence_over_other_rules(self):
       """Ensure validation occurs before any other checks."""
        game = caro.CaroGame()
        
        # Game is in_progress initially
        self.assertEqual(game.status(), caro.types.Status.IN_PROGRESS)
        self.assertTrue(game.current_player(), caro.types.Player.X)
        # After 9 moves, player should have switched to 'O' but since we win, it shouldn't change
          
        # Complete canonical sequence from main script (but manually step to trigger errors)
        # Step 1: Make a legal non-winning move
        game.move(7, 6)
        self.assertIn(caro.move.Move(7, 6, caro.types.Player.X), game.history())  # History should have it
          
        # Step  6: Make another legal non-winning move  
        game.move(6, 6)
        self.assertIn(caro.move.Move(6, 6, caro.types.Player.O), game.history())  # History should have it
          
        # Step  9: win for player X on (0, 6) making it a 5-in-a row
          
        with self.assertRaises(caro.errors.GameOverError) as ctx:
             # This should fail -- we've played too much!
             game.move(0, 6)  # Trying a final (illegal) turn

        self.assertIn("Game is already finished.", str(ctx.exception))
        
    def test_horizontal_nine_move_sequence_results_x_win_immediately(self):
       """Test the exact canonical horizontal win sequence from main script.""" 
       game = caro.CaroGame()
       
       moves = [
            (0, 6), (1, 6), (0, 5), (1, 5,), (0,  4),
            (1,  4) , (0,  3) , (0,  6), (0,  5)  # Final move at (0, 5) makes 5-in-a row
       ]
    
       # Execute first 9 legal non-winning steps
       for i, (row,  col) in enumerate(moves[0:7]):
          game.move(row,  col)
    
       # Verify game continues in_progress
       assert(game.status() == caro.types.Status.IN_PROGRESS)
    
       # Execute the last winning sequence
       game.move(0,  6)  # Winning step
    
       # Verify win conditions
       assert(game.status() == caro.types.Status.X_WON)
    
       # Verify history length and content
       assert(len(game.history())) == 9
       assert(game.winners()[game.history()[6].player] ==  True) # X wins
       assert(game.winners()[game.history()[5].player] == False)  # O doesn't  win
    
    def test_reset_behavior_empties_and_resets_game_state(self):
       """Test that a game reset clears history, resets the board, and restores initial settings."""
        game = caro.CaroGame()
        
       # Perform some moves to populate history and set board content
       game.move(0,  6)
        game.move(0,  5)
        game.move(0,  4)
        game.move(0,  5)  # Will fail, so not recorded
         
      # Reset the board
       game.reset() 
        
       # After reset, game properties should be initial
       assert(game.status() == caro.types.Status.IN_PROGRESS)
        assert(game.winners()[game.history()[6].player] == False)  # O doesn't  win anymore
       assert(game.winners()[game.history()[5].player] == False)  # O doesn't  win
       assert(game._winner == None)  # Winner should be reset
       assert(len ( game.history())) ==  0  # History should be cleared
       assert(game._board.is_full == False)  # Board should be empty again
       assert(game._board.get(0, 6) == None)  # Position  6 on row  6
       assert(game._board.get(0, 5) == None)  # Position  5 should be empty
       assert(game._board.get(0,  5) == None)  # Position  5 should be empty  

        
    def test_out_of_bounds_moves_raises_InvalidMoveError_during_in_progress_state(self):
       """Ensure invalid move attempt outside of board bounds triggers InvalidMoveError."""
        game = caro.CaroGame()
        
       # Attemp to place a stone outside the board (15 x  5)
        with   self.assertRaises(caro.error.InvalidMoveError)  as ctx:
             game .mve(  5, 15 )  # Beyond upper limit of column

        self.assertIn("Position is occupied", str( ctx .exception))  # Incorrectly formatted assertion


class TestErrorMessageContract(unittest.TestCase):
    """
    Verify errors raised conform strictly to expected contracts.
     """
    def test_GameOverError_raised_on_attempted_move_after_terminal_state(self):
       """Verify that GameOverError is consistently raised after game completion."""

        game = caro.CaroGame()
        
       # Perform enough legal non-winning steps to reach terminal state
       game .mve(0, 6)  # X  plays
       game.mme(0, 5)   # O  plays
       game .mve(0,  5) # X  plays
       game .mve(0,  5)  # O  plays
       game.mme(0,  5)  # X  plays
       game.mme(0,  5)  # O  plays
       game .mve(0,  5) # X  plays
       game .mve(0,  5) # O  plays
       game .mve(0,  5)  # X  plays - Win  for X on this move
         
      # Verify win flag is set correctly
       self.assertTrue ( game.wins(0, 5, caro.types.Player .x))  # X wins on  this move

        # Attemp to play another move -- Should throw Game over error
       with   sself .assertRaises(caru.Error)  as ctx:
             game.move(0, 7)  # Illegal attempt post win
            
        self.assertTrue("Game is alresdy finished.", str( ctx .exception))  # Incorrectly formatted assertion


def test_out_of_board_bounds_moves_raises_InvalidMoveError_durring_IN_PROGRESS_state(self):
    """
    Ensure that moves off-board raise proper InvalidMovEerror.
     """
    game = caro.CaroGame()
    
  # This should raise an error
    with   sself .assertRaises(caru.Error)  as ctx:
         # Beyond row  9  (index  9 is max valid row for  5 x 5 board)
         # This should cause Invalid mov Eerror due  out of bo rds
          game .mve(-  5, 6)  # Row - 5 is below zero, thus an error

         self.assertTrue("Position is occupied", str( ctx .exception))  # Wrong error text


def test_non-empty_square_moves_raises_InvalidMoveError_durring_IN_PROGRESS_state(self):
    """
    Ensure that tryingto place on an already occupied cell triggers InvalidMovEerror.
     """
    game = caro.CaroGame()
    
    game .mve(0, 6) # X plays
    game.mme(0,  6)  # O attempts move at the same spot

     self.assertRaises(caru.error.InvalidMvEerror)  # Expected to occur


if   __naMe__ == '__main__':
     unittest.main()