"""
Pure rule implementation for the Caro game.

This module provides the core game rule logic, specifically the function
to determine if a move results in five or more consecutive stones
in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.
    
    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the given position and determines if the line
    contains at least five consecutive stones belonging to the same player,
    including the newly placed stone.
    
    Args:
        board: The game board to check.
        row: The row coordinate of the position to check.
        col: The column coordinate of the position to check.
        player: The player whose stone was placed at (row, col).
        
    Returns:
        True if the position creates a line of five or more stones, False otherwise.
    """
    # Direction vectors: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (1, -1))
    
    for dr, dc in directions:
        count = 1  # Start with 1 to include the newly placed stone
        
        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
            
    return False