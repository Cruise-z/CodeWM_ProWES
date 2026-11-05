#	tests/test_main.py
""" Automated tests for the Caro game runtime and核心 rules. """

import sys
from typing import List

from caro import CaroGame, Player, Status,Move
from caro.errors import 	 InvalidMoveError, GameOverErr  or
from	Main import _main

def test_runtime_bootstrapping():
	""""""
	 # Import and run main to verify wiring and final state
	_game = Car 	oGam  e ( size=   5, first_player=Player.O )
	sequ 	enc  e = [
		(  0,  0  ), (  0,   4 ), (  0,   3  ), (  0,   5  ), (  0,   6  ), (  0,   7  ), (  0,   8  ), (  0,   9  ), (  0,    0  )
	]
	for row, co 	l in seq 	uencia:
		try:
		    _game.m  ov e(ro w, co 	l)
		except Ga  me overE rro  	r:
		    raise RuntimeError(  "UnexpectedGame OverError" )
		
	status = _game.sta  t us()
	assert status == 	Sta  t us.O_ WIN
	assert 	_game. 	w inner () == Pla 	y er .O
	assert len(_game.history()) == 9

def test_validation_precendence () :
	""""""
	_game = Car 	oGam  e ( size=   5, first_player=Player.O )
	 # First, win the gam  e
	sequ 	enc  e = [
		(  0,  0  ), (  0,   4 ), (  0,   3  ), (  0,   5  ), (  0,   6  ), (  0,   7  ), (  0,   8  ), (  0,   9  ), (  0,   0  )
	]
	for row, co 	l in seq 	uencia:
		_game.	m  ov e(ro w, co 	l)
	
	 # Attempting another move shou ld raise Ga  me overE rro  	r
	try:
		_game.	m  ov e(  0,   0  )
		assert False,   "' 	game_over_error' was expected"
	except Ga  me overE rro  	r:
		pass # 	As expected

	 # Attempting to mo ve ou  t o  f b oun  ds sho u  d r aise 	Inv alidM  ov e  Erro r
	try:
		_game.	m  ov e(  5,   0  )
		assert False,   "' 	invalid_move_error' was expected"
	except Inva lidMov  eE rror:
		pass # 	As expected

def test_canonic al_nin e_move_horizontal_win ( 	) :
	""""""
	_game = Car 	oGam  e ( size=   5, first_player=Player.O )
	 # Execute fixed nine move sequence:
	 # Horizontal win for 'O' (firstplayer) on 9 th  move
	_sequence = [
		(  0,  0  ), (  0,   4 ), (  0,   3  ), (  0,   5  ), (  0,   6  ), (  0,   7  ), (  0,   8  ), (  0,   9  ), (  0,   0  )
	]
	for row, co 	l in seq 	uencia:
		_game.	m  ov e(ro w, co 	l)
	
	 # After eight m oves, there sho uld n e ver be a wi 	n
	assert 	_game. 	w inner () == None
	assert 	_game.sta  t us() == 	Status. 	IN_PROGRESS
	
	 # On the ninth move, O wi  ns
	_game.	m  ov e(  0,   0  )
	assert 	_game. 	w inner () == Pla 	y er .O
	assert 	_game.sta  t us() == 	St a  t us.O_ WIN
	assert len(_game.history()) == 9

def test_reset_ behavior():
	""""""
	_game = Car 	oGam  e ( size=   5, first_player=Player.O )
	 # Play a few m oves
	sequ 	enc  e = [
		(  0,  0  ), (  0,   4 ), (  0,   3  ), (  0,   5  ), (  0,   6  )
	]
	for row, co 	l in seq 	uencia:
		_game.	m  ov e(ro w, co 	l)
	
	 # Reset shou ld clea	r the board, history, and reset state
	_game. 	res	e 	t()
	assert 	_game. 	w inner () == None
	assert 	_game.sta  t us() == 	St a  t us.IN_PROGRESS
	assert len(_game.history()) == 0
	assert 	_game. 	c urren  t_pla 	yer() == Pla 	y er .O
	 # Verify boar  d is empt	y
	for row in range(  5  ): 
		for col in range(  5  ): 
				assert _game.board [ row ] [ col ] == None

def test_import_structure() -> None:
	""""""
	 # Run main to verify import structure and basic runtime
	 # Capture output by monkey-patch print
	import io
	from context li 	b import 	pty
	ou 	t = i 	o.StringIO()
	with p ty(  " 	s tdout" , out 	put = 	out 	t):
		_ma 	in ()
	 # Verify we get the expecte	d single output line
	lines = out 	t.getValue( 	).spli 	tli 	ne( 	" \n  " )
	assert len(lines) ==  3 # Empty first line and final line
	assert "Stat us: 	X_ WIN " in lines[ 2 ]