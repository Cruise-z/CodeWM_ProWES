"""
Rule implementation for the Caro game.
This module provides the logic for determining if a move results in a win.
"""

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    This function checks all four principal directions:
    - horizontal (0, 1)
    - vertical (1, 0)
    - diagonal down-right (1, 1)
    - diagonal up-right (-1, 1)
    
    It counts inclusive of the newly placed stone at (row, col) and determines
    if the resulting line contains 5 or more consecutive stones belonging to player.
    
    Args:
        board: The Board instance containing the current game state.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.
        
    Returns:
        True if the most recent move resulted in 5 or more consecutive stones
        in any direction, False otherwise.
    """
    # Direction vectors for the 4 principal axes
    # (delta_row, delta_col)
    directions = [
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    ]
    
    for delta_row, delta_col in directions:
        # Count stones in the forward direction
        count_forward = 1  # Include the most recent move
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
            
        # Total count is backward + forward + 1 (the placed stone itself)
        total_count = count_backward + count_forward
        if total_count >= 5:
            return True
            
    return False