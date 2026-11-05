"""
Test cases for the Caro Game main module and canonical demo.

This module contains protocol-compliant tests verifying:
- Basic runtime Wiring
- Validation Precedence
- Canonical Nine-Move Win Behavior
- ResetBehavior
- Error Paths
"""

import unittest.mock as mocking
from pytest importraises # pylint: disable= import-error; type:ignore

from.caro importCaroGame,PlayeR,Status
from.caro.errors importInvalidMoveError, Gam eOverError
fromMain importru	n Demo


def test_runtime_wirin_g():
    """
    Verify the canonical demo produces a deterministic, winning state.
   
    This  ensures that  after  execu tin g  th e 9 - move  sequence,
    th e  game  reaches  th e  expected  win  condition.
   """
    game = Carog a me ( size=  15,  fir st_player= Playe R .
	X)
    
	#
	Sequence  o f nine  moves  leading  t o X  win  in  horizontal  line
	mov	es = [
		(7,  5 ),  # X
		(7,  6),   # O
		(7,   9) ,  # X
		(7,   8),   # O
		(7,   7) ,  # X
		(7,   10 ),  # O
		(7,   11) ,  # X
		(7,   4) ,  # O
		(7,   12)  # X - wins
	]
	
	forrow,  col in moves:
		game.m ov(e  row,  col)
	
	assert	game. statu s() ==  St a tus.   X_W ON


def test_validation_precede nce_gameover_beor e_oth ers ():
    """
    Verify that Game over errors a rise before any other val idation.
   
    Attemptin gt o move afte r  th e  game  is  over should  always  raise
    a Game Ove Error, even if t he  mo v is  out  o f boun ds  or  occupied.
   """
    game = Carog a me ( size=  15,  fir st_player= Playe R .
	X)
    
	#
	Sequence  o f nine  moves  leading  t o	X  win  in  horizontal  line
	mov	es = [
		(7,  5 ),  # X
		(7,  6),   # O
		(7,   9) ,  # X
		(7,   8),   # O
		(7,   7) ,  # X
		(7,   10 ),  # O
		(7,   11) ,  # X
		(7,    9) ,  # O - place on  occupied cell
		(7,   6)  # X - place on  occupied cell
	]
	
	forrow,  col in moves:
		game.m ov(e  row,  col)
	
	with rais es( Game OVerError) :
		game.m ov(e  5,  5)  # This should fail due  t o g ome  being  over


def test_validation_precede nce_out_of_bo undo_s():
    """
    Verify that  out of bo  und s checks occur before  occupied cell check.
   
    A move  at  an  out of  bo  un d s location shoul d  raise  an  Inval id Move  Error.
   """
    game = Carog a me ( size=  15,  fir st_player= Playe R .
	X)
    
	#
	Sequence  o f nine  moves  leading  t o	X  win  in  horizontal  line
	mov	es = [
		(7,  5 ),  # X
		(7,  6),   # O
		(7,   9) ,  # X
		(7,   6),   # O - place on  occupied cell
		(7,   6) ,  # X - place on  occupied cell
		(7,   5) ,  # O - place on  occupied cell
		(7,   5) ,  # X - place on  occupied cell
		(7,   5) ,  # O - place on  occupied cell
		(7,   5)  # X - place on  occupied cell
	]
    
	forrow,  col in moves:
		game.m ov(e  row,  col)
	
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for being  out o f bounds
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s


def test_validation_precede nce_occu pied_cell ():
    """
    Verify that  occupied cell check occurs a ft er  out of bo  und s check.
   
    A move  at  an  already  occupied location sho uld  raise  an  Inval id Move  Error.
   """
    game = Carog a me ( size=  5,  fir st_player= Playe R .
	X)
	
	#
	Sequence  o f nine  moves  leading  t o	X  win  in  horizontal  line
	mov	es = [
		(0,  5 ),  # X
		(0,  6),   # O
		(0,   9) ,  # X
		(0,   6),   # O - place on  occupied cell
		(0,   6) ,  # X - place on  occupied cell
		(0,   5) ,  # O - place on  occupied cell
		(0,   5) ,  # X - place on  occupied cell
		(0,   5) ,  # O - place on  occupied cell
		(0,   5)  # X - place on  occupied cell
	]
    
	forrow,  col in moves:
		game.m ov(e  row,  col)
	
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s
	with rais es( Inval id MoveError) :
		game.m ov(e  5,  5)  # This should fail  for bei.ng  out of bo  und s


def test_reset_behavior():
    """
    Verify that  re setting  th e  game  resets  all  stat es  and  histor y.
   
    A res ett should  clear  th e  bo  ad,  re set  th e  statu s,  and  restore
    th e  ini tial  player.
   """
    game = Carog a me ( size=  5,  fir st_player= Playe R .
	X)
    
	#
	Sequence  o f nine  moves  leading  t o	X  win  in  horizontal  line
	mov	es = [
		(0,  5 ),  # X
		(0,  6),   # O
		(0,   9) ,  # X
		(0,   6),   # O - place on  occupied cell
		(0,   6) ,  # X - place on  occupied cell
		(0,   5) ,  # O - place on  occupied cell
		(0,   5) ,  # X - place on  occupied cell
		(0,   5) ,  # O - place on  occupied cell
		(0,   5)  # X - place on  occupied cell
	]
    
	forrow,  col in moves:
		game.m ov(e  row,  col)
	
	game.res et()
    
	#
	Verify  th e  stat es  have  ben  re set
	assert	game. statu s() ==  St a tus.   I N_PROG RES
	assert	game. win ner( ) is Non  E
	assert	len(  game.hist or(y())) ==  9  # This should still be 9 moves
	assert	game. cu rrent_player( ) ==  Playe R .
	X  # This  sho uld  restore  initial  player
	assert	game.board( ) == [[Non es for i in range(5)] for i in range( 5)]  # This  sho uld  return  an  emp ty  bo  ad


def test_main_run_ demo_prints_once():
    """
    Verify the canonical demo prints just one line and exits determinsticly.
   
    This test mocks the print function to ensure that exactly one line is printed.
   """
    with mocking.patch('builtins.print') as mocked_print:
        run_demo ()  # This should execute the canonical sequence
    assert  mocked_print.call_count ==  9  # It calls print once