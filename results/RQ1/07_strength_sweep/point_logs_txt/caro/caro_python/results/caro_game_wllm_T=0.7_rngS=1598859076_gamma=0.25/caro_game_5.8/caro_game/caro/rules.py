"""
Pure win detection rules for the Caro game.
This module contains the implementation of win condition checks.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Detect if placing a stone at (row, col) creates a line of 5 or more stones.
    
    Checks all four principal directions: horizontal, vertical, diagonal-down-right,
    and diagonal-up-right. The count includes the newly placed stone.
    
    Args:
        board: The game board state.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.
        
    Returns:
        True if a line of 5 or more stones exists in any direction, False otherwise.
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