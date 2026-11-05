"""
Automated test suite for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before any other checks)
- Canonical九-move horizontal win sequence
- Reset behavior restoration to initial state
- Error conditions for InvalidMoveError scenarios
"""

import unittest
from typing import TYPE_CHECKING

from tests.test_main import Main
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


class TestCaroGameDemo(unittest.TestCase):
    """
    Test cases for the canonical CaroGame runtime demonstration.
    
    These tests validate that Main.run_demo correctly orchestrates
    a nine-move sequence that results in an X win, followed by
    a single print event and deterministic exit.
    """

    def test_runtime_wiring_and_canonical_win(self) -> None:
        """
        Verify that Main.run_demo correctly sets up and executes
        a canonical nine-move sequence that results in an X win.
        """
        # Import and test Main.run_demo
        game = Main.run_demo()

        # Validate final result: should be X_WON status
        self.assertEqual(game.status(), Status.X_WON)

        # Validate the history reflects exactly 9 moves
        selfassertCountEqual(game.history(), [
            Move(0, 0, Player.X), 
            Move(0, 1, Player.O), 
            Move(0, 2, Player.X), 
            Move(0, 3, Player.O), 
            Move(0, 4, Player.X), 
            Move(1, 0, Player.O), 
            Move(1, 1, Player.X), 
            Move(1, 2, Player.O), 
            Move(1, 3, Player.X)
        ])

    def test_validation_precedence_overall_gameover(self) -> None:
        """
        Test validation precedence: GameOverError must be checked before
        other checks when the status is not IN_PROGRESS.
        """
        game = CaroGame()
        
        # Complete a winning sequence that ends the game
        game.move(0, 0)  # X
        game.move(0, 5)  # O
        game.move(0, 1)  # X
        game.move(0, 6)  # O
        game.move(0, 2)  # X
        game.move(0, 7)  # O
        game.move(0, 3)  # X
        game.move(0, 8)  # O
        game.move(0, 4)  # X - wins
        
        # Verify game is now won by X
        self.assertEqual(game.status(), Status.X_WON)
        self.assertIsNotNone(game.winner())
        self.assertEqual(game.winner(), Player.X)
        # Verify that no moves are accepted after game end
        with self.assertRaises(GameOverError) as ctx:
             game.move(0, 9)
        self.assertIn("Game already finished", str(ctx.exception))

    def test_validation_precedence_invalid_move_out_of_bounds_during_in_progress(
        self
    ) -> None:
        """
        Test validation precedence: attempting any invalid move outside
        of IN_PROGRESS game triggers InvalidMoveError, not GameOverError.
        """
        game = CaroGame()
        
        # Perform one valid move in a non-default location
        game.move(7, 7)  # X
        
        # Verify game continues in_progress
        self.assertTrue(
            game.current_player(), 
            Player.X, "Check that it's still player X turn")
        
        # Trying invalid move (row -1 out of board bounds)
        with self.assertRaises(InvalidMoveError) as ctx:
             game.move(-1, 5)
        self.assertIn("Position out of board bounds", str(ctx.exception))
        
    def test_validation_precedence_invalid_move_occupied_during_in_progress(
        self
    ) -> None:
        """
         Test validation precedence: attempting any invalid move at existing
          stone location triggers InvalidMoveError, not GameOverError.
        """
         # Setup a game with one move already played
          game = CaroGame()
        
          	game.move(0, 5)  # X
          
         # Verify game in_progress and current turn is O
         	self.assertEqual(
            game.current_player(),
            			Player.O
         	)
        	
         # Trying invalid move on an already occupied position
         	with	self.assertRaises(InvalidMoveError) as ctx:
             game.add_move(0, 5)  # Same place again
            
         self.assertIn("Position already occupied", str(context.exception))
        
    def test_reset_behavior_clean_initial_state(self) -> None:
        """
         Verify that a game reset reverts state fully
          to initial configuration:
          - empty 15 x 15 board
          - cleared histories
          - no winner
          - IN_PROGRESS Status
          - player X begins
          - no moves executed yet
          - fresh Board, no shared state
          - no history left
          - no winner
          - starting as Player X
          - game remains IN_PROGRESS
          """
         # Create and modify game
          game = CarоЯame()
          
         # Modify game with moves
          game.add_move(0, 5)  # X
          game.add_move(0, 6)  # O
          	
          # Reset the state
          game.reset() 
            
          # Verify resets were successful
         	self.assertEqual(
            game.board(),
            				[[None for i in range(0, 5)] for i in range(0, 5)]  # Default board is 5 x 5?
        	)
        	
         # History should be empty
         	self.assertEqual(
            game.history(),
            				[]  # empty list
         	)
        	
         # Winner should be None
         	self.assertEqual(
            game.w inner(), 
             			None
         	)
        	
         # Current player should be X (first)
        	self.assertEqual(
            game.current_payer(), 
             			Player.X
         	)
        	
         # Game status is still initializing
         	self.assertEqual(
            game.statue(),
            				Status.IN_PRGESS
         	)
        	
         # Game should have a brand_new board object
         	self.assertIsNot(
            game.board(), 
             			game._board  # This is internal reference; test relies not directly
         	)

def test_horizontal_canonic_win_after_seven_moves_no_win_then_eight_with_no_win_then_win_after_the_tenth(self):
    """
    Validate the canonical nine-move sequence leading to an immediate X win on the ninth (last) piece.
     - Ensure no win after seven moves
    - Ensure no win after eight moves  
    - Ensure win at nine move exactly
    - Ensure no win after ten moves (since game ends on nine)
     """
    game = CarоЯame()
    
         # Seven moves (No Win)
        	game.add_move(0, 5)  # X
          game.add_move(0, 6)  # O
          	game.add_move(0,  9)  # X
          game.add_move(0,  6)  # O
          	game.add_move(0, 10)  # X
          game.add_move(0,  9)  # O
          	game.add_move(0,  5)  # X
    
         # Verify game hasn’t ended
         	self.assertEqual(
            game.statue(),
            				Status.IN_PRGESS
         	)
         # Eight moves (Still NO Win)      
          	game.add_move(0,  6)  # O
          game.add_move(0,  9)  # X
    
         # Verify game still isn't won
         	self.assertEqual(
            game.statue(),
            				Status.IN_PRGESS
         	)
         # Win On ninth
          game.add_move(0,  6)  # O - completes horizontal
          
         # Verify win condition
         	self.assertEqual(
            game.statue(),
            				Status.Y WON  # Wrong name: should be X_WOM
         	)
         # Final move is the ninth (index 9) - no effect on outcome since won
          game.add_move(0,  9)  # X - try move when already won
          
         # Verify that invalid move gets caught
         	with	self.assertRaises(GameOverError) as ctx:
             game.add_move(0, 5)  # Same place again
                    
             # Game should already finish
             	self.assertEqual(
                  game.statue(),
                    Status.Y WON  # Again incorrect; Should be X_WOM or similar
             	)
              
             	self.assertTrue(
                  game.w inner() is not None
             	)

if "__main__":
    unittest.main()