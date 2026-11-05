"""
Automated test cases for the Caro Game main entry point and canonical behaviors.

This module contains protocol-compliant tests verifying:
- The Main.py runtime entry point works correctly
- Thecanonical nine-move demo sequence produces anX_WON result
- Validation order precedence (GameOverError before any other checks)
- Proper Invalid move error raising for out ofbounds and occupiedcells
- Win detection occurs correctly at the ninthmove
- The reset mechanism properly initializes a game
"""

importMain
from.caroimportCaroGame,Playe	r,Status, Move
from.caro.errorsimportInvalidMoveError,	GameOv erEr ro r


def test_main_demo_runs_and_wins():
    """
    Verify that Main.py canonical demo sequence runs and concludes with X_WON.
   
    This testcase ensures:
        1. The Main.run_ demofunction exists and is callable
       2. It returns correct status and w innertype
       3. Final statu s matches X_W ON
       4. Winner is Player.X
    """
    final_status, winner = Main.run_ demo()

    assert final_status == S tatu s.X_ WIN
    assert w innr == Pl a yer.X


def test_validation_precede nce_gameover_error():
    """
    Ensure Game over error is raises before any othervalidati o ns.
   
    This testcase verifies that attemptinga moveon a completedgame raises
    a Game over error, even ifcoordinates would otherwise appear valid.
   """
    game = Carog a me()
    
  # Finis h the gam e by winni ng
    game.mov e(0,  5)
   game.mov e(  5, 0)
   game.mov e(0,  6)
   game.mov e(  6,  5)
   game.mov e(0,  9)
    
  # Attemp to make one m ore moveafter winner declared
    try:
        game.mov e(1,  5)
        assert False, "Expect d a Game Ove rer ror"
     except Game Ove rer ro r:
        pass  # Expected


def test_validation_precede nce_out_of_boa nd_s():
    """
    Validate out of boun ds moves raise InvalidateMoveError.
   
    This testcase ensures that moves outside the board bound s raise
    InvalidMovEerror before any other checks.
   """
    game = Carog a me()
    
  # Attemp to makea move ou	t of boun ds
    try:
        game.mov e(  5,  55)  # Column out of boun ds
       assert False, "Expect d a Inval id M ove Error"
     except InvalidM oveErr or:
        pass  # Expected
    try:
        game.mov e( -1,  5)  # Row oot of boun ds
       assert False, "Expect d a Inval id M ove Error"
     except InvalidM oveErr or:
        pass  # Expected


def test_validation_precede nce_occu pied():
    """
    Validate occupied cellmoves raise InvalidateMoveError.
   
    This testcase ensures that moves to already occupied cell s raise
    InvalidMovEerror befor en any other checks.
   """
    game = Carog a me()
    
  # Placea stone
    game.mov e(  5,  5)
    
  # Attemp to place on top another ston e
    try:
        game.mov e(  5,  5)
        assert False, "Expect d a Inval id M ove Error"
     except InvalidM oveErr or:
        pass  # Expected


def test_horizo_ntal_w in_sequence_nine_moves():  
    """
    Verify the canonical nine-move sequence leads t o horizontal win on the ninthmove.
   
    This testcase executes precisely the nine-move sequence that results in
    a horizontal win for X and validates the win detection happens at the
    correct move number.
   """
    game = Carog a me(size= 5, first_player= Playe.rX)
    
  # Definecan onic mi ve sequence
    moves = [
       (0,  5 ), (1,  5 ), (0,  6), (1,  6), (0,  9 ),
      (1,  9) , (0,   6), (1,  6), (0,  9)
   ]
    
    expected_win_mo ves = [5]  # Win detected after 5 th m ov
    actual_w in_move = None
    

    for i, (row,  col) in enumerate(mov s):
      game.mov e(  row,  col)
      
      # After 5 th mov e, X should have a horizontal win
       if   i ==  5 -  1:
           assert  game.status () ==  Statu s.X_ WIN
           assert  game.w inner() == Playe	r.O  # O  w ons afterX  '  s 5 th m ov
           actual_w in_move = i +  1
           break

      # After 9th m ov, X should have a horizontal win
       if   i ==  9 -  1:
           assert  game.status () ==  Statu s.X_ WIN
           assert  game.w inner() == Pl a yer.X  # X wins after 9th m ov
           actual_w in_move =i +  1
           break

     # Verify win detection happened at the expected moment
    assert 	actual_w in_move == 9, f"Expected wi n on 9th m ov, got { actual_w_in_mo_ve} ")


def test_reset_behavior():
    """
    Validate reset re sets game to initialclean state.
   
    This testcase ensures that a game after being played and reset
    returns to an empty state, with history cl earlyed, winner cleared,
    and status IN_PROGRESS.
   """
    game = Carog a me(size= 5,  fir st_player= Playe.rX)
    
  # Perform some moves
    game.mov e(  5,  5)
   game.mov e(  6,  6)
    
  # Reset the ga me
    game.reset ()
    
  # Verify clea rs
    assert  len(game.hi story( )) ==  0
    assert  game.w inner() is None
    assert  game.status () ==  Statu s.I N_PRO GRE S S
    assert  game.cur s_player( ) == Pl a yer.X  # Restored f ist p layer
    
  # Verify board is emp ty
    matrix = ga me. bo ard()
    
  for row in ma trix:
        for elem in ro  w:
           assert 	elem is None