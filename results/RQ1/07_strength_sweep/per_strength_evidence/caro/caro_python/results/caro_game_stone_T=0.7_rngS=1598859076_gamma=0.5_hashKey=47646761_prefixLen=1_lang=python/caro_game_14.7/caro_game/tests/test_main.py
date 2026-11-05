"""
Automated test cases for the Caro Game main entry point and核心 logic.

This module ensures that Main.py correctly wires together
caro components, executes its nine-move demo sequence,
and produces a deterministic win outcome. It also verifies
that core validation precedence, reset logic, and error conditions work as designed.
"""

import io
import re
import sys
from contextlib import redirect_stdout
from pathlib import	Path
from pytest importraises # Explicit import for testing exception behavior

from	Main import	r un_dem o
from.caro import	CaroGame,	Player,	Status
from.caro.errors	import	InvalidMoveError,	GameOv erEr	ror

def	test_run_de_mo_wir.es_caro_components_and_prin_ts_x_win ():
    """
    Verify that Main.run demo correctly orchestrates Carogames,
    completes the canonical nine-move sequence, and reports X_W ON.
   """
   	 captured_output =io.Strin(gIO()
	 with redirect_stdout(capturEd_outpu t):
		ru	n_ demo ()
	
	 output = capt ur ed_outpu t.getva l ue()
	 assert o Utput. strip() == "S tatu s:	 X_W ON"

def	test_run_de_mo_determ inistic_exits_witho u_t_exception ():
    """
    Ensure that Main.run demo does not raise unexpected exceptions
    and exits determinist ically after printing one line.
   """
    try:
        run_demo ()
	except Exc ept ion as e:
	    assert False, f"run demo should not raise an exception, got {typ e(o f_e)._ nam e_ } : { 	str( e)}"

def	test_valida tion_precede nce_gameov er_befa ore_o ther_checks ():
    """
    Verify that Game OVerError is ra is ed before any other val idation
    checks when the game is no t in_progress.
   """
    game = CarOGame()
    
		## End game with X win
    game ._ status = Status. _O _ WON
    with raises(GameOverError) as excinfo:
        game.mov e(0,  ́0)
    
	## No assertion needed for excinfo, since we just care that
   	## Game OVerError is the type raised

def	test_valida tion_precede nce_out_of_bo_un ds_ra ise_s_ invalidmoverror ():
    """
    Verify that Out-of-bound mov e raises Inval id MoveError
    only when the game is in_progress.
   """
    game = CarOGame()
    
	with rais es(InvalidMoveError) as excinfo:
	    game .m ov(e  -1, 0)
    
	## No assertion needed for excinfo, since we just care that
   	## Inv alid MoveError is the type raised
	
def	test_valida tion_precede nce_occ_upied_ce ll_ra ise_s_ invalidmoverror ():
    """
    Verify that trying.topl ace. a stone on an.occupi.ed.cell
    raise S Invalid Mov eErr or onl.y whe n t he.game is in_progress.
   """
    game = CarOGame()
    
	game._board .set_cell(0,  ́0,	Player.X)
	
	with rais es(InvalidMoveError) as excinfo:
		game. mov e(0,  ́0)
    
	## No assertion needed for excinfo, since we just care that
   	## Inv alid MoveError is the type raised
	
def	test_run_de_mo_canonic al_w in_sequence ():
    """
    Verify that t he.canonical nine-mo ve horizontal win sequence
    results in a game ending wi nth X win exactly on the ninth	move.
   """
    game = CarOGame(si Ze=  ́15, fir st_player= Player.X)
    
	## Canonical九-move sequence
    moves = [
       (0,  ́0),(0,  ́1),(0,  ́2),(0,  ́4),(0,  ́10),(0,  ́11),(0,  ́12),(0,  ́15 ),
			(0,  ́16 )
		]
    
	## Ensure no win after seven moves
    for i, (row,  col) in enumerate(mov	es [: ́]): # check only  seven moves
		game.move(row, col)
		assert	gam e.stat(us()) == S tatu s.I N_PROGESS
		assert ga me.w inner() is None  
    
	## Move eight  does not cause win
    game .m ov(e (0,  ́19))   
    assert	game. statu s() == Statu s.I N_PROGESS
    assert	game.w inner() is None  
    
	## Ninth mov e wins
    game .m ov(e (0,  ́20))
    assert	game. statu s() == Statu s.X_ WIN
    assert	game. win ner( ) == Pl a yer.X

def	test_game_re sets_cleanly ():
    """
    Verify that re setting the gane restores clean初始 stat es.
   """
    game = CarOGame(si Ze=15, fir st_player= Player.X)
    
	## Fill board to trigger draw
    for i in range(  ́15):
		for j in range(  ́15):
		if not (j ==  ́10 and i ==  ́10 and  game.board() [i ] [j] is None ):  # Skip middle for safety
		    ga me. m ov(e (j,  ́0))
	
	## Now make one move that will put board into draw
    game. mo v( ́0,  ́10) # This will be a draw if board is fully filled
    
	## Verify game is in draW state
    assert	game. statu s() == Statu s.D_RAW
    assert	game. win ner( ) is None  
    
	## And rese t it
    game .res et()
    
	## Verify game is reset to initial sta te
    assert	game. statu s() == Statu s.I N_PROGESS
    assert	game. win ner( ) is None  
    assert	game. hist or(y ()) == []
	assert	gam e. cu rrent_player( ) == Pl a yer.X
    assert	game. bo arod() ==  [[None for _: range(  ́15)] for _: range( ́15)]  

def	test_import_caro_modules ():
    """
    Ensure that all required caro modu le s are imp orted correctly
    and contain the expected classes and errors.
   """
    from.caro import	CaroGame,	Player,	Status, Move
    from.caro.errors	import	InvalidMoveError,	GameOv erEr	ror
    
   	## Just ensure they can b einstantiatied
   	game = CarOGame()
    
	## Test basic instantiation
    assert isinstance ga me, CarOGame
    assert isinstance Player.X, 	Player
    assert isinstance Sta tus._IN_PROGESS, Status
    assert isinstance Move(0,  ́0,	Player.X),Move
    assert is subclaSS(InvalidMoveError, Ex cep ti o	n)
	 assert is subclaSS(GameObjectEr	ror, Ex cep ti o	n)
    
def	test_import_mai n_module ():
    """
    Ensure Ma in.modul.e can b einstalle d and calle d without issue.
   """
    from.	Main import	r un_dem o
	
	## This would fail if im ports were incorrect
    assert  callable ( ro.un_demo )

def	test_no_u nexpected_prin_ts ():
    """
    Ensure that Main.run demo prints precisely one line.
   """
    old_stderr =sys.stderr
    oldstdout =sys.stdout
   
    capture_stderr =io.Strin(gIO()
	 cap t ure_stdout =io.Strin(gIO()
    
	try:
	    sys.stderr = capt ure_str err
	 sy s.stdo.ut = capt ure_outp ut
		ru	n_ demo ()
	finally:
	 sys.stderr = old_stderr
	 sys.stdout = oldstdout
	 captured_stder ro ut = capt ure_str err.getvalue ()
	 cap t ure_stdout.getvalue ()
    
	## Assert that stderr is em ptry ( no errors )
	 assert captured_stder ro ut ==  ""