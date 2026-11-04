"""
Pure rule implementation for the Caro game.

This module provides the has_five_or_more function which implements
the winning condition: checking if a move creates a line of five
or more stones in any of the four principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.
    
    This function checks all four principal directions (horizontal, vertical, 
    diagonal down-right, and diagonal up-right) to see if the newly placed 
    stone connects to at least 4 others in the same line, forming a chain 
    of length >= 5.
    
    Args:
        board: The game board to check.
        row: The row coordinate of the most recent move.
        col: The column coordinate of the most recent move.
        player: The player who made the most recent move.
        
    Returns:
        True if the move resulted in five or more consecutive stones in any 
        of the four directions; False otherwise.
    """
    # Check all four principal directions: right, down, down-right, up-right
    # For each direction, we count how many stones (including the newest) 
    # form a continuous line
    
    # Direction vectors: (row_delta, col_delta) for right, down, down-right, up-right
    directions: Tuple[Tuple[int, int], ...] = (
        (0, 1),   # right
        (1, 0),   # down
        (1, 1),   # down-right
        (-1, 1)   # up-right
    )
    
    # For each direction, count consecutive stones including the one we just placed
    for delta_row, delta_col in directions:
        # Start with 1 to account for the recently placed stone at (row, col)  
        count = 1
        
        # Check in both directions along the line
        # Check forward (positive direction)
        current_row, current_col = row + delta_row, col + delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row += delta_row
            current_col += delta_col
            
        # Check backward (negative direction)
        current_row, current_col = row - delta_row, col - delta_col
        while (
            board.in_bounds(current_row, current_col) and
            board.get_cell(current_row, current_col) == player
        ):
            count += 1
            current_row -= delta_row
            current_col -= delta_col
            
        # If this direction has five (or more) consecutive stones, return True
        if count >= 5:
            return True

    # If none of the directions had 5 or more stones in a row, return False
    return False