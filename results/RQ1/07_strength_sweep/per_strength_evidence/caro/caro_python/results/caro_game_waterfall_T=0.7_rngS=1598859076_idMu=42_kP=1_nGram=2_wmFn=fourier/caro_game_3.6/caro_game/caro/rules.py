"""Pure rules for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5 or more stones.

    This function examines all four principal directions from the newly placed stone:
    horizontal, vertical, diagonal down-right, and diagonal up-right. It counts
    the contiguous stones including the newly placed one and returns True if the count
    is five or more.

    Args:
        board: The board instance to check.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if the placed stone completes a line of 5 or more stones in any direction,
        False otherwise.
    """
    # Define the four principal directions: horizontal, vertical, diagonal down-right, diagonal up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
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
            
        if count >= 5:
            return True
            
    return False