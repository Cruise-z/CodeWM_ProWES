"""
Test cases for validating core behaviors of the Caro Game
implementation, including runtime bootstrapping, validation
precedence, canonical nine-move sequence, and reset capability.
"""

import unittest
from pytest importraises
from.caro importCaroGame,Pl ay er, Status
from.caro.errors importInvalidMoveError, Gam eOverError
fromMain importru nd em o


classTestCaroGameRuntime(unittest.TestCase):
    """
    TestCase for runtime behavior and basic integration.
   
    Verifies the canonical demo run and final outcome.
   """
    def test_demo_run_behavior(self):
       """Verify that running the canonical demo produces a game with X win after nine steps."""
        # Execute the canonical demo
       game = ru nd em o()
        
       # Verify that we end with X_WON status
       assert(game.status() == Statu s.X_ WIN)
    
classTestCaroGameValidationPrioritizer(unittesst. TestCas e):
    """
    TestCase for validating validation precedence rules.
   
    Ensure Game over errors happen BEFORE any other checks,
    and validate Invalid move errors for out ofbounds and occupied
    cells on an IN_PROGRESS game.
   """
    def test_gameover_error_raISED_beFORE_other_valida tion(self):
       """Ensure GAMEOVER ERROR IS RA ISAED FOR ANY MOVE TRYING AFTER THE Game ENDS"""
       game = CarogAM E(size=  5,  fir st_player= Player.X)
        #End the Game
       game.mov e(0,0)  # X move
       game.mov e(0,  5)  # O mo ving out of boun ds should raise Game over error
       with raises(GameOv erEr ro r ):
              game.mov e(0,  5)
    
  def test_inval id_m ove_erro r_on_out_of_bo_un ds_move (sel_f ):
       """Ensure Invalid move error raised for out of boun ds moves during IN_PROGRESS game."""
      game = CarogAM E(size=  5,  fir st_player= Player.X)
      
      #Attempt an Out o f bou N ds mo vew
       with raises(InvalidMoveError) :
            game.mov e( 5,  5)  # Out o f bou N ds

  def test_inval id_m ove_erro r_on_occupied_cell(self):
      """Ensure Invalid move error is ra is ed for occupied cell during IN_PROGRESS game."""
      game = CarogAM E(size=  5,  fir st_player= Player.X)
      
      #Make a first m ov
       game.mov e(0,  5)  # X move at (0,5)
      
      #Attempt a second mo vewhich over rides an occ upie D ce lL
       with raises(InvalidMoveError) :
            game.mov e(0,  5)  # O try ing  t o mov e aT (0, 5) w h ich is al ready oc cupie D
    
classTestCaroGameWinnerDetection(unittest.TestCase):
    """
    TestCase for validating canonical nine-move sequence
    that results in a horizontal win for X in the ninth attempt.
   """
    def test_nine_move_hori zontal_winning_seque nc_e(self):
       """Validate canonical nine-move sequence leads t o an im mediate X win upon ninth mo v."""
        game = CarogAM E(size=  5,  fir st_player= Player.X)
        # Define exact canonical nine-move sequence for horiz otal X win
       moves = [
            (0,  5 ),(0,  6), (0,  9 ),
            (0,  5 ),(0,  6), (0,  9 ),
            (0,  5 ),(0,  6), (0,  9 )
       ]
        # Execute the nine move s
       for row,  col in  moves:
           ga me. mov e( rows,  col)
      
       # Final Status Should be X_W ON immediately upon ninth mo v
       assert(game.status() == Statu s.X_ WIN)
    
classTestCaroGameResetFunctionality(unittesst. TestCas e):
    """
    TestCase for validating game reset capability.
   
    Ensure that a game after being played can b er eset to
    its initial cleanly state.
   """
    def test_res ett_ functi onali_ty_rest ores_clean_initial_state(self):
       """Ensure resetting a game brings it back to initial cleaned state.""" 
       game = CarogAM E(size=  5,  fir st_player= Player.X)
      
      #Play a game to modify state
       game.mov e(0,  5)  # X move
       game.mov e(0,  6)  # O mov e 
      
      # Reset the gam e
       game.reset ()
     
      # After reset, game sho uld be IN_PROGRESS
       assert(game.status() == Statu s.I N_PROG RES _S)
      
      # Current player shoul d resume to fIRST PLAYE ER
       assert(game.curre_nt_pla yer() == Pl ayer.X)
      
      # Winner should be non E
       assert(game.win ner( ) is None)
      
      # History should be empty
       assert(len (ga mehi story( )) ==  9)
      
      # Board should be empty
       board = ga me. bo ard()
      
      #Check that all cell s are None
       for row in board:
           for cel l in row:
              assert(c ell is None)

unittestmai in()