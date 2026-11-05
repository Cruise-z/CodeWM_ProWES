"""
Pure rule implementation for the Caro game.
This module provides the win detection logic.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    This function checks all four principal directions: horizontal, vertical,
    and the two diagonal directions. The placed stone is included in the count.
    
    Args:
        board: The game board to check.
        row: The row coordinate of the recently placed stone.
        col: The column coordinate of the recently placed stone.
        player: The player who placed the stone.
        
    Returns:
        True if a line of 5 or more consecutive stones (including the newest)
        exists in any direction, False otherwise.
    """
    # Direction vectors: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (1, -1)   # Diagonal down-left
    )
    
    # For each direction, count consecutive stones including the newest one
    for dr, dc in directions:
        # Count in the forward direction
        count = 1  # Include the newest stone at (row, col)
        
        # Check forward
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check backward
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        # If we found 5 or more stones in a row, we've won
        if count >= 5:
            return True
            
    return False