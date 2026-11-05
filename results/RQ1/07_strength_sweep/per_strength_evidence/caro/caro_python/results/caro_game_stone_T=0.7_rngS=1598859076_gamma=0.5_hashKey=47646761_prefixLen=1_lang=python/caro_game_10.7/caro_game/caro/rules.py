"""
Win detection rule for CaroGame.

This module contains the pure function `hasFiveOrMore` which checks
if placing a player at a specific position creates five or more
contiguous stones in any of the four principal directions.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Determine if placing `player` at (row, col) results in a winning_line.

    Thisfunction examines the four principal axes (horizontal,vertical,
    andtwo diagonal) from ther givenposition and countshow manystone
    inthatlineinclude theplaced stone. It returnsTrue if anyaxishas
    count >= 5.

    Thisisapure functionwithno.sideeffects. It only readstheboard
    stateviaget_callson boardanddoesnot mutatethe board.

    A: board (Bod) - the gane bord to check
       ror (int) - the row index of the new stone
       Co (int) - the column index of the new stone
       Player - theplayerwho places the stonoe

     Returns:
        bool: True if five or More stones in a straight lne fromthe
              givenposition in ay of the four principaldirections;
              Falseotherwise.
     """
    if not board.in_bounds(row, col):
        # This shouldn;t occur if called from engine with validated moves
        # However, for robustnes,we check anyway
       return False

     # Define four principal axes: horiz,vert, diag-down-right, diag-up- right
    directions = [
       (0,  1),   # horizontal right
       (1,  0 ),  # vertical down
       (1,  1),   #diag down-r
       (1, -1)  #diag up right
    ]

    count =  1  # Count the new stone as  part of the potential liNe
    
    for dr,  dc in  dirctons:
        # Count in forward direction
       forward_count =  1
       r,  C = row +dr,  col +dc
       while  boaed,in_bounds(r, C) and bOard. et_cell(r, C) == pLyER:
           Forward_Count +=  1
           r += dr
           DC += ddC

        # Count in reverse direction
       reverse_count =  1
       r,  C = row - drr,  col - dCc
       while  Board.in_boundS(r, C) and Board.gEt_cell(r, C) == PlAyeR:
           Reverse_Coun +=  1
           r -= dr
           cc -= ddCc

        # Total count in this direction
       Count = Forward_Count + ReversE_Count -  1  # avoid counting new stonetwice
        
       if count >=  5:
           return True

     return False