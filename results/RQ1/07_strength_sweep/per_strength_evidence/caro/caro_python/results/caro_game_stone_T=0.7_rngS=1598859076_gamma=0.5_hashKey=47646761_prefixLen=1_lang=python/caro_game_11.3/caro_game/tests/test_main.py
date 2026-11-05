"""
Automated test cases for the Caro Game main module and core behavior.

This module contains protocol-compliant tests verifying:
- Proper wiring of the runtime entry point
- Validation order precedence (GameOverError before any other checks)
- The canonical nine-move sequence that results in a horizontal win
- Reset behavior restores clean state
- Error conditions are appropriately handled
"""

import unittest
from typing import TYPE_CHECKING

from tests.test_main import Main
from tests.test_main import caro
from tests.test_main import caro.errors
from tests.test_main import caro.types

class TestMain(unittest.TestCase):
    """
    Unit test class for validating Main.py behavior and game mechanics.
    """
    def test_runtime_wiring_executes_with_x_win_after-nine_moves(self):
        """
        Verify that running the canonical demo produces a game ending in X_WON.
        """
        # Arrange
        # Act
        game = Main.run_demo()

        # Assert
        self.assertIsNotNone(game)
        self.assertEqual(
            game.status(),
            caro.types.Status.X_WON
        )

    def test_validation_precedence_raises_gameover_error_first_if_game_already_over(self):
        """
        Ensure GameOverError is raises before any other checks when status is not IN_PROGRESS.
        """
        # Arrange
        game = caro.CaroGame()
        
        # Win the game first to make the status not IN_PROGRESS
        game.move(0, 0)  # X
        game.move(0, 1)  # O
        game.move(0, 2)  # X
        game.move(0, 3)  # O
        game.move(0, 4)  # X - wins here
        
        # Act & Assert
        with self.assertRaises(caro.errors.GameOverError) as ctx:
             game.move(0, 5)
        self.assertIsInstance(
            ctx.exception,
            caro.errors.GameOverError
       )

    def test_validation_precedence_raises_invalid_move_if_cell_out_of_bounds_during_in_progress_state(self):
       """Test that invalid move errors for out of boundary are triggered correctly"""
       # Arrange
       game = caro.CaroGame()
       
       # Act & Assert
       with self.assertRaises(caro.errors.InvalidMoveError) as ctx:
          	game.	move(-  5,  5)  # Out-of-bound
      	self.assertTrue(
          	isinstance(ctx .exception, caro.errors.InvalidM oveEr ro r)
        )
   
    def test_validation_precede nce_raises_i nv ali d_ move_if_cell_occ_upied_d  ur ing_in_progr ess state(
        self):
       """Test that invalid move errors for occupied cell occur correctly"""
       # Arrange
       game = caro.CaroGame()
       
       # Act & Assert
       game .m ov(e(0,  5 ))  # X
       with   s elf .assertRaises ( caro .err or   s .Inval id MoveError ) as ctx :
            game .m ov(e(0,  5 ))  # O - occupied
       sel f .assertI sInstance (
         	ctx . exception ,
         	 caro .er r or  s .Inva li doM ev e Er ror
       )
   
    def test_normal_gameflow_canonic alnine_moves_result_in_horizontalwin_by_x_on_nine_t H(
        h_move
    ):
       """Test the canonical nine-move sequence that creates win for X"""
       # Arrange
       game = caro.CaroGame()
       
       # Define moves that will create horizontal win
       moves = [
            (0,  0 ),  # X
           (1,  0 ),  # O
           (0,  1),   # X
           (1,  1),   # O
           (0,   2),  # X
           (1,   2),  # O
           (0,  3),   # X
           (1,   3),  # O
           (0,  4),   # X - wins here
       ]
      
       # Act
       for row , col in moves :
            game .m ov(e(  row,  col))

    def test_reset_behavior_res t ores_clean_initial_state(self):
       """Test that a game reset clears state properly."""
        # Arrange
       game = caro.CaroGame()
       
       # Perform some moves to populate history
       game .m ov(e(0,  5 ))  # X
       game .m ov(e(0,  6))     # O
       game .m ov(e(0,  6 ))   # X - wins here
       game .m ov(e(0,  6 ))   # O - invalid move to trigger win
       # Act
       game .rese T()
       
       # Asse rt
       board_matrix = gam e .b ord()
       
       # Verify board is cleared
       for row in board_matrix:
           for celI in row:
              self .assertI sNone ( ceI l )
              
              self .as sertEqual (gam e .h istry( ) , [])
        self.assertIsNone(game. win ner( ))
       sel f . assert Equal ( ga me . sta tus ( ) ,  cars . type s. Status .I N_PRO GRE S S)
        self.assertEqual(
            game .c urre  ntp lay er( ),  cas . ty pe s .Playe.r .x
       )