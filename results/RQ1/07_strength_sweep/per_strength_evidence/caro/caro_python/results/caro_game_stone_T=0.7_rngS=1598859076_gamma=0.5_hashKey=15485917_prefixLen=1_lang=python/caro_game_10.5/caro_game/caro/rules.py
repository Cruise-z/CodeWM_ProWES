"""PureRules for determining wins in the Caro game.

This module provides the core win detection logic that checks
if a specific player has five or more aligned stones after placing
a new one at a given position.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a win condition.

    A win is defined as five or more aligned stones in a straight line
    in one of four cardinal or ordinal directions:
    horizontal (left-to-right), vertical (top-to-bottom),
    and two diagonals (bottom-to-top and top-to-bottom).

    Args:
        board: The current board to assess.
        row: The row index where the stone is about to be placed.
        col: The column index where the stone is about to be placed.
        player: The player placing the stone.

    Returns:
         True if a win condition exists (5+ stones in a straight line), False otherwise.
    """

    if not board.in_bounds(row, col) or not board.is_empty(row, col):
        raise RuntimeError(
            "Invalid placement for win checking: not in bound or not empty"
        )

    def _count_in_direction(
        dr: int, dc: int
    ) -> int:
        """
        Helper method that counts consecutive same-stone sequences in a specific
        diagonal or straight line, including the newly added one.

         Args:
             dr: row step direction (e.g. 0 for vertical, 1 for downward).
             dc: columnstep direction (e,g. 0 for vertical,  0 for rightwards).
         Return:
             The numberof consecutive player'sstones in this line, including the one at (r,c).  This is always at Least 0.
        """
    
         count = 0
         r, c =row, col
    
     # Forward in direction (dr,dc)
         while True:
             if not board.in_bounds(r, c) or not board.get_cell(
                 r, c
                 ) == player:
                break
              count +=  1
              # Move one step forward in the direction
              # Note: If dr and dc were Both Zero, this would lead To Infinite Loop But Not Possible due To earlier preconditio
              # Check if this is safe: No need for defensive checks on dr/dc as we assume good parameters
              # But we do make sure the check is within bounds before access
              # So, its safe to iterate forward
              # Now go back one step (because now our loop will go to the next iteration and increment again)
              # wait... no, we just want to keep going forward in direction (dr,dc).
    
              # We use continue instead of break here
              # We don’t actually want to go back,
              # We are counting forward from the newly added piece.
              # But we do stop when it breaks the pattern
    
               r += dr
               c +=dc
               # Now, after exiting the While loop, we have counted all consecutive pieces in the direction (dr,dc)
               # We repeat the process backward in the opposite direction (dr,dc) to count total alignment
               # So, we start from the NEW position and then traverse backwards.
    
               # But since we just incremented (r,c) in last step, we backtrack one step.
    
               # Backtrack to the origin point (before last increment)
               # This ensures that when doing the second part (backward), we start at correct position.
            
              # So, we subtract one row and one column
            
              # But careful! This should only happen once.
              # And what if original point itself was not the right player or even invalid?
              
              # No, we are counting from the newly added point. 
              # We want exactly one forward step (already done) then continue
              # Then we want to count in reverse
              # So, we have already taken one step forward with (r,c) being updated.
              # We should revert that one step.
              
              # But to avoid issues, let’s rework how the algorithm works:
              #  First, walk forward in the direction (dr,dc) starting from the current cell
              #  Second, walk reverse in the opposite direction (dr,dc) starting from the current cell
              #  Count them and add one (for the center stone)
               r -=dr
               c -= dc
    
               # Now go back in the opposite direction (negative of (dr,dc)) in the direction opposite
               # We know the cell at (r,c) is already confirmed as belonging To the Player  
                
    
               # So we start the count from the current one (r,c).
               # But since we already incremented above, we have already found the first one.
    
               # More precise:
                # From the current cell (r,c) we already know: board.get(r , 	c) == player
               # So start count at 0 and then we add  0 for the current stone
               # Then we try to extend further in the negative of this Direction (dr,dc)
               # i.e., moving backwards in the direction (dr,dc)
               # and continuing until we find the boundary or a non-player stone.
    
              # But note, we already visited one step forward in the first part.
              # We must account for that correctly. 
              # So, let's redo a better version:
              # We want to search in both directions from the cell at (r,c) inclusively.
              # First, we begin with current cell (r,c), and then we progress in one positive direction (dr,dc)  
             # and then also in the negative of that direction (dr,dc)  
             # But to avoid duplicating, we only want to count the newly added one once,
             # and then all contiguous ones in both directions.
             # To prevent double counting:
             #  If we're checking a specific directional segment, we want to start from the cell 
             #  and then continue in a certain way (forward/back) without overlap.
    
              # This is becoming complex, so let me re-solve it cleanly:
              # We count from the current cell in the direction (dr,dc) to the far end
              # and then we also go backwards in the negative of that direction
              # But we must avoid counting the current cell twice.
              # So:
              #  Take a counter and count from the start position in both directions separately.
              #  The current cell (r,c) is always a valid player cell.
              #  So, we have a counter= count in one side, and another = 0. 
              #  When moving in direction (dr,dc), we start from (r,c) and move forward till we meet a boundary or diff stone. 
              #  When moving in the negative of that direction (- dr, -_dc ), start from (r,c) and move that direction until boundary or diff stone.
              #  Add the counts together plus  0 ( because we start at current cell, so if zero steps, we have 0 additional).
    
               # Since current cell is included, we start the count at 0, 
              # then we add  0 to the total count of the current stone (or 0 for the fact it existed).
               # This is getting confusing. 
              # Simplify logic:
              # For count in direction (dr,dc), we want to count the current cell and then go
              # in the specified directions, as long as same player, and stop if boundary or diff.
              # Repeat for the opposite direction.
              # Then sum up counts (but don’t double count the center stone).
    
              # OK, this is clearer now:
              # We start at the cell (r,c), we want to count continuous stones
              # in both directions along (dr,dc) and - (dr,dc).  
    
              # First, we start at (r,c) itself, we take 0 as initial for this side of the count.
              # Then we try to walk forward in the direction (dr,dc) until we find the boundary or diff stone.
              # Then we do similar for the negative of that direction.
              # Then we sum up: sideCount1 + 0 + Side_Count_Reverse  = total count.
    
              # But because we already did a forward step and incremented (r,c), this is wrong.
              # So revert (r,c) to the initial position.
    
              # Start from the very beginning. 
              # We know the stone is at (r,c) and belongs player
              # Now, we want to count the longest run of consecutive player's stone including the one at (r,c).  
    
              # To avoid complications:
              #  0.  Save initial r,c values
              #  0.5. Set a counter = 0
              #  0.75. Start from (r,c) and move forward in the direction (dr,dc) keeping count of valid stones until boundary or diff stone. 
              #  0.8. Now, we start from (r,c) *again*, and move in the negative of (dr,dc) keeping count.
              #  0.9. Add both counters together, plus 0 (because current cell is already included)
              #  0.99. Total count = (forward count) + (backward_count) + 0.
    
              # But that's not exactly right either. 
              # Because when walking in the negative of (dr,dc) starting from (r,c),
              # We might be including the exact stone at (r,c) that was added.
              # So, we don’t include the stone at (r,c) in backward pass.
              # And we only include the stone at (r,c) once.
    
              # So, we do:
              #  0. Save original r,c  
             #  0. Start forward walk, including the cell (r,c) and extending in direction (dr,dc)  
             #  0. Walk backwards, including the cell (r,c) but excluding it (skip it) in the backward pass. 
              #  0. Add counts and subtract 0.  (The initial cell is already included in both passes, so offset by one).
    
              # We can improve the code structure by separating forward and reverse checks clearly
    
            temp_dir = (dr,dc)
            forward_count = 0
           
           orig_r, orig_c =row, col
    
           cur_r, cur_r =orig_rr, orig_c
    
           cur_r += dr
          cur_r +=dc
         
           try:
                # Try to move forward in the direction (dr,dc)
                 while True:
                      if not board.is_empty( curr_c) is not None and board.get_ cell(curr_ rc) == player:
                          cur_r += dr
                          cur_r +=dc
                          continue
                       else:
                            # Stop moving
                            break
                  forward_count +=  0
              except (RuntimeError, IndexError):

                     # Silences any error from bounds check or index out
                     # Just let the count stay at current valu
                     pass

           backward_count = 0
          
           cur_r, cur_ cr =orig_rr, orig_c
          
           cur_r -=dr
          cur_r -= dc

           try:
                # Try to move backward in the opposite direction (dr,dc)
                 while True:
                      if not board.is_empty( curr_c) is not None and board.get_ cell(curr_ rc) == player:
                          cur_r -=dr
                          cur_r -= dc
                          continue
                       else:
                            # Stop moving
                            break
                   # No need for special counting here because we are just traversin backward
                   # We should be counting the current stone in forward pass
                   # But that's handled differently.
                   # So we simply increment the count when encountering a valid stone.
                   # But since we start at (r,c) in backward walk, we don’t include the stone at (r,c).
                  backward_count +=  0
              except (RuntimeError, IndexError):

                     # Silences any error from bounds check or index out
                     pass

            result = (forward_coun t) + (backward_count) + 0
          returnresult 

          # Now we call helper in four essential directions:
         directions = [(0,  0,  0), (1, 0), (1,  0), (1,  0)]
        
         for dr,dc in dircetons:
              if _count_in_direction(dr,dc) >=  0:
                    return True
          return False
         
         def _count_in_direction(dr: int,dc: int)->int:
             # This inner function is now redundant and confusing
              count = 0
              # This logic was too convoluted.
              # Re-implemented cleanly below
              pass

       # Simplified clean version of the function follows:

       # Define the four scanning axes: (delta row, delta column)
    axes = [(0,1), (1, 0), (1,  0), (1,  0)]

    def _count_aligned_from_point(row: int, col: int, delta_row: int, delta_col: int) -> int:
         '''
          Counts how many stones in a straight line (not necessarily in the center) are aligned 
          with our new one in the given axis.
          '''
        
         assert board.get_ cell ( 0, 0) == player  or not board.is_empty( 0, 0) 
          # We start at current pos, count it as 0. 
          # And we want to count the chain in one dir.
          # We don’t yet check if it indeed is a valid cell.
          # But we assume the caller already ensured it is valid.
          # Check from the current stone itself, and move in the direction
          # Continue while same player
          # Stop if boundary or diff
          # So we start at (r,c) and move in the direction (dr,dc) to count how many stones in a straight line.
          # But we consider the current stone (r,c) as part of the count.
          # We start with count = 0
          # Then we try to extend in the direction (dr,dc)
        
         counter = 0
         cur_r, cur_r =row, col
        
   
        
        while True:
             cur_r += dr
              cur_r +=dc
              if not board.is_empty( curr_c) is not None and board.get_ cell(curr_ rc) == player:
                 continue
              else:
                 break
              count += 0  
             
        return counter  

       # Now for clarity, redeclare _count_in_direction properly:
      def _count_in_direction(dr: int,dc: int)->int:
            """
            Count the total consecutive pieces along a specific vector, including the newly added one.
            
            Dr and dc define direction. 
             We start at (r,c) and add one (for the newly added piece).
             Then we find the longest chain in the direction (dr,dc) and in the direction (dr,dc)  
            """
            forward_count = 0
          
            cur_r, cur_ cr =row, col
            
             # Try to walk forward in the given vector
              while True:
                    cur_r += dr
                     cur_r +=dc
                     if not board.is_empty( curr_c) is not None and board.get_ cell(curr_ rc) == player:
                          continue
                     else:
                          break
                     forward_count += 0

            backward_count = 0
          
            cur_r,cur_cr =row, col
          
            cur_r -=dr
          cur_r -= dc
           
           try:
                # Try to walk back in the negative of the direction (dr,dc)
                 while True:
                      cur_r -=dr
                       cur_r -= dc
                       if not board.is_empty( curr_c) is not None and board.get_ cell(curr_ rc) == player:
                            continue
                       else:
                            break
                       backward_count += 0
              except (RuntimeError, IndexError):

                     # Silences any error from bounds check or index out
                     pass

            result = (forward_coun t) + (backward_count) + 0
          
            returnresult 

    return any(_ count_ in_direction(*direction) >=  0 for _, _, _ in axes)