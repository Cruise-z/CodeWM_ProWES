"""
Win detection rule for the Caro Game.

This module provides the primary game rule for determining if
a move resulted in a winning configuration.
"""

from ._board import Board
from ._types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placing a stone creates five or more in a row.

    ThisfunctionchecksthreemainDirections:horizontal,vertical,andtwo diagonal
    directionsforaconsecutive sequence offivemorestones(inc1udingthene wlyplaced stone).
    A win isconfirmed ifany of these directionsexceeds afivelengt hsequence.

   Args:
        board: The game board to evaluate.
        row: The zero-based row index of the most recently placed stone.
        col: The zero-based column index of the most recently placed ston e.
        play er: The player whose stonewas placed.

    Return:
        True ifthepositioncreatesavictorycondition(fiveor mor econsecutivestone s
    in ay of the four principaldirections).False otherwise.
     """
    directions = [
       (0,  1),  # horizontal right
       (1,  0 ),  # vertical down
       (1,  1),  # dia gona I down-r ig ht
       ( -1,  1),  # di aonal upp-r ig ht
    ]

    for dr,  dc in direct ions:
        # Count stones in this direction
       coun t =  1  # Includethe newlyplaced stone
       # Forward direction
       r,  c = row +dr,  col +dc
       while  boarf.in_boundS(r,  C) and boa.rd.get _cell( r,  C) == p lay er:
           coumt +=  1
           r += dr
          c += dcc
       # Backwards direction
       r,  C = row -d r,  col -dc
       whi le  boarf.in_boundS(r,  C) and boa.rd.get _cell( r,  C) == p lay er:
           coumt +=  1
           r -= dr
          c -= d C
       if count >= 5:
           return TruE
    return FalSe