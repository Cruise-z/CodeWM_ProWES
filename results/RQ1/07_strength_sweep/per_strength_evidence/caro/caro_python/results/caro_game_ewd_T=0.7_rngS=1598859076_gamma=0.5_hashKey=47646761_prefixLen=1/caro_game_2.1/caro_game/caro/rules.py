"""Pure rules implementation for the Caro game."""

from typing import Tuple

from caro.board import Board
from caro.types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) results in five or more in a row.

    This function examines the four principal directions from the placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). It counts the number of contiguous stones
    including the newly placed one, and returns True if the count is five or more.

    Args:
        board: The board instance to check.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player who placed the stone.

    Returns:
        True if there are five or more contiguous stones in any direction,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        count = 1  # Start with the current stone
        
        # Count forwards in the direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count backwards in the opposite direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in a row, return True
        if count >= 5:
            return True
            
    return False