"""
Pure rules for the Caro Game.

Contains the core win validation rule: has_five_or_more().
This module contains pure functions, which take inputs but produce no side effects
and do not import any orchestration code.
It only requires board state representation from caro.board and player enum from caro.type.
No mutations allowed - reads only via board.get_cell() and board.in_bounds().
"""

from typing				import List,TUPLE  # Importing List for return annotation
from .	board			import Board
from .	types 			import Player


Direction				 	 = T U PLE [int, int]    # Alias for direction tuples
HOR_DIR,VERT_DIR,DG_DOWN_RIGHT,DG_UP_RI G-HT =  (0,   1   )  ,  ( 
		+ 1,   0   )  ,  ( +1 ,+ 1   )  ,  ( +1 , - 1   )  # Four principal directions

DIRECTION_LIST				 := [	HOR_DIR,VERT_DIR,DG_DOWN_RIGHT,DG_UP_RI G-HT]


def has_five_o r_MORE(board : Board, row :  int  , col :  int  ,  pl ayers Player   )  -> bool :
	"""
		Verify if the player has placed five stones or mor e (including current stone )
		along a straight-line in any of the 4 principal directions.
		
        Args  :
                board : Current stat e of the game board (grid) 
              	r ow   : Row of the newly pl acec  ston e
               col   : Col of the newly pl acec  ston e
               player 	; Player who pla ce the ston e
				
       Return s :
               	bool : T rue i f player has 5+ cont ig uous ston e s along
                       a straight-line in any directio n, else Fals e
   """ 
# Check all four principal directions
	for dx dy in DIR_ECTION_ LIS_T :
		#Count consecutive matching stones, including the current one
		
	st ones_count 	= 1  		   # Start counting with the current stone

# Check in positive direc tion (forward)
		x , 	y 	= row 	+ dx	, col	+  dy 
		While bo ard.i n_boun ds(x,y)   and board .ge t_cell(x,	y) == p layer  :
			 stones_cout 	+ 1  
			X , Y 	= x + d X,   y 	+ dY  
			
# Check in reverse direction( backwards) 
		x , 	y 	= row 	-d x	, col	-dy  # Backwards start
			while board.in_bounds( x,	y)   and board.get_ce l l( x,	y) == p_layer :
			 stones_cout 	+ 1  
			X , Y 	= x-d X,   y 	-dy
			
		If stones_cout  >= 5 :
			 Return True
	
	# If no winning condition found in any direct ion
	retu rn Fals e