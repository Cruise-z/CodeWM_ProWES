"""
Pure win detection rules for the Caro game.
This module contains the implementation of the game's winning condition.
"""

from typing import Tuple, List

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """
    Check if placing a stone at the given position creates a line of 5 or more stones.
    
    This function examines the board in four principal directions:
    horizontal (left-to-right), vertical (top-to-bottom), 
    and two diagonal directions.
    
    Args:
        board: The game board state.
        row: The row index where the stone is placed.
        col: The column index where the stone is placed.
        player: The player who placed the stone.
        
    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise.
    """
    # Four directions: right, down, down-right, down-left
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone
        
        # Check in positive direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check in negative direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
    
    return False