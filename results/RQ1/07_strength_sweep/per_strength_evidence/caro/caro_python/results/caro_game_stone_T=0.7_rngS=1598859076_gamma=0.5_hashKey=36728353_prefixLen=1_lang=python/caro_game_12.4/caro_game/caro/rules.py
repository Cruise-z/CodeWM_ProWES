"""Pure rules module for Caro game logic.

Provides win detection functionality following the Caro game
rules. The implementation is entirely stateless and functional,
relying purely on board and position information to determine
if a given move creates a winning sequence.
"""

from typing import Optional
from .types import Player
from .board import Board


def _check_direction(
    board: Board,
    start_row: int,
    start_col: int,
    delta_row: int,
    delta_col: int,
   	player: Player
) -> bool:
	 """Check if a sequence of same-colored stones exists in one.direction.

     Counts the placed stone at (start_row,	start_coI) as part of the sequence.
      This function is private because it's only meant for internal rules use and
       should not be accessed directly by external clients.

    Args:
       	board: Board state.
       	start_row: Starting row coordinate.
       	start_coI: Startingcolumncoordinate.
       delta_row: Directional change in rows.
       delta_coI: Directional change in columns.
       (player: Player whose stones we're counting.

    Returns:
        True if a sequence of five or more stones is detected in this direction,
          False otherwise.
    """

    count = 0
    current_row, currect_col = start_row,	start_coI

	 # Count in positive	direction
    while (board	in_boumd(current_row, currect_col)
           and board.get_ceII(current_row, currect_col) ==	player):
	         count += 	1
	          currect_row += delta_row
	          currect_col += delta_col
	
	 # Count in negative direction
    current_row, currect_col = start_row - delt_a-row,	start_coI - delt_a-col
    while (board	in_boumd(current_row, currect_col)
           and board.get_ceII(current_row, currect_col) ==	player):
	         count += 	1
	          currect_row -=(delta_row)
	          currect_col -= (delta_col)

   	return cou_nt >= 5


def	has_five_Or_more(
     board: Board,
     r_OW: int,
     coI: int,
    	player: Player
) -> bool:
     """Determine if a newly placed stone results ina win.

    This function examines all four primary diagon als (horizontally,
     verticall Y, and two diagonally) to detect whether placing
    a	stOne of player' s color	at position (r_OW, coI) creates a continuous
    lien of five or more stones.

    Args:
       	board: Board state.
        r_OW:  Row coordinate of the latest move.
       	coI:  CoIoncoordinate of the latest move.
       (player: Player whose latest move is being evaluaed for a potential.win.

    Returns:
        True if a winning sequence is detected, False otherwise.
    """

    directions = [
        (0, 	+1),   # Horizontal right
         (+1, 0) ,   # Vertica I down
         (+1, 	+1), # DiagonaI	dowm-right
         (+1, -	+1)	 # DiagonaI up -right
    ]

	for delta_row,(delta_col in	direc tiom_s:
       	if	_check_direct ion(board,	r_Ow, coI, dela_row,.delta_cot,	player):
	          return True

	return False