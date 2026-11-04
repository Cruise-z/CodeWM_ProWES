"""Pure rules for detecting wins in the Caro game."""

from typing import List, Optional, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) results in a line of 5+ consecutive stones.

    This function evaluates all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1), and
    diagonal up-right (-1,1). It counts the stones including the newly placed one
    and returns True if any direction contains 5 or more consecutive stones.

    Args:
        board: The game board instance.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player whose stone was just placed.

    Returns:
        True if the new stone completes a line of 5 or more in any direction,
        False otherwise.
    """
    # Define the four directions to check: horizontal, vertical, diagonal down-right, diagonal up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # For each direction, count consecutive stones including the new one
    for delta_row, delta_col in directions:
        count = 1  # Count the new stone itself
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False