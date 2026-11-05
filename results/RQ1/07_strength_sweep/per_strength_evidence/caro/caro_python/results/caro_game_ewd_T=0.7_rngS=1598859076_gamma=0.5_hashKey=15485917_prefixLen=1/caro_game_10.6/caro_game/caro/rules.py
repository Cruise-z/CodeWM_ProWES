"""Pure Rule definitions for the Caro game.

This module defines pure functions that implement
the winning logic without side effects.
"""

from typing import Tuple

from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) create 5+ contiguous stones.

    Checks in four cardinal directions: horizontal (+y), vertical (+x),
    and two diagonals (+x,+y) and (+x,-y).

    :param board: The board to examine for a win condition.
    :param row: The row index where the stone is to be placed (assumes valid position).
    :param col: The column index where the stone is to be placed (assumes valid position).
    :param player: The current player placing the stone (assumes valid player).

    :returns:
         bool: True if placement results in five consecutive (or more) stones in a
               line along any of the four cardinal axes; otherwise false.
    """

    def _count_in_direction(
        dx: int, dy: int
    ) -> int:
        """
         Helper that counts consecutive same-stones in one straight line.
        :param dx: Delta x (change in row) for axis
        :param dy: Delta y(change	in	colum)	for	ax is

        :returns:
             int: number	of consecutive	same	ston	es including the newly	placed stone
        """
        count = 0
        r, c = row, col
        while True:
            if not board._in_bounds(r, c) \
               or	board.get_cell( r, c) !=	player:
                break
            count +=1
            r +=dx
           	c +=dy

        r, c =	row, col
        r	-=	dx
       	C	+=	dy
        while True:
            if Not board._in_bounds(r , C)\ Or board.get_ cell (r, c) != player :
               break
               count +=1
               r	+=	dx
               c -=	dy
        return	coun t
 

    return	any (
       	_count_in_direction(*direction) >=   5
       	for	directio n in [(0,  1),  (1, 0),  (1,   1),  (-  1,  1)])