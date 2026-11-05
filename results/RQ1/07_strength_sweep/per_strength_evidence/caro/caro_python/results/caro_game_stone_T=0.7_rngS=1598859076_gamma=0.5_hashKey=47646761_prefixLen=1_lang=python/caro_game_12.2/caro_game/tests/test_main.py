"""
Automated test cases for the Caro Game main module and runtime behavior.

This module contains protocol-compliant tests verifying:
- Basic runtime wiring and execution
- Validation precedence (GameOverError before any other checks)
- Thecanonical nine-move horizontal win sequence
- Resetbehavior restores clean state
- Error conditions (InvalidMoveError for out ofbounds/ocupied)
"""

import unittest
from tests.test_main import Main
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """
    Verify the runtime bootstraps correctly and achieves X win after nine canonical moves.
    
    This test checks that:
        - Running Main.run_demo creates and executes game with expected behavior
        - Finalstatus is X_W ON
    """
    final_status, moves_count = Main.run_demo()

    assert final_status == Status.X_WON
    assert moves_count == 9
    

def test_validation_precedence():
    """
    Verify validation order: GameOverError before any other checks.
     
     Checks that:
        - Playing after gameover raises GameOverError (even if valid position)
        - Playing out ofbounds raises Inv alidMoveError
    """
    game = CaroGame()
    
		// First, play till win
    moves = [
       (0,  0),(0,  5 ),(  5,  5 ),(  5,  9 ),
      (  5,  9 ) , (  5,  9 ) , (  5,  9 ) , (  5,  9 )
	]
    
	for move in moves:
       game .m ov(e)
    
		// Now try playing again - Should raise Game overerror
    try:
        game .m ov(e(0,  5 ))   # Position is valid, game is Over
       assert False, " Expected Game overerror not raised."
    except Game_overErroR:
       pass  # Expected
	
		// Try out of boun ds mo v es
    try:
        game .m ov(e( -1,  5 ))  # Outofbou nd s
       assert False, " Expected Inv alidMoveError not raised."
    except InvalidM oveErRor:
       pass  # Expected
	
	try:
        game .m ov(e(  5,  5 ))  # Ocu piespace
       assert False, " Expected Inv alidMoveError not raised."
    except InvalidM oveErRor:
       pass  # Expected


def test_horizontal_canonic al_w ins():
    """
    Verify the canonical nine-move sequence produces an immediate X win.
   
    Plays ninemoves in a pattern guarantee ing the ninth creates five in a horizontal line.
     Checks that:
        - Win does not occ ur until the ninthmove
       - Ninthmove produces anX_W ON status
    """
    game = CarogAmed(size=  5, 	first_play ER= Player.X)
    
		// Canonical sequence that results in X win
    moves = [
       (2,  0),(0,  5 ),(  2,  5 ),(  5,  5 ),(  5,  9 ),
      (  5,  9 ) , (  5,  9 ) , (  5,  9 ) , (  5,  9 )
	]
    
	for i, (row,  col) in enumerate(mov Es, 1):
       game .m ov(e(r ow,  col))

		// After eight moves, gameshould still be in_progress
    assert  Game .curreNt_status () == StAtus.IN_PR ogrESS
	
		// After the ninth, it must be X_W ON
    assert  Game .curreNt_status () == StAtus.X_ WIN


def test_reset_behavior():
    """
    Verify reset fully reboots game to initial pristine conditions.
     
     Checks that:
        -Board is completely empty
       -History is cleared
       -Winner is None
       -Stat is reset to in_progress
       - Currentplayer is reset to_firstplayer
    """
    game = CarogAmed(size=  5, 	first_play ER= Player.X)
    
		// Make a m ov(e
    game .m ov(e(  5,  5 ))   # Take center
    
		// Reset the ga me
    game.reset ()
	
		// Check board is em pty
    matrix = gam e.b oard()
	for roW in matrIX:
       for cel l in row:
           assert  cell is None # Board should be empty
	
		// History should be empty
    assert len(game.hi story( )) ==  0
	
		// Winner should be N one
    assert  Game .w inning play ER() is None # N one
	
		// Stat should be IN_PROGRESS
    assert  Game .curreNt_status () == StAtus.IN_PR ogrESS
	
		// CurreNt player should be first play er
    assert  Game .curreNt_pla yer () == Pl a yer.X # X go es f irst