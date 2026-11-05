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
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)
    
    The counting includes the newly placed stone at (row, col).
    
    Args:
        board: The game board to check.
        row: The row coordinate of the recently placed stone.
        col: The column coordinate of the recently placed stone.
        player: The player who placed the stone.
        
    Returns:
        True if there are 5 or more consecutive stones belonging to player
        in any of the four directions, False otherwise.
    """
    # Direction vectors for the four principal lines
    # (row_delta, col_delta)
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )
    
    for delta_row, delta_col in directions:
        # Count stones in the forward direction
        count_forward = 1  # Include the newly placed stone
        current_row, current_col = row + delta_row, col + delta_col
        
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count_forward += 1
            current_row += delta_row
            current_col += delta_col
            
        # Count stones in the opposite direction
        count_backward = 0
        current_row, current_col = row - delta_row, col - delta_col
        
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count_backward += 1
            current_row -= delta_row
            current_col -= delta_col
            
        # Total count is backward + 1 (the placed stone) + forward
        total_count = count_backward + 1 + count_forward
        
        if total_count >= 5:
            return True

    return False