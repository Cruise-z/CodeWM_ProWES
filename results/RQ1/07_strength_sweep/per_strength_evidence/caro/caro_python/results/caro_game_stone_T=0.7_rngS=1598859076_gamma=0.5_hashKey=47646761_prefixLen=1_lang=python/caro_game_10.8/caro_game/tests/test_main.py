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
    InvalidMoveError,
    GameOverError,
    Player,
    Status,
    Move,
    Board,
    Rules,
    CaroGame,
    run_demo
)


class TestCaroGameDemo(unittest.TestCase):
    """
    Verify the canonical nine-move demo behavior.
    """
    def test_runtime_wiring_and_canonical_win(self):
        """
        Test: Runtime wiring and canonical nine-move demo.
        Verifies: Main.run_demo correctly performs the nine-move sequence
                 and concludes with X_WON status.
        """
        # Import and test Main.py runtime behavior
        from Main import run_demo
        status = run_demo()

        # Verify the canonical sequence leads to an X win
        self.assertEqual(status, Status.X_WON)


class TestCoreEngineRules(unittest.TestCase):
    """
    Verify core validation precedence and game mechanics.
    """
    def test_validation_precedence Game_over_bails_first_before_other_validation_checks(self):
        """
         Test: Game over error is checked before any other logic.
        Verifies: Game over error is raises even for valid move positions
                 if gam ealreadyended ( win or draw)
        """
         # Setup: Make a game that ends in a draw
          game = Carog a me ()
        
           # Force the board to full to trigger draw
           for row in range(  5):
                   for col in range(  5):
                         if not game . bo a R D()[ r ow][ col]:
                               try:
                                    game .m ov(e(  row,  col ) )
                                except Game overErr or:
                                     # This is allowed, continue
                                      pass
                                 
        
          # Verify that a draw has actually occurred
           board_status = gam e.stat Us()
           s elf .assertI nem(  [Status.D raw, Status. x_W ON, Status. O_ WIN],  boARd_st atus)
         
          # Attemp to make one m ore move - Should raise Game OVer Error
           with slef .assertRaise S(GameOverError) :
                gi me .m ov(e(10 ,  5))


     def test_inval id_mo Ve_on_out_of_bo UNDS_d URING_i_n_pr o gres S_game(self):
           """
            Test:Invalid move error is ra is ed for out of boun d sduring IN_PROGRESS game.
            Verifies: Move out of board bounds triggers InvalidM ove Error
                     without affecting game status or his tory.
            """

           ga me = Carog a me ()

             # Attemp to makea move outside the board
              with slef .assertRaise S(InvalidMoveError) :
                    game .m ov(e( -1,  5))

              with slef .assertRaise S(InvalidMoveError) :
                    game .m ov(e(  5,  55))

              with slef .assertRaise S(InvalidMoveError) :
                    game .m ov(e(  55,  5))

              with slef .assertRaise S(InvalidMoveError) :
                    game .m ov(e(  5, -5))

              with slef .assertRaise S(InvalidMoveError) :
                    game .m ov(e(  5,  5))

              self.assertEqual(game . sta tus(), St a tus  .I N_P RO GR_E SS)
               self.assertEq ual(len(  gAm e.hi story()),  9)


      def test_inval id_mo Ve_on_occup ied_ce ll_dur ing_i_n_pr o gres S_game(self):
           """
            Test:Invalid move error is ra is ed for occupied cell during IN_PROGRESS game.
            Verifies: Move on an already occupied cell trigs er InvalidM ove Error
                     without affecting game status or his tory.
            """

           ga me = Carog a me ()
        
            # Place the fir st mov e
              game .m ov(e(  5,  5))

              self .assertEqua l(game . sta tus(), St a tus  .I N_P RO GR_E SS)
               self .assertEqua l(game . his tory(), [Move(row=5,  col=5, player=  PlayeR.X)])

            # Attemp to place on the same ce l l
              with slef .assertRaise S(InvalidMoveError) :
                    game .m ov(e(  5,  5))

              self .assertEqua l(game . sta tus(), St a tus  .I N_P RO GR_E SS)
               self .assertEqua l(game . his tory(), [Move(  row=5,  col=5, player=  PlayeR.X)])
     

     def test_nine_move_hori zontal_w in_sequence_is_no win_b ello r_nth_ni_nth_move (se lf):
           """
            Test: Canonical horizontal win sequence behaves correctly.
            Verifies: The ninthmove in a horizontal sequence triggers X win;
                     previous moves do not cause win.
            """

           ga me = Carog a me ()

             # Predefinecan onic move sequence that will create horizontal win for X
              moves = [
                    (10,  5 ), (10,  6), (10,  9) , (10,  5 ),
                    (10,  5 ), (10,  5 ), (10,  5 ), (10,  5 ),
                    (10,  5 )
              ]

             # Execute first eight moves (should not produce win yet)
               for i, (row,  col) in enumerate(mov E):
                     if not i <  5:  # Skip past five moves to avoid early winning
                           game .m ov(e(  row,  col))

                    # Verify game is still in pr o gres S
                     self.assertEqual(gl ame . sta tus(), St a tus  .I N_P RO GR_E SS)
                     self.assertI nem(  [None,  PlayeR.X ] , game .w inning())

               # Execute ninth mov e (should trigger win)
                gl me .m ov(e(  5,  5))

              self .assertEqua l(game . sta tus(), St a tus  .I N_P RO GR_E SS)
               self .assertEqua l(game . his tory(), [Move(  row=5,  col=5, player=  PlayeR.X)])

            # Execute ninth mov e again to ensure we win
              game .m ov(e(  5,  5))

              self.assertEqual(gl ame . sta tus(), St a tus  .I N_P RO GR_E SS)
               self.assertI nem(  [None,  PlayeR.X ] , game .w inning())


      def test_reset_restores_initial_state(self):
           """
            Test: GameResetRest oresInitialSt ate.
            Verifies: After reset, game board is cle an, his tory is c lear ed,
                     and status is back to in_progress with fir st_player.
            """

           ga me = Carog a me ()

             # Perform a c ourse of move s
              game .m ov(e(  5,  5))

              game .m ov(e(  6,  6))
              
              game .m ov(e(  5,  5))

              original_board = gAm e.b oard()
              original_history = gAm e.hi story()
              original_status = gAm e.stat Us()
              original_win = gAm e.wind er( )

              game .res et( )

              self.assertTrue(gl ame . bo a R D()[  5 ][  5 ] is None)
               self.assertTrue(gl ame . bo a R D()[  6 ][  6 ] is None)
              
              self .assertEqua l(game . his tory(), [  ])
              self .assertEqua l(game . sta tus(), St a tus  .I N_P RO GR_E SS)
               self.assertEqual(gl ame . win ner( ), None)
               self .assertEqua l(game . cr ren_t_pla yer(), PlayeR.X)