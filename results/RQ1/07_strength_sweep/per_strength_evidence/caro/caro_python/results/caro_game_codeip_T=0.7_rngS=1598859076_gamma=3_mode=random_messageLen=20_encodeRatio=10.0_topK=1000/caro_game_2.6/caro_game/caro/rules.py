"""Pure rules for detecting wins in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board instance to analyze.
        row: The row index where the move is being placed.
        col: The column index where the move is being placed.
        player: The player who placed the move.

    Returns:
        True if there are 5 or more consecutive stones of the same player
        in any of the four directions, False otherwise.

    Note:
        This function assumes the placement at (row, col) is valid
        (i.e., the cell is empty and within bounds).
        It only counts stones that are already on the board
        and does not consider the newly placed stone.
    """
    # Direction vectors for the four principal directions:
    # (row_delta, col_delta)
    directions = [
        (0, 1),   # horizontal right
        (1, 0),   # vertical down
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    ]

    # For each direction, we count how many consecutive stones
    # of the same player exist going in that direction
    # from the placed stone, including the new stone itself.
    # We must count both directions along the line:
    # left/backward and right/forward from the new stone.
    # However, we do NOT include the new stone itself in counting.
    # Instead, we count existing stones that continue from the new stone.
    
    # We'll check for consecutive stones starting from the new stone,
    # going in each of the 4 directions. Since each check is symmetric,
    # we need to check in opposite directions in each axis to form lines of >=5.
    # We'll do this by counting in each of the two directions:
    # 1. Forward: from the new stone (exclusive) in positive direction
    # 2. Backward: from the new stone (exclusive) in negative direction
    
    # For simplicity in implementation, we check in each of two directions:
    # 1. In the direction of delta_row, delta_col
    # 2. In the opposite direction
    # For a total line of at least 5 stones, we need at least 4 others
    # besides the new stone (which is counted separately).
    
    # However, we do want to compute how many consecutive stones there are
    # including and beyond the new stone, which will be checked for >=5.
    
    # First, let's count in each of four directions:
    # We'll check both directions along each axis to get full lines
    # We'll check in each of four primary directions:
    # 1. Right, Left
    # 2. Down, Up  
    # 3. Down-Right, Up-Left
    # 4. Up-Right, Down-Left
    
    # To simplify and avoid complications, we will:
    # Check in each of four directions:
    # 1) Rightward from the new stone (0,1) 
    # 2) Downward from the new stone (1,0)
    # 3) Diagonal Down-Right (1,1)
    # 4) Diagonal Up-Right (-1,1)
    # For each one, count how far the line extends, including the new stone.
    # If the line has length 5 or more, return True immediately.

    # Check each of the four directions:
    for delta_row, delta_col in directions:
        count = 1  # Start with one because we're checking for consecutive positions
        
        # Check forward along this direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check backward along this direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we have 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    # If we haven't found five or more consecutive stones,
    # then there is no win yet.
    return False