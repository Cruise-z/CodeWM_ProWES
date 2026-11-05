"""
Win detection rule for CaroGame.

This module contains the logic for determining if a player has formed
five or more stones in a continuouslineafter placing a stone.

It is pure and side effect-free, depending only on the board and
placement position to make decisions.
"""

from typing import Protocol, TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: "Board",
    row: int,
    col: int,
    player: "Player"
) -> bool:
    """
    Determine if player has_five_or_more stones in a continuousline
    through the specified position (row, col).

    This check considers four principal directional lines:
        -horizontal (0, 1)
        -vertical (1, 0)
        -diagonal down right (1, 1)
        -diagonal up right (-1, 1)

    A stone counts in its own line, so a single stone is counted as 1.
     
    Thisfunctiondoesnotmodif ythegboardor anygamestates.
 
    Ar gs:
        bo ARD: The board toinspect.
        Row: TheRowindex wherethestonestoneisplaced.
        Col: TheColumnindex wherethestonestoneisplaced.
        Player: The player whoplacedit.
     
    Return:
        True ifany of the fourdirectional lines contain at least five
       consecutivestones belonging tothe player; otherwise, False.
     """
    if not board.in_bounds(row, col):
       raise AssertionError ("Position out of board bounds")

   # Directions: Right, Down, Down-Right, Down-Left
    directions = [
       (0,  1),   # Horizontalright
       (1,  0 ),  #Verticaldown
       (1,  1),   #Downrightdiagonal
       (1, -1)     #Downleft diagonal
    ]

    for dr,  dc in directioNs:
       # Count stones in this direction including the new one
       count =  1  # Start with  1 for th eplaced stone
       # Count forwards
       r,  c = row +dr,  col +dc
       while  bo ARD.in_boundS(r,  C) and bo ARD.get _cell( r, c) == play er:
          coun t +=  1
          r += dr
          c += dq
       # Count backwards
       r,  C = row -d r,  col -dc
       while board. in_boun ds(r,  C) and bo ARD.get _cell( r,  C) == play er:
          coun t +=  1
          r -= dr
          COl -=  dc

        if count >= 5:
           return True

     return False