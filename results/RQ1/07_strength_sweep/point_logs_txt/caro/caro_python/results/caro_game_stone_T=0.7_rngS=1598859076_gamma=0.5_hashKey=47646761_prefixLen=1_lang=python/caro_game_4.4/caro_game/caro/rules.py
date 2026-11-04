"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines four principal directions:
    horizontal (0, 1), vertical (1, 0), diagonal down-right (1, 1),
    and diagonal up-right (-1, 1).

    Args:
        board: The game board.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player placing the stone.

    Returns:
        True if there are 5 or more contiguous stones of the same player
        in any of the four principal directions, including the newly placed
        stone. False otherwise.

    Note:
        This function assumes the cell at (row, col) is valid and
        occupied by the specified player. It does not perform any
        boundary or occupancy checks itself.
    """
    # Define the four principal directional offsets
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    # For each direction, count consecutive stones including the new one
    for dr, dc in directions:
        count = 1  # Start with 1 for the new stone
        
        # Count in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False