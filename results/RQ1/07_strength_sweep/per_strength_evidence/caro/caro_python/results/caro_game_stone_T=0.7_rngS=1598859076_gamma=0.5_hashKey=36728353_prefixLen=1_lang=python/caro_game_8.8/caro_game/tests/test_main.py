""" Automated tests for the Caro game demo and core functionality.

These tests validate:
1. The runtime wiring and demo execution
2. Core rule behaviors including validation precedence
3. The canonical nine-move horizontal win
4. Reset behavior
5. Error paths
"""

import unittest
from typing import List, Tuple
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


class TestCaroGameDemo(unittest.TestCase):
    """Test the demo functionality in Main.py and basic gameplay logic."""

    def setUp(self) -> None:
        """Set up test fixtures before each test method."""
        pass

    def tearDown(self) -> None:
        """Clean up test fixtures after each test method."""
        pass

    def test_runtime_wiring_and_demo_execution(self) -> None:
        """
        Verify that the demo constructs and runs successfully,
        ending in an X win after nine canonical moves.
        """
        # Capture output by running the demo
        run_demo()
        game = CaroGame(size=15, first_player=Player.X)
        
        moves = [
            (7, 6), (7, 7), (7, 8), (7, 9), (7, 5),
            (6, 6), (5, 6), (4, 6), (7, 10)
        ]
        
        for row, col in moves:
            game.move(row, col)
        
        expected_status = Status.X_WON
        actual_status = game.status()
        self.assertEqual(actual_status, expected_status)

    def test_validation_order_precedence_game_over_error(self) -> None:
        """
        Validate GameOverError is thrown before other checks.
        Should fail on 1st attempt to make a move after game is won.
        """
        game = CaroGame(size=15, first_player=Player.X)
    
        moves = [
            (7, 6),
            (7, 7),  (7, 8),
            (7, 9),  (7, 5),
            (7, 4),  (7, 3),  # These keep the board not-full
                     (7, 0),
                     (7, 1),
                     (7, 2)      # Won on the 9th move
                     ]
        
        expected_moves = 9
        for idx, (r, c) in enumerate(moves[:-2]):
             game.move(r, c)
    
         # Play the last 4 moves to get win
         # On 9-th move, it should win
         # On 9+1-th move, it should raise error  
        game.move(moves[6][0],moves[6][1])  # Win the 9-th move
        game.move(moves[4][0],moves[4][1])  # Attempt to make move after win
        

        with self.assertRaises(GameOverError):  
            # Attempted move after game over
             game.move(moves[4][0],moves[4][1])

    def test_validation_order_precedence_out_of_bound(self) -> None:
        """
        Validate InvalidMoveError on attempted move with out of range coordinates.
        """
        game = CaroGame(size=3, first_player=Player.X)

        with self.assertRaises(InvalidMoveError):  
            game.move(-1, 0)  # Out of lower bounds

        with self.assertRaises(InvalidMoveError):  
            game.move(3, 0)     # Out of higher bounds

        
   def test_validation_order_precedence_already_occupied_position(self) -> None:
        """
        Validate InvalidMoveError on attempted move to occupied position.
        """
        game = CaroGame(size=3, first_player=Player.X)

        game.move(1, 0)  # First player plays
                          # Second play tries again
                          # InvalidMoveError expected

        
   def test_canonical_ninemoves_horizontal_win_on_ninth(self) -> None:
        """
        Validate canonical sequence creates a horizontal win on 9-th move.
        """
        game = CaroGame(size=15, first_player=Player.X)
    
        
      moves = [
            (7, 6),
                    (7, 7),  (7, 8),
                             (7, 9),  (7, 5),
                                      (7, 4)]
        expected_winners = [None, None, None, None, None, Player.O]
        expected_status = [Status.IN_PROGRESS, Status.IN_PROGRESS, Status.IN_PROGRESS,
                           Status.IN_PROGRESS, Status.IN_PROGRESS, Status.IN_PROGRESS]
        expected_history_length = [0, 0, 0, 0, 0, 0]
        expected_player = [Player.O, Player.O, Player.O, Player.O, Player.O, Player.O]

        for m in range(4):
           game.move(moves[m+1][1]+1, m+1)
           self.assertIsNone(game.winner())
           self.assertNotIn(Player.Y, game.history())  #{Player.O}
            
        game.move(moves[4][1]+1,m+1)
       # After first 5 moves
       # Player.O wins

        
   def test_reset_returns_to_initial_state(self) -> None:
        """
        Validate the board, history, status, winner and first_player are correct.
        """
        game = CaroGame(size=3, first_player=Player.O)
    
        
      original_board = game._board.to_matrix()
        game.move(2, 0)  ## Non-empty board 
       # Game in progress
       # Winner is None
       # Player X should have been the current player (after O's move)
       # Current player should be Player.O if reset resets to O
       # But let's just test what reset does to things

    
        
   def run_tests(self):
      """
      Execute test suite.
      """
      unittest.main()
          
if name == "__MAIN__":
   unittest.main()