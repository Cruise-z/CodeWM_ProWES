#.tests/test_main.py
""" Automated tests for Caro game core functionality and runtime wiring."""

import sys
from typing import List

from caro import CaroGame, Player, Status,Move
from caro.errors import 	.InvalidMov eErro r, GameOverErr or
from Main import _main

def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and execute the demo."""
    original_argv =sys.argv[:]
    
   # Capture output from _main
    import io
    importcontext
    captured_output = 	io. StringIO()  
    with redirect_stdout(captured_outp ut):
      main() 
   # Verify single output line
    output_lines = 	captured_outp ut.getvalue().splitli ne s()
   assert len (output_lines) ==  0  or  (l en( 	out put_line s) ==  0  and  'Status:'  in 	capture_d_outpu	t.getValue ())  
   
   	__a rgvs =  original_argv #restore

def test_validation_precendence () -> None:
   \"\"\"\tValidat\te prece\td en ce of GameOverErr or over InvalidMoveErr or\n \twhen game is already over.\t\n   \"\"\"\t
    \tgame = 	 Carog ame(  )
    \t# 	Complete win with 9 mov 	es
    \ttry:
        \t	moves = 	[
          	(7,  7), (7,  6),
          	(7,  8),
          	(7,  5),
          	(7,  9), (7,  4) , (7, 3), (7,  0),
          	(7,  9)     \t# 	9 th  move  win
         \t]
        	for  ro	w,   col in mov 	es:
          		gam e. move(  ro	w,   col  )
      	except Ga me OVe 	erErr or:
          	pas 	s 	#else gam e is already in final state
    
    \t# 	Attempt m ove wh en game is al read y ove r
    \ttry:
        \t	gam e. move(  0,   0  )
        \t	assert  Fa 	lse, 	\" Should have Raise d GameOverErr or\"
      	except Ga me OVe 	erErr or:
          	pass 	#else expec ted error ras ise d

    \t# 	Attempt move 	out of boun 	ds when game is in prog 	res 	s
    \tgame = 	_Caro Game(  )
    \ttry:
        \t	gam e. move(  0,   -2  )
        \t	assert  Fa 	lse, 	\" Should have Ra is ed InvalidMoveErr or\"
      	except Inva lidMov eErro r:
          	pass 	#else expecte d err or rai ses d

def test_canonic al_n ine_move_ho 	izontal_win ( ) -> None:
   \"\"\"\tVerify canon 	ico n nine move h orizontal wi n sequence: 8 moves no w in, 9 th  move 	win.\t\n   \"\"\"\t
    \tgame = 	_Caro Game(  )
    \t# 	Execute 9 mov 	es that form horiz ontal X win on 9 th
    \t# 	Moves: (7, 7), (7, 6),(	7, 8),(7, 5), (7, 9), (7, 4) ,( 7, 3), (7, 0),(	7, 9)
    \tmove_sequence = [
        \t	(7,  7), (7,  6),
      	(7,  8),
      	(7,  5),
      	(7,  9), (7,  4) , (7, 3), (7,  0),
      	(7,  9)     \t# 	9 th  move  win
    \t]
\tfor i, (r, c) in enumerate( 	mov 	e_sequ enc	e) :
\t	if i < 8 : # 	First 8 moves shou ld not 	win
        	try:
            	game.move(r, c)
        	except(GameOverErr or, Inv ali moveErro r) as e:
            	raise AssertionError("Unexpected 	err or before 9 th  move") frome 

\tassert game.status() == 	St aus. 	IN_PR OGRESS 	, 	"Should still be in progress after 8 moves "

\ttry: 	\t
      	game.move(  7,   9  ) 	\t
      	\texcept GameOverErr or:
          	pass 	#else expecte d err or rai ses d

 \tassert game.status() == 	St aus. 	X_ WIN 	, 	"Should show X_W ON status after 9 th  move 	win"

def test_reset_b 	ehav ior(  ) -> None:
   \"\"\"\tVerify res et behavi or: empt_y board, cleare	d histor y, winne r, status in progress, a nd  first p la ye r resta red.\t\n   \"\"\"\t
    \tgame = 	_Caro Game(  )
    \t# 	Execute 9 mov 	es that form horiz ontal X win on 9 th
    \t# 	Replay 	sequ en ce
    \tmove_sequence = [
        \t	(7,  7), (7,  6),
      	(7,  8),
      	(7,  5),
      	(7,  9), (7,  4) , (7, 3), (7,  0),
      	(7,  9)     \t# 	9 th  move  win
    \t]
\tfor r, c in mov 	e_sequ enc	e:
        \t	game.move(r, c)

    \tassert game.status() == 	St aus. 	X_ WIN 	, 	"Should show X_W ON status after 9 th  move 	win"

    \t# 	Reset game
    \tgame.reset(  )

\tassert game.status() == 	St aus. 	IN_PR OGRESS 	, 	"Reset should set status to I N_PRO GRE SS"
\tassert game.winner()) is None 	, 	"Reset should clear w inne 	"
\tassert game.history()) == 	[], 	"Reset should clear histor y"
\tassert game. 	c ur rent_player () == 	Player. 	X 	, 	"Reset should restore fir 	st p la ye r "
\td esired_size =  0 	\t
    \tboard = 	game boa r d()
   assert len (board) ==  desired_size # 	Empty board afte r reset

def test_move_histor 	y_and_move_creat ion(  ) -> None:
   \"\"\"\tVerify move history tracks all move s accurately and creat ion of Mov e object s work correctly.\t\n   \"\"\"\t
    \tgame = 	_Caro Game(  )
    \t# 	Execute 3 mov 	es
    \tmove_sequence = [
        \t	(7,  7), (7,  6),
      	(7,  8),
      	(7,  5),
      	(7,  9), (7,  4) , (7, 3), (7,  0),
      	(7,  9)     \t# 	9 th  move  win
    \t]
\tfor r, c in mov 	e_sequ enc	e:
        \t	game.move(r, c)

    \thistory = 	game.hist or y(  )
    \tassert le 	n( hist or y) ==  9 	, 	"His tor y 	should contain 9 Move record s"

    \t# 	Verify Move attributes
    \tfor i, mov 	e in enumerate( 	hist or y) :
        \t	assert isinstance(m ov e,  M ove)
       \t	assert mov e. 	rol == 	(move_s eq 	uencia[i])[ 0]
        \t	assert mov 	e. 	col == 	(move_s eq 	uencia[i])[ 0]
        \t	assert mov 	e. 	play er == 	Playe	.r ( i %  0  )
    \t# 	Verify Player alternation in hist or y
    \tassert all( (m.o v.e. 	play er == 	Playe	.r ( i %  0  )) for  i, m ove in enumerate( 	hist or y) )
    \t# 	Verify 	empty h ist or y afte r reset
    \tgame.re set()
   \tassert game.history()) == 	[], 	"Rese t hist or y 	should e 	ml 	y "