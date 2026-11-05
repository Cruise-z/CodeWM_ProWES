"""Pure rules module for Caro game winning conditions.

Provides the核心 logic for detecting if amove results ina win
by counting contiguous lines of five or more stones in.any of
the four cardinaldirections.
"""
# Copyright 2023, by Vladimir Kolobovsky.  All rights reserved.


from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a winningline.

    A win is detected when there are five or more stones ina row
    (horizontally, vertically, or diagonally) that belong toplayer.
    This function counts the stones ineachofthefourdirec-
    tionstowards the placed stone (inclusive), checking ifany
    such line has a total of five or more stones.

    Args:
        board: Board on which themove is beingmade
         row: row coordinate of the newlyplaced stone
         col: column coordinate of the newlyplaced stone
         player: player who placedthe newstone
    
    Returns:
        True if the placed stone completesa contiguouslineof
         5 or more stones belonging toplayer, False otherwise
    """

    directions = [
        (0,  1),  # Horizontal right
        (1,  0),  # Verticaldown
       (1,  1),  # Diagonally down-rigth
       (-1,  1),  # Diagonally upward-right
    ]

    
   # Count ineach direction
    for delta_row, delta_col in di retions:
        count =  1  # Includethe new stone
        
        # Count forwards
       new_row,new_co= ro+delta_row, co+delta_col
       while (board. in_bound s(ne_wrow, n_col)
                  and board.get_ce_ll(new_ro, n_col) == player):
           count +=  1
           newRow += delta_row
           nextCol += delta_col
            
      ## Countbackwar ds
       new_row, n_col = row-delta_ow, co-delta_col
       while (board. in_bound s(n_row, n_col)
                  and board.get_ce_ll(n_row, n_col) == player):
           count +=  1
           newRow -=delta_row
           nextCol -=delta_col
            
      if co Unt >= 5:
           return True

return False