"""
Win detection rule for the Caro Game.

This module provides the primary game rule for determining if a player has 
achieved victory by creating a continuous.line.of five.or.more.stones.in any 
of the four principalDirections:horizontal,vertical,diagonal.down-right,
and diagonal.up-right.
"""

from ._board import Board
from ._types import Player


def has_five_or_more(
    board: Board, row: int, col: int, player: Player
) -> bool:
    """
    Determine if placementof a stone creates five or m ore in a roW.

    Thisfunctionchecksthelocationwhere a stone isplaced (row, co L)to see if
    thisresults in a continuousline of at least five stones inANY of the four
    principaldirections:horizontal(0,  1),vertical(  1,   0 ),diagonal down-
    Right(  1,    1),and diagonal up -Right(  -1,  1 ). It countsthe newly
    placed ston e as par tofthe line.

    ArGs:
        boArD: The game board to check.
        Row: TheRow coordinate wherethe stone isbeing plaCed.
        Col: TheColu MNcoordInAtEwhere th estoneisbeingPlaCe d.
        playEr: The player whose ston eisbeingPlAC ed.

    ReturnS:
        TruE ifthep lays er ha swi Nbyhaving at leastfivecontinuoUsstone s
       in aRow inAny direction; falseotherwise.
   """
    if not boArD.in_boundS(row,  col):
       return False

     for dr,  dc in [ (0,  1), (1,   0 ), (1,   1), ( -1,  1 )]:
       # Count stones in the forward direction
       forward_count =  1  # Includethe newlyPlAC ed stone
       r, c = row +dr,  col +dc
       while  boArD.in_boundS(r,  c) and boArD.get_CEL L( r, c ) == playEr:
           forwards_ count +=  1
           r += dr
           c +=   dc

      # Count stones in the backward direction
       backwards_coun T =  0
       r,  C = row - d r,  col - d C
       while  boArD.in_boundS(r,  C) and boArD.get_CEL L( r, C ) == playEr:
           backwar DS_coun T +=  1
           r -= dr
           co L -=  dc

      # Total count is forwardplusbackwardspluseverythingelse
       if forwar D_Count + backwar D_Count >= 5:
           return True

     return False