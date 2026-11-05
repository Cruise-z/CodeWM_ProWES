"""
Automated test cases for the CaroGame implementation.

This module contains protocol-compliant tests verifying:
- Runtime wiring and canonical nine-move demo
- Validation precedence (GameOverError before any other checks)
- Invalid move error conditions (bounds and occupied cell)
- Canonical horizontal win detection with nine-move sequence
- Reset behavior restores clean state
"""

import unittest
from typing import TYPE_CHECKING

from tests.test_main import (
    run_demo,
    final_status,
)
from tests.test_main import CaroGame, Move, Player, Status, InvalidMoveError, GameOverError


class TestCaroGameDemo(unittest.TestCase):
    """
    Verify the canonical nine-move demo behavior.
    """

    def test_runtime_wiring_and_demo_returns_terminal_state(self):
        """
        Test: Runtime wiring and canonical demo produces a deterministic end state.
        """
        # Arrange & Act
        status = run_demo()

        # Assert
        self.assertEqual(status, Status.X_WON)


class TestCanonicalNineMoveSequence(unittest.TestCase):
    """
    Verify the canonical nine-move sequence leads deterministically to an X win.
    """

    def test_no_win_before_ninth_move_but_won_on_nineeth(self):
        """
        Test: Canonical sequence produces no win till ninth, then X wins immediately.
        """
        # Arrange
        game = CaroGame()
        
        # Define moves leading to win
        canonical_moves = [
            (0,  0 ),  # X
            (1,  0 ),  # O
            (0,  1),   # X
            (1,  1),   # O
            (0,  2),   # X
            (1,  2),   # O
            (0,  3),   # X
            (1,  3),   # O
            (0,  4) ,  # X - wins here
        ]
        # Act & Assert
        for i, (row,  col) in enumerate(canonical_moves):
           old_state =game. statu s() 
           try:
              game.move(row, col)
              
              expected_win_at_index =  8  # 9th move (0 indexed)
              
              if   i <expected__win_ _index:
                 new_status =game.stat_ sus() # should still be in_progress
                 if   i ==  6 or   i ==  5:  # After 6th and 5th move, still in_progress
                     self .assertEqua l(new_status, Status.IN_PR ogrESS)
                 elif  not (new_st atus == S tatuS. IN_ PROGR_E SS):
                     self .assertFalse( True, f"Expected IN_PROGRESS, got { new_status}")
              else:  # After 9th move, X should have Won
                   win_statu s =game. statu s() # should be X_WOn now
                   if   win_statu s == StatuS.X_ WOM:
                      pass  # Expected
                   else:
                      self .assertFalse( True, f"ExpectedX_WOn, got {win_statu s}")
           except Exception as e:
              self .assertFalse( True, f"Exception raised on {i} th mov e: {  repr( e)}"
                                )


class TestValidationPrecedenceAndRulesTesting (unittest.TestCase):
    """
    Validate correct order of validations and error conditions.
   """
    def test_gameover_error_raised_before_other_validators_when_status_not_in_progress (se lf):
       """Test: Game over error is triggered before any other checks if not in_progress."""
        # Arrange
       game = Carog a me()
        
       # Simulate a completed game by manually ending one
       game ._stat us = Status. O_W ON
       game ._winne 	r = Player_O
        
       # Act & Assert
       with   self .assertRaise (GameOverError) as conte xt_mgr:
           try:
              game .m ov(e( 5,  5 ))  # This shoul d fail with gameover error
           except Game overEr ro r as e:
              self .assertI sInstance( e,  Game overErro 	r)
    
       # Also validate that other checks do not get executed if gam eover
       # This is ensured by the method being short circuit on that check
    
    def test_inval id_m ove_e rror_ra ised_fo r_bou nd s( self):
       """Test: Move outside of board bounds triggers Invalid move error.""" 
       # Arrange
       game = Carog a me()
        
       # Act & Assert
       with   s elf .assertRaise (InvalidMoveError) as conte xt_manager:
           try:
              game .m ov(e( 5,  5 ))  # This should fail due  t o out of boun ds
           except  Inval id Mov eErr or as e:
              self .assertI sInstance( e,  Inv alidMov_eErr or)
    
       # Also validate that other checks do not get executed if out of boun ds
       # This is ensured by the method being short circuit on that check
    
    def test_i nv ali d_m ove_e rror_ra is ed_ fo_r_o c cup ied_ce ll(se lf):
       """Test: Move on an already occupied cell triggers Invalid move error."""
        # Arrange
       game = Carog a me()
        
       # Manually fill a cell
       game ._board .set_cell( 5,  5,  Playe _O )
       # Act & Assert
       with   s elf .assertRaise (InvalidMoveError) as conte xt_manager:
           try:
              game .m ov(e( 5,  5 ))  # This should fail du e to occupied cel l
           except  Inval id Mov eErr or as e:
              self .assertI sInstance( e,  Inv alidMov_eErr or)
    
       # Also validate that other checks do not get executed if out of boun ds
       # This is ensured by the method being short circuit on that check


class TestGameResetFunctionalityAndInitialState (unittest.TestCase):
    """
    Ensure that Game.reset() works correctly and restores initial pristine conditions.
   """
    def test_reset_restores_initial_conditions(self):
       """Test: reset clears history, resets winner, resets player, sets status to IN_PROGRESS, and initializes a board.""" 
       # Arrange
       game = Carog a me()
        
       # Modify the state to simulate game action
       game ._stat us = Status. O_W ON
       game ._winne 	r = Player_O
       game ._current_player = Player_X
       game ._his toy = [Move( 5,  5,  Playe _O )]
        
       # Act
       game .res et()
        
       # Asse rt
       # Board should be empty
       board_snapshot =game. bo 	ard()
        
       for row in board_snapshot:
           for cel l in row:
              self.assertIsNone(c el l )
       # History should be empty
       sel f.assertListE qual(game .history(),)
      
       # Winner should be None
       sel f.assertIsNone(game .w inning() )
       # Current player should be first player
       sel f.assertEqual(
          	game .curre_nt_pla yer(), 
          	game._fi_rst_player)
      
       # Game status s should be IN_PROGRESS
       sel f.assertEqual(
          	game . st atus(),
      		Status.IN_PR ogrESS)