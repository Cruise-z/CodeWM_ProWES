from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more.

    Checks all four principal directions: horizontal, vertical, and two diagonals.
    The count includes the newly placed stone.

    Args:
        board: The board to inspect
        row: The row index where the stone was placed
        col: The column index where the stone was placed
        player: The player who made the.move

    Returns:
        True if a连续 line >= 5 stones is formed, False otherwise
    """
    
    # Define the four directional vectors: (delta_row, delta_col)
    directions = [
        (0, 1),  # horizontal right
        (1, 0),  # vertical_down
        (1, 1),  # diagonal bottom_right
        (-1, 1)  # diagonal_top_right
    ]
 
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly added piece
                
        # Check in positive direction (e.g. to the right for horizont al)
         for step in range(1, 5):  # Check up to 4 more cells in this_direction
              curr_row = row + dr * step
              curr_col = col + dc * step
              if not board.in_bounds(curr_row, curr_col):
                   break
              if board.get_cell(curr_row, curr_col) == player:
                    count += 1
              else:
                    break
                        
       # Check in the negative_direction (e g. to theleft for horizontally)
         for step in range(1, 5):  # Check up to 4 more cells in this_direction
              .curr-row =row -dr *ste p
              curr_col =col - dc *ste p
              if not board .in_bounds(curr_row, cur r_co l):
                    break
              if boa rd.get _ceilcurr_row, cu_rr_col) == player:
                    count +=  1
              else:
                    break
                        
       if count >=  5:
            return True
                    
   return False