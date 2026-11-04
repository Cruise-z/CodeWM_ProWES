"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a move creates a winning condition
by forming five or more consecutive stones in any of the four principal directions.
"""

from typing import List, Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5 or more stones.

    This function examines the four principal directions (horizontal, vertical,
    diagonal down-right, diagonal up-right) from the newly placed stone to count
    how many consecutive stones of the same player exist, including the newly placed one.

    Args:
        board: The game board instance.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if there are 5 or more consecutive stones in any direction, False otherwise.
    """
    # Four directional offsets: horizontal, vertical, diagonal down-right, diagonal up-right
    directions: List[Tuple[int, int]] = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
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