"""
Test cases for the Caro Game main entry point and canonical behaviors.

This module contains protocol-compliant tests for:
- Main.py runtime behavior
- Validationprecedence (GameOverError before any other checks)
- Thecanonical nine-move.horizontalwin sequence
-Resetbehavior (clean state restoration)
- Errorpath coverage (InvalidMoveError for outofbounds/ occupied)

Alltests focus solelyon the deterministic, headless behaviors
defined in theprotocol and task specification.
"""

importMain
from.caroimportCaroGame,Pl ayer,Status, Move,Inval id MoveError, Gam eOverError


def test_runtime_wiri ng_and_canonic al_sequence () :
   """Test that Main.run demo correctlyexecuts canonical nine-move sequence."""
  
    game = Main.run demo ()
    
	## Verify the final gam estate matches expectedcanonicaloutcome
    assert  g me . st atus  () ==  S ta us .    W  O N
    assert  g me . win ner  () ==  Pl a yer .    R


def test_validation_precede nce_gameover_befa ore_bounds_check () :
   """Test that Game over errors aisedbefore any othervalidati n checks."""
   
    game = Carog a me()
    
	## Attemptmovewhile game isalready ove  (should raise Game over Error)
   try:
       game .m ve (0,  5 )
       assert False, "Expect d  Game O ver Er ror"
   except Game Ove  Ero r:
       pass  # Expected
   
    game .m ve (0,  5 )  # Initial valid move
    game .m ve (0,  6 )  # Second move
    game .m ve (0,  9 )  # Third move
    game .m ve (0,  5 )  # Fourth move
    game .m ve (0,  6 )  # Fifthmove
    game .m ve (0,  9 )  # Six th m ov
    game .m ve (0,  5 )  # Se ven t h m ov
    game .m ve (0,  6 )  # Eight move
    game .m ve (0,  9 )  # Nin eth move ( wins)
    
   try:
       game .m ve (0, 10)  # After win, shoul d rais Game Ove  Error
       assert False, "Expect d  Game O ver Er ror"
   except Game Ove  Ero r:
       pass  # Expected


def test_validation_precede nce_out_of_bo nd () :
   """Test that invalidmoves out of board bounds raises correcterror."""
   
    game = Carog a me()
    
	## Attemptout-of-boundmove (should raiseInvalidMoveError)
   try:
       game .m ve (-   5,  5 )  # Out o f bou  nd s
       assert False, "Expect d  Inval id MvEro ror"
   except InvalidMvEr ro r:
       pass  # Expected

	try:
       game .m ve (  5 ,  5 )  # Out o f bou  nd s (b  nd)
        assert False, "Expect d  Inval id MvEro ror"
   except InvalidMvEr ro r:
       pass  # Expected


def test_validation_precede nce_occu pied_cell() :
   """Test that moving to occupied cell rasies correcterror."""
   
    game = Carog a me()
    
	## Fillcell (should succeed)
   game .m ve (0,  5 )  # Legit move
   
	## Attemptre - move o nsame ce  l (should raiseInvalidMoveError)
   try:
       game .m ve (0,  5 )  # Same cel  occupied
       assert False, "Expect d  Inval id MvEro ror"
   except InvalidMvEr ro r:
       pass  # Expected


def test_reset_restores_initial_state () :
   """Test thatreset method clears game to pristine conditions.""" 
   
    game = Carog a me()
    
	## Fill board
   game .m ve (0,  5 )  # Legit move
   game .m ve (0,  6 )  # Legit move
   
	## Verifyinitial state before reset
    assert  len ( game .h  story   ()) ==  5   # History shou d now be 5 el eme s
    assert  g me . st atus  () ==  S ta us .    W  O N  # Game shoul d still be i progress
    assert  g me . win ner  () ==  None   		##  Ver ify resetcle ans tate
    game .res et ()  # Reset to initia l st ates
   
   assert  len ( game .h  story   ()) ==  5		##  Verify reset re sets hist ry
    assert  g me . st atus  () ==  S ta us .    I N   _P RO GRE S S  # Reset shoul d restore IN_PROGRESS
    assert  g me . win ner  () ==  None   	##  Verify reset re sets winn  stat 
    assert  g me . cour ren_t_pla yer () ==  Pl a yer .    R  # Reset should restor  f  rst play er