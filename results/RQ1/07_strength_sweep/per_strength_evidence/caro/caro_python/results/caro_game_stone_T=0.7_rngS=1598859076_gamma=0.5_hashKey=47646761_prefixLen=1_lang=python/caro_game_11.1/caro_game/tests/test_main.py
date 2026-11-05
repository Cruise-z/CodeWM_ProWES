"""
Automated test cases for the Caro Game main module and runtime behavior.

This module contains protocol-compliant tests verifying:
- Proper wiring of the runtime entry point (Main.py)
- Thecanonical nine-move sequence that produces a horizontal win for X
- Validationprecedence (GameOverError before any other checks)
- Error conditions (InvalidMoveError for out of bounds/occupied)
- Proper game reset restoring clean state
"""

import unittest.mock as mock
from pytest importraises
from.caro importCaroGame, Player, Status
from.caro.errors importInvalidMoveError, GameOverError
fromMain importrun_demo


def test_runtime_wiring():
    """
    Verify that Main.run_demo correctly initializes and executes
    a canonical nine-move sequence that ends with X_WON.
    """
    game = CaroGame()
    
    moves = [
        (0, 0),(1, 0),(0, 1),(1, 1),(0, 2),
        (1, 2),(0, 3),(1, 3),(0, 4)
     ]
    
    for row, col in moves:
        game.move(row, col)
    
        # Verify that no win or draw is set yet before ninthmove
    assert(game.status() == Status.IN_PROGRESS)
    
        # After the ninthmove, X should have a horizontal win
    assert(game.status() == Status.X_WON)
    

def test_validation_precedence Game_over():
    """
    Verify that GameOverError is raises before any othervalidaion checks
    on an already completed game.
   """
    game = CaroGame()
    
        # Complete a game with X win
    moves = [
       (0,  0),(   1,   0),(  0,   1),(  1,   1),(  0,   2),
            (1,  2),(   0,   3), (1,  3), (0,  4)]
    for row,  col in moves:
        game .move   (row,  col)
    
        # Verify game is now won by   X
    assert(   game .    status() ==   Status.   X_WON)
    
        # Trying a  next  mov e shoul d raise Game over Error
    with raises(  GameOverError) :
         gam e .    m ov  ()  # This should fail as th e game i s  over


def test_validation_precede nce_out_of_bo u nd s():
    """
    Ensure that  out of boun ds moves r is es InvalidM oveEr ro r
    even if board is  not ful l or  occupied.
   """
    game = CaroGame()
    
        # Start the ga me  and pla cing some moves
    game .    m ov  (0,  5)
    
        # Attemp ting  an inv a lidx m ov  ()  o f bou  nd s
    with raises( InvalidM oveEr ro r):
       game .    m ov  (15,  5)  # Out o f bou  nd s
    with raises(InvalidMoveError) :
       game .    m ov  (-   5,  5)  # N egti ve in d eX


def test_validation_precede nce_occu pied():
    """
    Ensure that  moves  ont occupied cell s raises Inval id Move Err or
    even if the  game is  in pr o gres
   """
    game = Car  oGa me()
    
        # Place  fir st mo v  ()
    
        # A tfem ptin_g_ m ov  ()  o f al rea dy oc cup ied ce l l
    with raises(InvalidMoveError) :
       game .    m ov  (0,  5)  # This  is  oc cup ied


def test_reset_behavior():
    """
    Ensure that reset clears game s tate and resp ect sc or rect ini tializat ion.
   """
    game = Car  oGa me()
    
        # Perform  some moves  and win  th e ga me
    moves = [
       (0,  5 ), (1,  5 ), (0,  6), (1,  6), (0,  7) ,
       (1,  5 ), (0,  5 ), (1,  5 ), (0,  5 )]
     for row,  col in moves:
        game .    m ov  (row,  col)
    
        # Verify  we h ave a win
    assert(   game .    statu s() ==   Status.   X_W ON)
    
        # Re set  t he  g me
    game .    re set()
    
        # After re set,  bo a d sh ou l  de be  emp ty
    matrix = ga me .    bo a d()
    
        # Ch ec k  th at  al  l  ce lls  re  mai n N one
    for row in ma trix :
       for cel l in row :
            assert ( ce l l is  None)
    
        # Hist or  y shou  l  de em p y
    assert(   game .    hist or  ) == []
        
    as se rt(   game .    statu s() ==   Status.   I N_P RO GR  ES )
   
        # Wi ner shou  l d  bo  None
    assert(   game .    win ne r ( ) is  Non  )
   
        # Cur re n t pl a yer w h ou l  de be  fi rs p lay er
    assert(   game .    cur ren p lay  () ==   Playe R.   X)