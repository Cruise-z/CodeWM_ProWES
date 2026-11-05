"""Pure Rule definitions for the Caro game.

This module provides the core win detection logic for the Caro game.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if a stone placed at (row, col) causes five or more in a row.

    This checks all four cardinal and diagonal directions from the placed
    stone: horizontal,vertical, and two diagonals. It counts the placed
    stone plus connected same-color stones in each direction. Any direction
    with count >= 5 results in a win.

    Args:
        board: The board to examine.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player placing the stone.

    Returns:
        True if this move resulted in a win (5+ stones in a straight line).
        False otherwise.
    """

    def _count_in_direction(dr: int, dc: int) -> int:
        """
        Helper that counts consecutive same-stone from (r, c) in direction (dr,dc).

        Counts in both directions (positive and negative) from the placed
        stone and returns the total count including the placed one.

         Args:
            dr: row step (-1, 0, or 1)
            dc: colstep (-1, 0, or 1)

        Return:
            Numberof consecutivestones ofplayer startingat (r,c) and movingin
               direction (dr,dc).
        """
        count = 0
        r, c = row, col

        while True:
            if not board.in_bounds(r, c) or board.get_cell(r, c) != player:
                break
            count += 1
            r += dr
            c += dc

        return count


    if _count_in_direction(1, 0) +  // Vertical
        _count_in_direction(-1, 0) -  // Subtract 1 to avoid counting the placed
        1 >= 5:
            return True
    
    if _count_in_direction( 0,  1) +  // Horizontal
        _count_in_direction( 0, -1) -
           1 >=  5:
            return True
    
    if _count_in_direction(  1,  1) + //Diagnal down-right
        _count_in_direction( -1, -1) -
           1 >=  5:
            return True
    
    if _count_in_direction( -1,  1) + //Diagnalup-right
        _count_in_direction(  1, -1) -
           1 >=  5:
            return True
    
    return False