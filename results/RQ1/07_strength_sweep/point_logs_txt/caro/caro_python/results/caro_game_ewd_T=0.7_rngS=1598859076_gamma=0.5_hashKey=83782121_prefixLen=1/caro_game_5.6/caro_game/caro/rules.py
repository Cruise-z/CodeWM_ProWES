"""
Rule implementations for the Caro game.

This module provides the pure functions that define the winning condition
for the Caro game, specifically checking if a move creates a line of five
or more consecutive stones in any of the four principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    This function checks all four principal directions (horizontal, vertical, 
    and two diagonals) to see if the newly placed stone connects to at least 
    4 others in the same line, forming a连续 line of length >= 5.
    
    Args:
        board: The game board to check against
        row: The row coordinate of the most recent move
        col: The column coordinate of the most recent move
        player: The player who made the most recent move
        
    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise
    """
    # Define the four principal directional deltas
    # (row_delta, col_delta) for horizontal, vertical, and diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )
    
    # For each of the four directions
    for delta_row, delta_col in directions:
        # Count how many stones (including the newest) form a connected line
        # in the forward direction
        count_forward = 1  # Start with 1 to count the newest stone itself
        # Check in the forward direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count_forward += 1
            current_row += delta_row
            current_col += delta_col
            
        # Count how many stones (including the newest) form a connected line  
        # in the opposite direction
        count_backward = 0  # Don't double-count the newest stone
        # Check in the opposite direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count_backward += 1
            current_row -= delta_row
            current_col -= delta_col
            
        # Total count is backward + forward (new stone counts once)
        total_count = count_backward + count_forward
        
        # If we have 5 or more stones in a row we win!
        if total_count >= 5:
            return True
            
    # If none of the directions had 5 or more stones in a row, return false
    return False