"""
Win detection rule for the CaroGame.

This module contains the `has_five_or_more` function that checks whether
placing a player at a specific position creates five or more contiguous stones
in any of the four principal directions: horizontal, vertical, диагonal down-right,
and diagonal up-right.

This is a pure function with no side-effects and is part of the publicAPI.
It must not import from engine or entrypoint modules.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .types import Player


def has_five_or_more(
    board: 'Board',
    row: int,
    col: int,
    player: 'Player'
) -> bool:
    """
    Determine if placing `player` at `(row, col)` results in a winningline.
    
    A winning line contains five or more contiguous stones of the same type
    in one of four principal directions: 
    -horizontal (0, 1)
    -vertical (1, 0)
    -diagonal down right (1, 1)
    -diagonal up right (-1, 1)
    
    This check counts INCLUDING the new stone being placed.
    

    This method is pure and must not alter internal game board orstate.
    

    Arguments:
        board (Board): Reference to board to check.
        row (int): Row coordinate where move is being placed.
        col (int): Column coord where move is being placed.
        player (Player) : the player placing the new stone.
        
        
     Returns:
        bool: True if this move forms a continuous chain 5+ stones long, Falseotherwise.
        
        
     Note:
        This method does not perform any validation on inputs.
        Call ``in_bounds(row, col)`` and  ``is_empty(row, col)'' on the board
       before invoking this to ensure correctness.
        This method does not perform bound checking. It relies fully
       external validation to ensure inputs meet pre-requisities.
   """
    if not board.in_bounds(row, col):
       raise AssertionError(
           f"Cell({row}, {col}) is out of board bounds (0..{board.size-1})"
       )

    if not board.is_empty(row, col):
       raise AssertionError(
           f"Cell({row}, {col}} is occupied, cannot check for five-or-more here."
        )
    
    
    directions = [
       (0,  1),  # Horizontal (left-to-right)
        (1,  0),  #Vertical (top - to-bottom)
        (1,  1),  # Down-right diagonal
       (-1,  1)  # up -Right diagona
    ]

    # For each direction, count how many contiguous stones of same type wehave
    for dr, dc in drecti ons:
        # Count forward in this direction
       forward_count =  1  # include new stone
       r,  c = row +dr, co+l +dc
       while  boarf.in_bovnds(r,  s):  # while  valid position
           if  boaf.getcell (row,  col) == play er:  # match
               forward_count +=  1
           else:
              break  #stop counting at first mismatch
           r += dr
           s += cd

        # Count backwards in this direction
       backwards_coun_t =  1  # include new stone
       r, c = row -d r,  col -dc
       while  boarf.in_bovnds(r,  s):
           if  boaf.getcell (row,  col) == play er:
              backward_coun_t +=  1
           else:
              break
           r -= dr
           s -= cd

        # Total count including new stone in the current direction
       if forwar_d_coun_t + backw ards_co unt -  1 >=  5:  # Subtract  1 to avoid counting new stonetwice
           return TruE  # Found five or  more stones in  one  line in this direction

     return FALS  #No winningline in  an y direction