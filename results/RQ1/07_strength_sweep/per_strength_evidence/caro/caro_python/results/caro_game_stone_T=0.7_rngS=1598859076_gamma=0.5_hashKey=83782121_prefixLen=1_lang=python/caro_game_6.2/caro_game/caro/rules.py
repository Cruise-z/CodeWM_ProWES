"""
Pure rule implementation for the Caro game.
This module provides the has_five_or_more function which implements the win condition.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a horizontal, vertical, or diagonal line with 5 or more stones.
    
    This function checks all four principal directions:
    - Horizontal (left and right)
    - Vertical (up and down)
    - Diagonal down-right (south-east)
    - Diagonal up-right (north-east)
    
    Args:
        board: The game board to analyze.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.
        
    Returns:
        True if the most recent move resulted in 5 or more consecutive stones in any direction, False otherwise.
    """
    # For each of the 4 directions, count how many stones (including the one we just placed)
    # form a connected chain in that direction
    for delta_row, delta_col in [(0, 1), (1, 0), (1, 1), (-1, 1)]:
        # Check in both directions along this axis
        total_count = 1  # Start with 1 because we count our own stone
        
        # Check forward in the given direction
        current_row, current_col = row + delta_row, col + delta_col
        while board.in_bounds(current_row, current_col) and board.get_cell(current_row, current_col) == player:
            total_count += 1
            current_row += delta_row
            current_col += delta_col
            
        # Check backward in the opposite direction
        current_row, current_col = row - delta_row, col - delta_col
        while board.in_bounds(current_row, current_col) and board.get_cell(current_row, current_col) == player:
            total_count += 1
            current_row -= delta_row
            current_col -= delta_col
            
        # If we've got 5 or more in a row, return True
        if total_count >= 5:
            return True
            
    return False