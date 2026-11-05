"""Pure rules implementation for Caro game win detection."""

from typing import List, Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    Checks four principal directions: horizontal, vertical, diagonal down-right,
    and diagonal up-right. The placed stone is included in the count.

    Args:
        board: The game board to analyze.
        row: The row index where the player's stone is being placed.
        col: The column index where the player's stone is being placed.
        player: The player who placed the stone.

    Returns:
        True if a连续 line of 5 or more stones exists in any of the 4 directions,
        False otherwise.
    """
    # Define the 4 primary direction vectors: (row_step, col_step)
    directions: List[Tuple[int, int]] = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]

    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Count in positive direction
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False