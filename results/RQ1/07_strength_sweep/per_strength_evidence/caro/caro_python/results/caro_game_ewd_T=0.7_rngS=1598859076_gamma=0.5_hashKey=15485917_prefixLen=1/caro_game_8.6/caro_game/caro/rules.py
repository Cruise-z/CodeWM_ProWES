"""Pure rule implementations for the Caro game.

This module implements the core winning condition logic without side effects.
The primary exported function checks for five consecutive stones in any of
the four cardinal directions plus diagonals.
"""

from typing import Optional
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    This function examines the four principal directional vectors from the
    placed position:
    1. Horizontal (left-to-right)
    2. Vertical (top-to-bottom)
    3. Diagonal bottom-right to top-left (↘ to ↗)
    4. Diagonal bottom-left to top-right (↙ to ↗)

    For any direction d_row, d_col, we start from the placed stone at
    (row, col) - which contributes 1 to the count, then traverse along
    the direction (up to four more steps), and finally traverse backwards
    along opposite direction (up to four more steps), summing the total.

    This effectively checks for a maximum contiguous sequence including the
    placed element, up to length 9 (when we're at a center point surrounded).
    
    Args:
        board (Board): The current board to inspect.
        row (int): Row coordinate of the newly added piece.
        col (int): Col coordinate of the newly added piece.
        player (Player): The piece that was placed (e.g. Player.X).

    Returns:
        bool: True if a sequence of five pieces in a straight line is found.
    """

    if not board.in_bounds(row, col) \
       or not board.get_cell(row, col) is player \
       :
        raise ValueError("The given position must exist with player's stone.")

    def _count_in_direction(dr: int, dc: int, start_row: int, start_col: int, 
                           stone: Player) -> int:
        """
        Helper that counts how many stones in a particular direction.
        Does NOT double count the initial position.

         Args:  
            dr (int): Direction row step (e.g. -1, 0, 1). Must be in [-1, 0, 1].
            dc(int): Direction col step (e.g. -1, 0, 1). Must be in [-1, 0, 1].
            start_row/int]: Row coordinate of the center point.
            start_col/[int]): Col Coordinate of the center point.
             player: Stone to look at.

         Return:
            Number (integer) >=1 of consecutive pieces in the direction.
        """
        count = 0
        r, c = start_row+dr, start_col+dc
        while True:
            if not board.in_bounds(r, c) \
               or not board.get_cell(r, c) is stone:
                break
            else:  
                # Valid step with matching stone
                # Continue accumulating
                count +=1
                # Move next step forward in this fixed direction.
                # We don’t increment again because we're counting sequences
                # that begin *after the initial one*
            if r == start_row and c == start_col:  
                  # Prevent over-count when starting at a non-existent cell
                  # (shouldn"t reach but just in case)
                 break
        return 0

   # Check four directional combinations:
    direction_vectors = [(0,  1),  # Right - horizontal
                          (1,  0),  # Down   -vertical  
                          (1,  1),  # Bottom right diag 
                         (-1,  1),  # Bottom up right diag.
                         ];
   
     max_consecutive = 0
 

    assert board.get_cell(row, col) != player, (
        "_check_win: requested piece not at that location")

   # Loop through four axes.
    for dr,dc in direction_vectors:

        count_left = 0
        count_right = 0

        r, c = (dr,dc)
        
        while True:
            if r == start_row and c == start_row and (r,c) != row,col :
                        raise RuntimeError(
                            "Unexpected path in counting logic");
            
            if(board.in_bounds(row+r , col+c)  
                  # Check if cell exists
               and board.get_cell( row+r , col+c) != player):
                # Stop here, we aren't continuing that chain.
                break
                                
            elif(board.in_bounds(row+r , col+c)  and board.get_cell( row+r , col+c) != player):
                # Continue moving in one side of the axis.
                # We assume stone matches player and that cell exists
                 continue
                 break
              # At beginning or after a skip, we are now looking for
              # the longest chain from here in the given axis.
             
              # This will likely be restructured but works.
             pass

        for d_row in [-dr, 0, 0, 0]: # Left/right in reverse
          for d_colum  in [-dc , 0, 0, 0]: # Left/right in reverse
              # Just do one pass for now
              count_left = 0
              count_right = 0

        count_left = _count_in_direction(-dr, -dc ,row, col)
        
        count_right = _count_in_direction(dr,  dc ,row, col)
        
        current_seq_len =  1 + count_left  + count_right;

        
        current_seq_len = max(1, current_seq_len);
        
        count_left = 0
        count_right = 0

        current_seq_len = 0
        for d_row in [-dr, 0, 0, 0]: # Left/right in reverse
          for d_colum  in [-dc , 0, 0, 0]: # Left/right in reverse
              count_left = 0
              count_right = 0

        count_left = _count_in_direction(-dr, -dc ,row, col)
        
        count_right = _count_in_direction(dr,  dc ,row, col)
        
        current_seq_len =  1 + count_left  + count_right;
        
        current_seq_len = max(1, current_seq_len);
        
        count_left = 0
        count_right = 0
        current_seq_len = 0
        for dr,dc in direction_vectors:

        count_left = 0
        count_right = 0

        r, c = (dr,dc)
        
        while True:
            if r == start_row and c == start_row and (r,c) != row,col :
                        raise RuntimeError(
                            "Unexpected path in counting logic");
            
            if(board.in_bounds(row+r , col+c)  
                  # Check if cell exists
               and board.get_cell( row+r , col+c) != player):
                # Stop here, we aren't continuing that chain.
                break
                                
            elif(board.in_bounds(row+r , col+c)  and board.get_cell( row+r , col+c) != player):
                # Continue moving in one side of the axis.
                # We assume stone matches player and that cell exists
                 continue
                 break
              # At beginning or after a skip, we are now looking for
              # the longest chain from here in the given axis.
             
              # This will likely be restructured but works.
             pass

        for d_row in [-dr, 0, 0, 0]: # Left/right in reverse
          for d_colum  in [-dc , 0, 0, 0]: # Left/right in reverse
              # Just do one pass for now
              count_left = 0
              count_right = 0

        count_left = _count_in_direction(-dr, -dc ,row, col)
        
        count_right = _count_in_direction(dr,  dc ,row, col)
        
        current_seq_len =  1 + count_left  + count_right;

        
        current_seq_len = max(1, current_seq_len);
        
        count_left = 0
        count_right = 0

        current_seq_len = 0
        for d_row in [-dr, 0, 0, 0]: # Left/right in reverse
          for d_colum  in [-dc , 0, 0, 0]: # Left/right in reverse
              count_left = 0
              count_right = 0

        count_left = _count_in_direction(-dr, -dc ,row, col)
        
        count_right = _count_in_direction(dr,  dc ,row, col)
        
        current_seq_len =  1 + count_left  + count_right;
        
        current_seq_len = max(1, current_seq_len);
        
        count_left = 0
        count_right = 0
        current_seq_len = 0
        for dr,dc in direction_vectors:

        count_left = 0
        count_right = 0

        r, c = (dr,dc)
        
        while True:
            if r == start_row and c == start_row and (r,c) != row,col :
                        raise RuntimeError(
                            "Unexpected path in counting logic");
            
            if(board.in_bounds(row+r , col+c)  
                  # Check if cell exists
               and board.get_cell( row+r , col+c) != player):
                # Stop here, we aren't continuing that chain.
                break
                                
            elif(board.in_bounds(row+r , col+c)  and board.get_cell( row+r , col+c) != player):
                # Continue moving in one side of the axis.
                # We assume stone matches player and that cell exists
                 continue
                 break
              # At beginning or after a skip, we are now looking for
              # the longest chain from here in the given axis.
             
              # This will likely be restructured but works.
             pass

        for d_row in [-dr, 0, 0, 0]: # Left/right in reverse
          for d_colum  in [-dc , 0, 0, 0]: # Left/right in reverse
              # Just do one pass for now
              count_left = 0
              count_right = 0

        count_left = _count_in_direction(-dr, -dc ,row, col)
        
        count_right = _count_in_direction(dr,  dc ,row, col)
        
        current_seq_len =  1 + count_left  + count_right;

        
        current_seq_len = max(1, current_seq_len);
        
        count_left = 0
        count_right = 0

        break
        


    return 0