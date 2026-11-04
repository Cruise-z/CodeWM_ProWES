"""
Win detection rules for the Caro game.
This module contains the pure function for detecting if a move results in a win.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Check if placing a player at the given position creates a line of 5 or more stones.
    
    Args:
        board: The game board to check.
        row: The row index where the player is placed.
        col: The column index where the player is placed.
        player: The player who placed the stone.
        
    Returns:
        True if there are 5 or more consecutive stones in any of the four directions,
        False otherwise.
    """
    # Define the four principal directions: horizontal, vertical, diagonal-down-right, diagonal-up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for d_row, d_col in directions:
        count = 1  # Count the newly placed stone
        
        # Check in the positive direction
        r, c = row + d_row, col + d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += d_row
            c += d_col
            
        # Check in the negative direction
        r, c = row - d_row, col - d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= d_row
            c -= d_col
            
        if count >= 5:
            return True
            
    return False