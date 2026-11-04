"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has won by placing
a stone that forms a line of five or more stones in any of the four principal directions.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines the four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to see if it connects to
    form a line of at least five stones including the placed stone itself.

    Args:
        board: The game board to analyze.
        row: The row index of the newly placed stone.
        col: The column index of the newly placed stone.
        player: The player whose stone was placed.

    Returns:
        True if a line of 5 or more stones exists in any direction, False otherwise.
    """
    # Four principal directions: right, down, down-right, down-left
    directions = [(0, 1), (1, 0), (1, 1), (1, -1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the placed stone itself
        
        # Check forward direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += delta_row
            c += delta_col
            
        # Check backward direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= delta_row
            c -= delta_col
            
        if count >= 5:
            return True
            
    return False