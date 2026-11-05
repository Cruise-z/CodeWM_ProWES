"""
Pure rule implementation for the Caro game.

This module provides the core game rule logic, specifically the win detection
algorithm that checks if a move creates a line of five or more stones
in any of the four principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function evaluates all four principal directions (horizontal,
    vertical, diagonal down-right, and diagonal up-right) from the given
    position and determines if any direction forms a连续 line of at least
    5 stones including the newly placed one.

    Args:
        board: The game board to analyze.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.

    Returns:
        True if the most recent move created a line of 5 or more stones
        in any direction, False otherwise.
    """
    # Direction vectors for the four principal axes:
    # (row_delta, col_delta) for horizontal, vertical, and diagonals
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # Horizontal right
        (1, 0),   # Vertical down
        (1, 1),   # Diagonal down-right
        (-1, 1)   # Diagonal up-right
    )

    # For each direction, count consecutive stones including the newest one
    for delta_row, delta_col in directions:
        # Count stones in the forward direction
        count_forward = 1  # Include the newest stone at (row, col)
        current_row, current_col = row + delta_row, col + delta_col
        
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count_forward += 1
            current_row += delta_row
            current_col += delta_col
        
        # Count stones in the backward direction
        count_backward = 0
        current_row, current_col = row - delta_row, col - delta_col
        
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count_backward += 1
            current_row -= delta_row
            current_col -= delta_col
        
        # Total count is forward + backward + 1 (the newest stone)
        total_count = count_forward + count_backward
        
        if total_count >= 5:
            return True
    
    return False