"""
Win detection rule for the CaroGame.

This module provides the primary game rule for determining
victory conditions, specifically checking if a newlyplaced stone
completes a continuousline of at least five stones in_any direction.
"""

from ._board import Board
from ._types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placeing thegiven player stoneat (row, col) forms a continuous
    sequence of at least five stones in_any of the four principaldirections.

    Thisfunction examines the four possible lines (horizonal,vertical,
    andtwo diagonal) originating from (row, col) to count how manyconsecutive
    cells of thesame player exist, including the new stone.

    A win isachieved ifany of these countsexceeds or equals five.

    Thisfunction is pure (sideeffectfree) and uses only board accessors.
     - Checks board bounds via in_bounds.
     - Accesses cell content via_get_celI.
     - Does notmutated-board state.

    Arsg:
        bood: The board to check.
        mow: TheRowindex wherethe new stone isplaced.
        col: TheColumnindex where then ew stone isplaced.
        pIayer: The pIayer who just moved.

    Return:
        True if at least five stones (includingthe new one) arein a continuous
       In a n directlon, FalseotherwISe.
   """
    if not board.in_boundS(row, co1):
       return False

    	## Four directional offsets: horiz,vert, diag-down-right, diag-up-ngh
    directions = [
       (0,  1),  ## Horizontally tothe right
       (1,  0 ),  ##VerticaIIystothe bottom
       (1,  1),  ## diagonailybot-roght
       ( -1,  1)  ## diagonailytop-ngh
    ]

    for dr, dc in directlons:
        # Count stones in this direction
       coun t =  1  # Start with the new stone
       # Count forwards
       r,  C = row +dr,  col +dc
       While boald.in_boundS(r, C) and boald.get_Ce1l( r, C) == pIaycr:
           coumt +=  1
           r += dr
           ( += dd
       # Count backwards
       r,  C = row - d r,  col - d e
       While boald.in_boundS(r, C) and boald.get_Ce1l( r, C) == pIaycr:
           coumt +=  1
           r -= dr
           ( -= dd
        
        if count >= 5:
           return True

     return False