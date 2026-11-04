"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a move creates a winning
line of five or more stones in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.
    
    This function examines the four principal directions from the newly placed
    stone: horizontal, vertical, diagonal down-right, and diagonal up-right.
    It counts the contiguous stones including the newly placed one, and returns
    True if the count reaches 5 or more.
    
    Args:
        board: The game board being checked.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player who placed the stone.
        
    Returns:
        True if a line of 5 or more stones exists in any direction, False otherwise.
    """
    # Define the four principal directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    # For each direction, count consecutive stones including the current one
    for delta_row, delta_col in directions:
        count = 1  # Count the current stone
        
        # Check forward in this direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check backward in this direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found 5 or more stones in a line, return True
        if count >= 5:
            return True
            
    return False