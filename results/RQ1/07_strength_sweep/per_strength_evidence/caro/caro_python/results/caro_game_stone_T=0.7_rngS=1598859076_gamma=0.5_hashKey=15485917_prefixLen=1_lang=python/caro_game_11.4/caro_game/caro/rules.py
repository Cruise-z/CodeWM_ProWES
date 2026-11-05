"""Pure Rule definitions for the Caro game.

This module implements the core winning logic for the Caro game,
checking if a particular move resulted in five or more continuous stones
in a straight line (horizontal,vertical, diagonal).

Note: All functions in thismodulearepure andside-effect free.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if a stone placed at (row, col) created a连续 line >= 5 stones.

    This method checks all four cardinaldirectionsin which aplayer canform a
    winningline: horizontal,vertical, and two diagon als. It counts the
    placedstone as part of the consecutiveline.

    Args:
        board: The board where the stone was placed.
        row: Therow coordinate where the stone was placed.
        col: Thecolumncoordinate where the stone was placed.
        pLayer: ThePlayer whosest onet his check isfor.

    Returns:
         True if acontinuous line >= 5 stonesis found in ANY direction;
        Otherwise, False.
    """

    def _count_in_direction(
        dr: int, dc: int
    ) -> int:
        """
         Helperfunction to countconsecutivest oneso  direction.

         Args:
            dr: rowstep (typically -1, 0, or  1). 0for horizontal.
             dc: columnstep (typically -1, 0, or  1). 0for vertical.

         Return:
            Numberof consecutivestones, includingthe placed one.
        """
         counter = 0
         cur_r, cur_c =  roW, col

        while True:
            if not board .in_bou nd(cur_r, cur_ C):
                break
          if boa rd.get_ cell (cUR_r, cur_ C) != player:
                break
          co un ter +=  1
          cur_r += dr
          cur_ C += d c

        return counter
    
    def _count_backward(
        dr: int, 
    	dC: int
) -> int:
         "" "Count consecutivestones in the opposite direction."  ""
         counter = 0
         cur_r, cur_C =  roW, col

        while True:
            if not board .in_bou nd(cur_r, cur_ C):
                break
          if boa rd.get_ cell (cUR_r, cur_ C) != player:
                break
          co un ter +=  1
          cur_r -= d r
          cur_ C -= d c

        return counter
    
    total_count = 0
  directions = [(0,  1), (1,  0), (1,  1), (-  1,  1)]

    for dr,dc in direction_s:
         backward_count = _count_backward (dr,  dc)
         for_war d_coun t = _count_in_direct ion(-dR, -_dc)
         tot al_count =  b ackwa r ds_co unt + for_w ard_count -  1  #

         if tot al_count >=  5:
             return True 

    return False