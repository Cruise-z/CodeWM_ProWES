"""
Rule implementations for the Caro game.

This module provides the pure functions that define the winning conditions
for the Caro game. The primary rule implemented is the check for five or more
consecutive stones in any of the four principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of five or more stones.
    
    This function checks all four principal directions (horizontal, vertical, 
    diagonal down-right, and diagonal up-right) from the given position to see
    if there are at least 5 consecutive stones belonging to the same player,
    including the newly placed stone.
    
    Args:
        board: The game board to check.
        row: The row coordinate of the position to check.
        col: The column coordinate of the position to check.
        player: The player whose stone was placed.
        
    Returns:
        True if the placement creates a line of 5 or more stones in any direction,
        False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, count consecutive stones including the one we just placed
    for delta_row, delta_col in directions:
        count = 1  # Start with 1 to count the newly placed stone
        
        # Check in the positive direction
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
            
        # Check in the negative direction
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
            
        # If we found at least 5 stones in a row, return True
        if count >= 5:
            return True
            
    # If no direction has 5 or more stones, return False
    return False