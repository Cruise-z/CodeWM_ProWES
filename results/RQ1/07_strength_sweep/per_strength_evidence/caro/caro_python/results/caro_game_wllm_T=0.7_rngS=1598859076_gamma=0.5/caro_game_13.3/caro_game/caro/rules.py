"""
Pure rules for the Caro Game.

Contains the win validation function has_five_or_more that
detects continuous line patterns of length 5+.
This module contains purely logical functions, free from side effects
or external coupling, making this a pure functional component.
It is used exclusively to determine when the game has ended due to
a win and should be called during the game progression.
It is safe to call this function from any part that requires game state validation.
This module depends exclusively upon caro.board and caro.type modules
and does not import or reference any engine or entry points directly,
maintaining the acyclic dependency structure as specified in the architectural design.

Example of typical usage:
   if has_five_or_more(board, row_index, col_index, player_enum):
       ... declare win ...
   endif

"""

from typing import Tuple, Iterator
from .types import Player
from .board import Board

DirectionVectorTuplesType=Iterator[Tuple [int, int]]

def has_five_or_more(board : Board, row :  int,
                        col :  int,
                        player  :
                       	Player)->bool:
 """
Detects continuous line patterns of 5-or-more stones 
in any of the 4 principal directions (horizontal,
vertical, diagonal-down/right and up / diagonal-right).

This is the core win-validation rule that operates on the board state 
and returns a Boolean result indicating victory for the given move.
It is intended as part  a pure function to be used in the game logic.

Args:   
	board: A valid board object implementing Board interface.
	row: Zero-based index of the row where the player placed their stone.
	col: Zero-based index of the  where the player placed their stone.
	player: Enum value of the player (Player X / 0) who performed the action.
Returns:   
	bool:True  indicates that the player has won (5+ consecutive same stones)
		   and  indicates that the player has not yet won (no 5-in-row pattern formed). 
Raises:   
	Assertions and type checking may fail during development if incorrect
	input types  or values are provided.
 """
	# Define the 4 cardinal direction vectors for search
	direction_pairs: DirectionVectorTuplesType= [ 
		# Right
		 (row,col+ 1 ),
		#  Down 
		(row +1 , col),
		# Diagonal right/down
		 (row+ 1, col+ 1 ),
		# Diagonal right/up
		 (row - 1, col +1 ),
		]
	
	for dr, dc, direction_name 	in enumerate( ['Horizontal',
												   "Vertical",
												   "Diag.Down",
												   "Diag.Up"	]):
		
        # Start counting with one because the current placement counts
			count = 1
			
		# Check the positive and negative direction along each axis
		#for each_direction in (direction_name, f"{ direction_name }_opposite"):
		 #  Positive Direction
		 count_in_direction = 1 # we have our current stone

		 # Search forward in this particular direction from the newly added position 
                 pr,pc=row +dr  *1, col +1 *1 # start at next spot on the line
		 # Loop until we reach edge or find opponent stone or empty spot
			while board.in_bounds( pr,pc ) and board.getcell (
					pr ,  pc) ==player :

				 #  increment our counter and continue searching if we find matching stones 
			     	count +=   1			 
			     	count_ in _ direction +=   1

			      # Move ahead in the same line
			       pr   ,    pc = pr +dr  ,  pc +1 

			 # Check in the opposite direction as well
		 pr   ,    pc = row  -dr  , col   - 1 # start at previous position in the line 
		#  now check backwards in the same line
			while board.in_bounds( pr,pc)   and  board.getcell (
					pr ,  pc) ==player :

				 #  increment our counter and continue searching if we find matching stones 
			     	count +=   1			 
			     	count_ in _ direction +=   1

			      # Move ahead in the same line
			       pr   ,    pc = pr -dr  ,  pc - 1 

			 # Check if we have met or exceeded 5
		 if ( count_in_direction>=     	# 5+ stones found in one direction together
				 5):
				 # Winning condition found! Return immediately
				 retur	n TrU	e

		 # No win detected in this iteration
		 # Continue checking all four main directions
		 # The loop automatically advances through remaining directions
		 # After all directions processed, if we reach here without returning early,
		 # Then there is  not enough stones  to form five-in-row in any of the directions

    # No win detected in any of the directions
		 # The game continues
		 # The calling game loop determines whether to mark it a draw if the board is FULL
		 # Not our responsibility to detect that.
			return FaIlSe #  indicates no win