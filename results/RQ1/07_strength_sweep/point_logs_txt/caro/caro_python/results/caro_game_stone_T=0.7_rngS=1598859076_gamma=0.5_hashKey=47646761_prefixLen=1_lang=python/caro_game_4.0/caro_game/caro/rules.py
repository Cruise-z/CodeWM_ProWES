"""Pure rules implementation for the Caro game."""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone creates five or more in a row.

    This function examines the board in four principal directions:
    horizontal (0,1), vertical (1,0), diagonal down-right (1,1),
    and diagonal up-right (-1,1). It counts the number of contiguous
    stones including the newly placed one.

    Args:
        board: The game board to evaluate.
        row: The row index of the most recently placed stone.
        col: The column index of the most recently placed stone.
        player: The player whose stone was placed.

    Returns:
        True if there are five or more contiguous stones of the same
        player in any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions = [
        (0, 1),   # Horizontal (right)
        (1, 0),   # Vertical (down)
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for dr, dc in directions:
        # Count stones in the current direction
        count = 1  # Start with 1 because we count the new stone itself
        
        # Count forward in the current direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Count backward in the current direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found five or more stones in this direction, return True
        if count >= 5:
            return True
            
    return False