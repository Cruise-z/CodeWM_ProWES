"""Pure rules for the Caro game."""

from typing import List

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The board instance to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if the new stone completes a line of 5 or more stones in any direction,
        False otherwise.
    """
    # Define the four directions to check: horizontal, vertical, diagonal down-right, diagonal up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    # For each direction, count consecutive stones including the new stone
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