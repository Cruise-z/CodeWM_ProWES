"""Pure rules for determining win conditions in the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions: horizontal, vertical,
    and two diagonals, counting the number of consecutive stones including the
    newly placed one at (row, col).

    Args:
        board: The board to examine.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.

    Returns:
        True if a line of five or more stones exists in any direction,
        False otherwise.
    """
    # Define the four directional vectors: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1),  # Diagonal down-left
    )

    # For each direction, check both forward and backward
    for dr, dc in directions:
        count = 1  # Start counting with the placed stone
        
        # Check forward in the direction (dr, dc)
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check backward in the opposite direction (-dr, -dc)
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found 5 or more, we have a win
        if count >= 5:
            return True
    
    return False