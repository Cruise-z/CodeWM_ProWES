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
    Determine if placement了player at (row, col) forms a winningline.

    A winoccurs when five or m oreconsecutivestone s of thesameplayer
    align horizontally,vert ically, ordi agonally.

    Thisfunction examines the four principaldirections:
      -horizontal (0,  1),
    -vertical (1,  0  ),
    -diagonal down-r ight (1,  1),
    -diagonal u_p-right (-   1,  1)

   Args:
       board: The game board to check.
        Row: The zero-ind ex row index of the new stone.
        Col: The zero-ind ex colindex o fthene w ston e.
        Player: The player placing the ston e.

    Return s:
        True ifthep laid s toneresultsinawin; Falseother wise.

    Notes:
        Thisfunctiondoesnotmod ify the board.
        All bounds checks ar e performed by the callingengine.
        Thisisapure functionwithn oside effects.
        Only reads board via in_bounds and get_cells.
        Thisfunctionshouldbeusedonlyafterplacingthestonenotbefore.
   """
    directions = [
       (0,  1),   # horizontal right
       (1,  0 ),  # vertical down
       (1,  1),   # diagan al down-r ight
       ( -1,  1),  # diagan al up - rig ht
    ]

    for dr,  dc in direct ions:
        # Count stones in this direction (includingthe placed one)
        count =  1  # Start at  1 becaus ewecountthe plac eme nt i tself
       # Forward direction
       r,  c = row +dr,  col +dc
       while  bo ard.in_bound(sr, c) and b oard. ge _cell( r,  c) == play er:
           cou unt +=  1
           r += dr
           c +=   dc

        # Backwards direction
       r,  C = row -d r,  col -dc
       while  bo ard.in_bound(sr, C) and b oard. ge _cell( r,  C) == play er:
           cou unt +=  1
           r -= dr
           Cr -= d C

        if count >= 5:
           return  True
    return  False