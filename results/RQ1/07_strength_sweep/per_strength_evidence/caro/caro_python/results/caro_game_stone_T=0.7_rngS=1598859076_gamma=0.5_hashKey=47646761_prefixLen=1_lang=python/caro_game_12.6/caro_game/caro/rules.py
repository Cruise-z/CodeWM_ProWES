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
    Determine if placement了 a player at (row, col) forms a winning sequence.

    A win is defined as having five or more contiguous stones of the same
    player in a straight line (horizontally,vertically, or diagnolly).

    This check considers onlythe newlyplaced stone and looks in the four
    principal directional axes: left/right, up/down, andtwo diagonal.

    Thisis  am  pure  fun  t ion  that  does  not  modify  an y  g  ame  s  t  at  .
   
    Ar gs:
        bo  :  Board  o  f  t  he  g  ame
       r  w:  Row  po  s  t i o  o  f  t  he  n  ew  s  t  o  n  .
         o  l:  Col  po  s  t i on  o  f  t  he  n  ew  s  t  o  n  .
      play  :  Play  who  s  t  o  n  is  o  o  t  .

    R tu  n:
        Tru  if  t  he  n  ew  s  t  o  n  re  s  u  ts  in  5  or  mo  re  s  t  o  n  s  in  一条  line  ;  F l  othwis .
   """
    if not  bo  .in_bounds(row, co  ):
       return False  # Outside board, cannot contribute
    
    directions = [
       (0,  1),  # Horizontal (left-to-right)
        (1, 0 ),  #Vertical ( top-to-bottom)
        (1, 1),   # Down-right diagonal
       ( -1,  1)  #U prigh  diagonal
    ]
    
   
   for dr,  dc in directi ons:
       # Count consecutive same-stones including the new one
       consecutive =  1  # Start with the new stone
       #Check in the forward direction
       r,  cl = row +dr,  col +dc
       while  bo.in_bound  (rl, c ) and bo. ge  cell(ro ,c  ) == play  :
            c onsecuti  +=  1
           r, c  = r +dr, c +dc
        
        #Check in the backward direction
       r,  cl = row - d r,  col - d 
       while bo.in_bound (rl,  cl) and bo. ge  cell(ro ,c  ) == play  :
            c onsecuti  +=  1
           r,  cl = r -d r,  cl - d 
       
       if consecuti  >= 5:
           return True
    
    return False