"""
Pure rule implementations for the Caro game.
This module contains the game's core win detection logic.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Check if placing a stone at the given position creates a line of 5 or more stones.
    
    A line is formed when contiguous stones exist in any of the four principal 
    directions: horizontal (left-right), vertical (top-bottom), diagonal 
    down-right (top-left to bottom-right), and diagonal up-right (bottom-left 
    to top-right).
    
    Args:
        board: The game board state.
        row: The row index where the new stone is placed.
        col: The column index where the new stone is placed.
        player: The player whose stone is placed at the given position.
        
    Returns:
        True if a line of 5 or more stones exists from the newly placed stone,
        False otherwise.
    """
    # Four directions: right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for d_row, d_col in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction
        r, c = row + d_row, col + d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += d_row
            c += d_col
            
        # Check in negative direction
        r, c = row - d_row, col - d_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= d_row
            c -= d_col
            
        if count >= 5:
            return True
    
    return False