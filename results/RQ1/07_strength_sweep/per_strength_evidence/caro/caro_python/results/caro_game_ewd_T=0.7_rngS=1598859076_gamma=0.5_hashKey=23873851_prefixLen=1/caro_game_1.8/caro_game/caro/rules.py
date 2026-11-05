"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has won
by placing a stone that forms a line of five or more stones in any
of the four principal directions.
"""

from typing import Tuple

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines all four principal directions from the newly
    placed stone: horizontal, vertical, diagonal down-right, and diagonal
    up-right. It counts the contiguous stones including the newly placed
    one in each direction and returns True if any direction has 5 or more.

    Args:
        board: The game board instance
        row: The row coordinate where the stone was placed
        col: The column coordinate where the stone was placed
        player: The player who placed the stone

    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise
    """
    # Four principal directions: right, down, down-right, up-right
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in positive direction (forward)
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check in negative direction (backward)
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        # If we found 5 or more stones in this direction, return True
        if count >= 5:
            return True
            
    return False