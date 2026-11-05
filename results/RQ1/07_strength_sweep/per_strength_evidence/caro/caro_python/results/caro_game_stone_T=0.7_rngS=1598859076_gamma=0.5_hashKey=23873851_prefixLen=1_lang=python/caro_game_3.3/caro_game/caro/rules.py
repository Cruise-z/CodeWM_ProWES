"""Pure rules for win detection in Caro game.

This module contains the logic for determining if a player has achieved
five or more connected stones in a row in any of the four principal directions.
"""

from typing import Tuple
from .board import Board
from .types import Player


def has_five_or_more(board: Board, row: int, col: int, player: Player) -> bool:
    """Check if placing a stone at (row, col) creates a line of 5+ stones.

    This function examines all four principal directions (horizontal, vertical,
    and two diagonals) from the newly placed stone to see if it connects to
    form a line of five or more stones, including the newly placed one.

    Args:
        board: The game board instance.
        row: The row index where the stone was placed.
        col: The column index where the stone was placed.
        player: The player whose stone was placed.

    Returns:
        True if the placed stone completes a line of 5 or more stones in any
        direction, False otherwise.
    """
    # Four directional offsets: right, down, down-right, down-left
    directions: Tuple[Tuple[int, int], ...] = ((0, 1), (1, 0), (1, 1), (1, -1))
    
    for delta_row, delta_col in directions:
        count = 1  # Count the newly placed stone itself
        
        # Check in the positive direction
        r, c = row + delta_row, col + delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r += delta_row
            c += delta_col
        
        # Check in the negative direction
        r, c = row - delta_row, col - delta_col
        while (board.in_bounds(r, c) and 
               board.get_cell(r, c) == player):
            count += 1
            r -= delta_row
            c -= delta_col
        
        # If we found 5 or more stones in a line, we have a win
        if count >= 5:
            return True
    
    return False