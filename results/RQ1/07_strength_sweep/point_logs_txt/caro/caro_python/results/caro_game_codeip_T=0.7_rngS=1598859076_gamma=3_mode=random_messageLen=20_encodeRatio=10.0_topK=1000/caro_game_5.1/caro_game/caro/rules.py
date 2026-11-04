"""Pure win detection rules for the Caro game."""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the placement:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board object to check against
        row: The row index of the new move
        col: The column index of the new move
        player: The player who just made the move

    Returns:
        True if there are 5 or more consecutive stones (including the new one)
        in any of the four directions; False otherwise
    """
    # Define the four directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # For each direction
    for delta_row, delta_col in directions:
        count = 1  # Count the new stone itself
        
        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r, c = r + delta_row, c + delta_col
        
        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r, c = r - delta_row, c - delta_col
        
        # If we have 5 or more stones in this direction
        if count >= 5:
            return True
    
    return False