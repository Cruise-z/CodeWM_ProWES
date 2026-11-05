"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a move creates a winning
line of five or more stones in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines the four principal directions from the newly placed
    stone to see if a continuous line of at least five stones in a row exists.

    The four directions are:
    - Horizontal (0, 1): right
    - Vertical (1, 0): down
    - Diagonal down-right (1, 1): down-right
    - Diagonal up-right (-1, 1): up-right

    Args:
        board: The game board to analyze.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if a line of five or more stones in a row exists through
        the placed stone in any of the four directions, False otherwise.
    """
    # Check all four directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Count in positive direction (away from starting point)
        r, c = row + delta_row, col + delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r += delta_row
            c += delta_col
            
        # Count in negative direction (towards starting point)
        r, c = row - delta_row, col - delta_col
        while (
            board.in_bounds(r, c) and 
            board.get_cell(r, c) == player
        ):
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found five or more stones in a line, return True
        if count >= 5:
            return True
            
    return False