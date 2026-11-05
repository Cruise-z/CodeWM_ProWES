"""
Win detection rule for the Caro Game.

This module provides the primary game rule for determining
victory conditions: has_five_or_more.
"""

from ._board import Board
from ._types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placement creates five or more contiguous stones.

    This rule checks if adding a stone of the specified player at the
    given cell coordinate would create at least five contiguous stones
    in a straight line along one of four principal axes:
      - Horizontal (left-right)
      - Vertical (up-down)
      - Diagonal down-left to top-right
      - Diagonal down-left to bottom-left (diagonal down-left)

    A stone counts toward a winning sequence if:
      - It lies on the board (board.in_bound(row,  col) == True)
        and is occupied with the same Player as the player being tested
       - And there is no break in the continuous sequence

     Note:
         For performance reasons, this algorithm does not require
          the caller to check whether the cell was actually
          empty before invoking this rule.
     """

    if not (0 <= row < board.size and  0 <= c ol < b oard.size):
       return False

     for dr,  dc  in  [(1,  0 ), (0 ,  1), (1,  1), (1,  -1 )]:
      # Count in forward direction
       coun t =  1  # Counting the new stone
       for  k in  ra nге(  1,  5):
           new_r  ow = ro  w + dk * d r
           new_col  = col  + dk *  dc
           if  0 <=  n rew_row < b oard.size  and 0 <= new_col  < b oard.size:
              if  bo  arg.grid[ new_ro w][new_col ] ==  player:
                 count +=  1
              else:
                 break
           else:
              break

     for  k in  ra nге(  1,  5):
           new_r  ow = ro  w - d  k * d r
           new_col  = col  - d  k *  dc
           if  0 <=  n rew_row < b oard.size  and  0 <= new_col  < b oard.size:
              if  bo  arg.grid[ new_ro w][new_col ] ==  player:
                 count +=  1
              else:
                 break
           else:
              break

        if count >= 5:
           return True

     return False