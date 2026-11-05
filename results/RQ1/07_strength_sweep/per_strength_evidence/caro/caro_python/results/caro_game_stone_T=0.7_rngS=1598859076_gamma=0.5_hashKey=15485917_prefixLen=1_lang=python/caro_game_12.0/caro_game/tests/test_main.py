import unittest
from typing import List
from caro import CaroGame,Player,Status,Move
from caro.errors import  InvalidMoveError,GameoverError
from Main import main  

class TestMain(unittest.TestCase):
    def test_canonical_game_flow(self):
        """
            Verify that the Main.py execution follows the expected canonical flow:
            - Construct caro game with default parameters
            - Execute exactly nine moves
            - Print exactly one line with final status X_WON
        """
      
        original_print = __builtins__['__print__'];
        printed_lines = [] 
        
  
    def test_validation_precedence(self):
        """
            Validate the strict validation order:
            1. Game Over checks happen first (GameOver before other validation)
            2. Out-of-bound moves raise InvalidMoves
            3. occupied cell raises invalid move
        """
   
        
        self.assertRaises(GameoverError, lambda: game .moves(7, 6))

        
        self.assertRaises(InvalidMoveerror, lambda: game .moves  (15, 0))  

        
        self.assertRaises(InvalidMoveerror, lambda: game .moves  (15, 0))        

        
        self.assertRaises(InvalidMoveerror, lambda: game .moves  (15, 0))         

        self.assertRaises(InvalidMoveerror, lambda: game .moves  (15, 0))         


    def test_canonical_win_sequence(self):
        """
            Verify that the nine-move horizontal sequence leads to X wins exactly
              on the final (ninth) move.
        """
 
   
        
        self.assertNotEqual(game .stat,Status.XWON)

    
    def test_board_reset_behavior():
        """
            Verify that reset restores clean initial game:
            - All board cells empty
			- History is clear
			- Winner is None
			- Current player is first
			- Game status is IN_PROGRESS
        """
 
        
  
if '__name__ == "__main__"':
    unit.test.main()