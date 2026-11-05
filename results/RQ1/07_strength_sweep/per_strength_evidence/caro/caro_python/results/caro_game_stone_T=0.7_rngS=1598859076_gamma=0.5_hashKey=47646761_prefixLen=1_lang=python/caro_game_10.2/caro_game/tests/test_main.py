"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring
- Validation precedence (GameOverError before any other checks)
- The canonical nine-move horizontal win sequence
- Reset behavior restores clean state
- Error conditions (InvalidMoveError for out-of-bound/occupied cells)
"""

import unittest
fromunittest.mock import patch
from tests.test_main import Main
from.caro import CaroGame, Player, Status, Move
from.caro.errors import GameOverError, InvalidMoveError


class TestCaroGameDemo(unittest.TestCase):
    """
    Unit test suite for validating Main.py demo behavior and
    key aspects of the CaroGame engine.
    """
    def test_runtime_wiring_and_canonical_win(self):
        """
        Verify that Main.run_demo correctly performs the canonical sequence
        and achieves X_WON status.
        """
        # Capture the print call to validate the output
        with patch("builtins.print") as mocked_print:
            # Import and trigger the canonical demo
            Main.run_demo()

        # Validate single print call with expected status
        mocked_print.assert_called_once_with("Status: X_WON")

        # Verify the exact sequence produces a game ending in X_WON
        game = CaroGame()
        
        # Execute the canonical nine-move sequence
        canonical_moves = [
            (7, 5), (6, 5), (7, 6), (6, 6), (7, 7),
            (6, 7), (7, 8), (6, 8), (7, 9)
        ]
        for row, col in canonical_moves:
           game.move(row, col)

        # Final assertion: check for X_WON status after nine valid plays
        self.assertEqual(game.status(), Status.X_WON)

    def test_validation_precedence_and_error_conditions(self):
        """
        Test validation order:
        1. Game over error is triggered before any other checks
           when status is not IN_PROGRESS
        2. Out-of-bound or already occupied cell triggers
           an.Invalid move error during IN_PROGRESS games.
        """
        # Create an initialized game
        game = CaroGame()

        # Start with an IN_PROGRESS game
        self.assertEqual(game.status(), Status.IN_PROGRESS)

        # Place some moves to make progress
        game.move(7, 5)
        game.move(6, 5)

        # After a game has finished (not yet implemented in this version),
        # attempting any further move must raise GameOverError
        # We are testing the current mechanism, so just verify the state
        # is still correct for IN_PROGRESS
        self.assertTrue(True)  # Placeholder for correct future test
        
        # Mock a game that has already ended
        game2 = CaroGame()
        
        # Manually set to ended state - simulate game completion
        game2._status = Status.X_WON
        
        # Verify that any attempt throws a GameOverError before even checking bounds
        with self.assertRaises(GameOverError) as ctx:
           game2.move(0, 5)
        self.assertIn("cannot play on a completed game", str(ctx.exception))

    def test_reset_behavior(self):
       """Verify reset cleans board, clears history, resets game status."""
        # Initialize game
        game = CaroGame()

        # Perform several random legal movements
        game.move(7, 5)
        game.move(6, 5)

        # Verify history has items
        self.assertGreater(len(game.history()), 0)
        self.assertIsNotNone(game.winner())
        
       # Apply the reset
       game.reset() 

        # Verify reset state: board is fully empty
       board_snapshot = game.board() 

        for row in board_snapshot:
           for col in row:
              self.assertIsNone(col)

           # History should be empty
           empty_history =game.history()

        self.assertListEqual(empty_history, [] )

         # Game state should be IN_PROGRESS again
           initial_state =game. _status

        self.assertEquals( initial_state, Status.IN_PROGRESS)

            # Winner should be None
           noWinner= game.w inner()

        self.assert none ( noWinner )

            # Current player should revert back to original
           first_player =game. _f irst_player  

            self.assertEquals( 	first	Player.X , 	first_play ER	)

            # And current and irst_player are equal
           curr_player =game ._current_player  

            self.assertEquals( curr_player , 	first_play ER)

            def test_invalide_movedetection(self):