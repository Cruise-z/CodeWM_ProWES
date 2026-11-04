"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines four principal directions from the placed stone:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). It counts the stones including the
    newly placed one and determines if there are at least 5 in a row.

    Args:
        board: The game board to check.
        row: The row index of the new stone.
        col: The column index of the new stone.
        player: The player placing the stone.

    Returns:
        True if there are five or more stones in a line, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # horizontal
        (1, 0),   # vertical
        (1, 1),   # diagonal down-right
        (-1, 1),  # diagonal up-right
    ]

    for dr, dc in directions:
        # Count stones in this direction including the new one
        count = 1  # Start with the new stone
        
        # Count forwards
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count backwards
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found at least 5 stones in a line, return True
        if count >= 5:
            return True
            
    return False