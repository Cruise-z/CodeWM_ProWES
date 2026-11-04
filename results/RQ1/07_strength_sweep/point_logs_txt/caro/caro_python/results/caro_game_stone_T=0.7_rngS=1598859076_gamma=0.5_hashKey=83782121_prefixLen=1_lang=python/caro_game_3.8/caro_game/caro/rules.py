"""Pure rules implementation for the Caro game."""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function checks all four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1).

    Args:
        board: The game board to check.
        row: The row where the new stone is placed.
        col: The column where the new stone is placed.
        player: The player who placed the stone.

    Returns:
        True if there are 5 or more contiguous stones in any direction,
        including the newly placed stone; False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))

    for dx, dy in directions:
        # Count the stones in the positive direction
        count = 1  # Include the newly placed stone
        
        # Check positive direction
        r, c = row + dx, col + dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dx
            c += dy
            
        # Check negative direction
        r, c = row - dx, col - dy
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dx
            c -= dy
            
        # If we found 5 or more stones in this direction, return True
        if count >= 5:
            return True

    return False