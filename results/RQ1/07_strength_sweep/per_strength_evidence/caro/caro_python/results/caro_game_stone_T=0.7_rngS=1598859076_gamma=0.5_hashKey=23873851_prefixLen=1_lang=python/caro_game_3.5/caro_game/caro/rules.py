"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has won by placing
a stone that forms a line of five or more stones in any of the four principal
directions (horizontal, vertical, diagonal down-right, diagonal up-right).
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing player at (row, col) creates a line of five or more stones.

    This function examines the four principal directions from the newly placed
    stone to see if a continuous line of at least five stones (including the
    newly placed one) exists. The directions checked are:
    - Horizontal (left and right)
    - Vertical (up and down)
    - Diagonal down-right (top-left to bottom-right)
    - Diagonal up-right (bottom-left to top-right)

    Args:
        board: The game board to analyze.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if a line of five or more stones in any direction exists, False otherwise.
    """
    # Four directional offsets: horizontal, vertical, diagonal down-right, diagonal up-right
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (-1, 1))
    
    for dr, dc in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in the positive direction
        r, c = row + dr, col + dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r += dr
            c += dc
            
        # Check in the negative direction
        r, c = row - dr, col - dc
        while board.in_bounds(r, c) and board.get_cell(r, c) == player:
            count += 1
            r -= dr
            c -= dc
            
        if count >= 5:
            return True
            
    return False