"""Pure win detection rules for the Caro game.

This module contains the logic for determining if a player has won by forming
a contiguous line of five or more stones in any of the four principal directions.
"""

from typing import Optional

from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of 5+ stones.

    This function examines the four principal directions from the newly placed
    stone to see if it connects to at least four other stones of the same player,
    forming a line of five or more stones in total (including the placed stone).

    The four directions checked are:
    - Horizontal: (0, 1)
    - Vertical: (1, 0)
    - Diagonal down-right: (1, 1)
    - Diagonal up-right: (-1, 1)

    Args:
        board: The game board to analyze
        row: The row index where the stone was placed
        col: The column index where the stone was placed
        player: The player whose stone was placed

    Returns:
        True if a line of 5 or more stones exists in any direction,
        False otherwise.
    """
    # Check all four principal directions
    directions = [(0, 1), (1, 0), (1, 1), (-1, 1)]
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check forward direction
        r, c = row + delta_row, col + delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player.value:
            count += 1
            r += delta_row
            c += delta_col
        
        # Check backward direction
        r, c = row - delta_row, col - delta_col
        while board.in_bounds(r, c) and board.get_cell(r, c) == player.value:
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we found 5 or more stones in this direction, player wins
        if count >= 5:
            return True
    
    return False